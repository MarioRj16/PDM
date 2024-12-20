package pdm.chimp.models.output

import kotlinx.serialization.Serializable
import java.net.URI

@Serializable
data class ProblemModel(
    val type: String,
    val title: String,
    val detail: String? = null,
    val instance: String,
)

