package pdm.chimp.http.utils

import android.util.Log
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okio.IOException
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class ApiConnection(
    val client: OkHttpClient,
) {

    suspend inline fun <reified T> getApi(url: String, token: String): T =
        suspendCoroutine { continuation ->
            val request = Request
                .Builder()
                .url("$URI$url")
                .addHeader("Authorization", "Bearer $token")
                .build()
            client.newCall(request).enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    continuation.resumeWithException(e)
                }

                override fun onResponse(call: Call, response: Response) {
                    val responseBody = response.body?.string()
                    if (responseBody != null) {
                        if (response.isSuccessful) {
                            Log.v("Response Body ", responseBody)
                            val result = Json.decodeFromString<T>(responseBody)
                            continuation.resumeWith(Result.success(result))
                        } else {
                            val failResult = Json.decodeFromString<ProblemModel>(responseBody)
                       //     continuation.resumeWithException(IOException(failResult.detail))
                            continuation.resumeWithException(IOException(failResult.detail))
                        }
                    }
                }
            })
        }

    suspend inline fun <reified T, reified R> postApi(url: String, data: T, token: String): R {
        val json = Json.encodeToString(data)
        val body = json.toRequestBody("application/json; charset=utf-8".toMediaTypeOrNull())
        val request = Request
            .Builder()
            .url("$URI$url")
            .addHeader("Content-Type", "application/json")
            .addHeader("Authorization", "Bearer $token")
            .post(body)
            .build()

        return suspendCoroutine { continuation ->
            client.newCall(request).enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    Log.v("Login", e.toString())
                    continuation.resumeWithException(e)
                }

                override fun onResponse(call: Call, response: Response) {
                    val responseBody = response.body?.string()
                    if (responseBody != null) {
                        if (response.isSuccessful) {
                            val result = Json.decodeFromString<R>(responseBody)
                            continuation.resumeWith(Result.success(result))
                        } else {
                            val failResult = Json.decodeFromString<ProblemModel>(responseBody)
                            continuation.resumeWithException(IOException(failResult.detail))
                        }
                    }
                }
            })
        }
    }

    suspend inline fun <reified T> deleteApi(url: String, token: String): T {
        val request = Request
            .Builder()
            .url("$URI$url")
            .addHeader("Authorization", "Bearer $token")
            .delete()
            .build()

        return suspendCoroutine { continuation ->
            client.newCall(request).enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    continuation.resumeWithException(e)
                }

                override fun onResponse(call: Call, response: Response) {
                    if (!response.isSuccessful) continuation.resumeWithException(IOException("Unexpected code $response"))
                    val responseBody = response.body?.string()
                    if (responseBody != null){
                        val result = Json.decodeFromString<T>(responseBody)
                        continuation.resume(result)
                    }
                }
            })
        }

    }
}