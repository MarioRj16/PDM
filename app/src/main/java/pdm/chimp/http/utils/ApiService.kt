package pdm.chimp.http.utils

import okhttp3.OkHttpClient

suspend inline fun <reified T, reified R> callApi(
    method: Method = Method.GET,
    url: String,
    data: T? = null,
    token: String = ""
): R {
    val apiConnection = ApiConnection(OkHttpClient())
    return when (method) {
        Method.GET -> apiConnection.getApi(url, token)
        Method.POST -> apiConnection.postApi(url, data, token)
        Method.DELETE -> apiConnection.deleteApi(url, token)
    }
}