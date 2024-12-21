package pdm.chimp.models.output

import android.os.Parcelable
import kotlinx.serialization.Serializable
import kotlinx.parcelize.Parcelize

@Serializable
@Parcelize
data class UserOutputModel(
    val userId: Int,
    val username: String,
): Parcelable
