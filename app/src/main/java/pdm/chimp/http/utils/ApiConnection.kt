package pdm.chimp.http.utils

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.http.isSuccess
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
import pdm.chimp.URI
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class ApiConnection(
    val client: HttpClient,
) {

    suspend inline fun <reified T> getApi(url: String, token: String): T {
        try {
            val response: HttpResponse = client.get("$URI$url") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }

            val responseBody: String = response.bodyAsText()

            return if (response.status.isSuccess()) {
                Json.decodeFromString(responseBody)
            } else {
                val failResult = Json.decodeFromString<ProblemModel>(responseBody)
                throw IOException(failResult.detail)
            }
        } catch (e: Exception) {
            throw IOException("Failed to fetch data: ${e.message}", e)
        } finally {
            client.close()
        }
    }

    suspend inline fun <reified T, reified R> postApi(url: String, data: T, token: String): R {
        try {
            val response: HttpResponse = client.post("$URI$url") {
                contentType(ContentType.Application.Json)
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
                setBody(data)
            }

            val responseBody: String = response.bodyAsText()

            return if (response.status.isSuccess()) {
                Json.decodeFromString(responseBody)
            } else {
                val failResult = Json.decodeFromString<ProblemModel>(responseBody)
                throw IOException(failResult.detail)
            }
        } catch (e: Exception) {
            throw IOException("Failed to post data: ${e.message}", e)
        } finally {
            client.close()
        }
    }


    suspend inline fun <reified T> deleteApi(url: String, token: String): T {
        try {
            val response: HttpResponse = client.delete("$URI$url") {
                headers {
                    append(HttpHeaders.Authorization, "Bearer $token")
                }
            }

            val responseBody: String = response.bodyAsText()

            return if (response.status.isSuccess()) {
                Json.decodeFromString(responseBody)
            } else {
                throw IOException("Unexpected response code ${response.status}")
            }
        } catch (e: Exception) {
            throw IOException("Failed to delete data: ${e.message}", e)
        } finally {
            client.close()
        }
    }

}