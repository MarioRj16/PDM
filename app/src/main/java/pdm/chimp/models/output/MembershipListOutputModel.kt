package pdm.chimp.models.output

import android.os.Parcelable
import kotlinx.serialization.Serializable
import kotlinx.parcelize.Parcelize

@Serializable
@Parcelize
data class MembershipListOutputModel(
    val memberships: List<MembershipOutputModel>,
    val size: Int,
):Parcelable