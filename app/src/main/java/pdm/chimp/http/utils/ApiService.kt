package pdm.chimp.http.utils

import okhttp3.OkHttpClient

suspend inline fun <reified T, reified R> ApiConnection.callApi(
    method: Method = Method.GET,
    url: String,
    data: T? = null,
    token: String = ""
): R {
    return when (method) {
        Method.GET -> this.getApi(url, token)
        Method.POST -> this.postApi(url, data, token)
        Method.DELETE -> this.deleteApi(url, token)
    }
}