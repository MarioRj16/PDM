package pdm.chimp.http.utils

class ProblemModel(
    val type: String,
    val title: String,
    val status: Int,
    val detail: String,
    val instance: String,
    val data: Map<String, Any>?
)