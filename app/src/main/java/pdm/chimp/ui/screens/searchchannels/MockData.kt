package pdm.chimp.ui.screens.searchchannels

import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.UserOutputModel


val mockPageSize = 20
val mockChannelOutputModel = ChannelListOutputModel(
    channels = createMultipleChannels(mockPageSize),
    totalPages = 1,
    page = 1,
    pageSize = mockPageSize,
    hasPrevious = false,
    hasNext = false,
    totalSize = mockPageSize,
    nextPage = null,
    previousPage = null
)

fun createMultipleChannels(number: Int):List<ChannelOutputModel>{

    val channels = mutableListOf<ChannelOutputModel>()
    for (i in 1..number){
        channels.add(
            ChannelOutputModel(i, "Channel $i", UserOutputModel(i, "Owner $i"), "",true,
            MembershipListOutputModel(listOf(),0)
        )
        )
    }
    return channels
}