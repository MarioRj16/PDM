package pdm.chimp.ui.screens.channels

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.R
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.IconButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChannelsScreen(
    channels: ChannelListOutputModel,
    onGoBack: () -> Unit,
    onGoToChannel: (Int) -> Unit
) {
    ChimpScreen {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            TopAppBar(
                title = { Text("Channels") },
                navigationIcon = {
                    IconButton(
                        onClick = { onGoBack() },
                        painter = painterResource(id = R.drawable.icon_left_arrow),
                        contentDescription = "Menu",
                        modifier = Modifier
                            .size(36.dp)
                            .testTag(ChannelsScreenTags.GoBackButton),
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF001F4D), // Dark blue background color
                    titleContentColor = Color.White, // White title color
                    actionIconContentColor = Color.White,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(ChannelsScreenTags.TopAppBar)
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag(ChannelsScreenTags.ChannelList)
            ) {
                items(channels.channels) { channel ->
                    ChannelItemRow(channel, onGoToChannel)
                    Divider(color = Color.LightGray, thickness = 0.5.dp)
                }
            }
        }
    }
}

@Composable
fun ChannelItemRow(channel: ChannelOutputModel, onGoToChannel: (Int) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onGoToChannel(channel.channelId) }
            .padding(8.dp)
            .testTag("${ChannelsScreenTags.ChannelItem}${channel.channelId}")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(start = 16.dp)
                    .weight(1f)
            ) {
                Text(
                    text = channel.channelName,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.testTag("${ChannelsScreenTags.ChannelName}${channel.channelId}")
                )
            }
        }
    }
}

@Preview
@Composable
private fun ChannelsScreenPreview() {
    ChannelsScreen(
        channels = createRandomChannelListOutputModel(),
        onGoBack = {},
        onGoToChannel = {}
    )
}

fun createRandomChannelItemModel(): ChannelOutputModel {
    return ChannelOutputModel(
        channelId = 1,
        channelName = "Channel ",
        owner = UserOutputModel(1, "User 1"),
        createdAt = "",
        isPublic = true,
        members = MembershipListOutputModel(listOf(), 0)
    )
}

fun createRandomChannelListOutputModel(): ChannelListOutputModel {
    val list = mutableListOf<ChannelOutputModel>()
    for (i in 1..10) {
        list.add(createRandomChannelItemModel())
    }
    return ChannelListOutputModel(list, 0, 0, 0, 0, false, false, 0, 0)
}

