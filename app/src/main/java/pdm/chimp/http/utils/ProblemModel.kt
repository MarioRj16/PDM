package pdm.chimp.http.utils

import kotlinx.serialization.Serializable

@Serializable
class ProblemModel(
    val type: String,
    val title: String,
    val detail: String,
    val instance: String,
)