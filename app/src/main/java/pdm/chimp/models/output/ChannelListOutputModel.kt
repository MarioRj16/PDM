package pdm.chimp.models.output

import kotlinx.serialization.Serializable
import pdm.chimp.DEFAULT_PAGE

@Serializable
class ChannelListOutputModel(
    val channels: List<ChannelOutputModel>,
    val pageSize: Int,
    val page: Int,
    val totalPages: Int,
    val totalSize: Int,
    val hasPrevious: Boolean,
    val hasNext: Boolean,
    val previousPage: Int?,
    val nextPage: Int?,
){
    constructor(
        channels: List<ChannelOutputModel>,
        page: Int,
        totalPages: Int,
        totalSize: Int
    ): this(
        channels = channels,
        pageSize = channels.size,
        page = page,
        totalPages = totalPages,
        totalSize = totalSize,
        hasPrevious = page > DEFAULT_PAGE,
        hasNext = page < totalPages,
        previousPage = if (page > DEFAULT_PAGE) page - 1 else null,
        nextPage = if (page < totalPages) page + 1 else null
    )
}
