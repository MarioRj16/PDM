package pdm.chimp.ui.screens.channels

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
    onGoBack : () -> Unit,
    onGoToChannel : (Int) -> Unit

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
                        modifier = Modifier.size(36.dp),
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF001F4D), // Dark blue background color
                    titleContentColor = Color.White, // White title color
                    actionIconContentColor = Color.White,

                ),
                modifier = Modifier.fillMaxWidth()
            )


            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                    //.padding(16.dp),
               // verticalArrangement = Arrangement.spacedBy(8.dp) // Adds spacing between items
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
                /*
                Image(
                    painter = painterResource(id = chatItem.avatar),
                    contentDescription = "Avatar",
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                */
                Text(
                    text = channel.channelName,
                    style = MaterialTheme.typography.titleLarge,

                )
                /*
                Text(
                    text = channel.lastMessage.message,
                    style = MaterialTheme.typography.bodyMedium
                )

                 */
            }
            /*
            Text(
                text = channel.lastMessage.date,
                style = MaterialTheme.typography.bodySmall
            )

             */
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
        members = MembershipListOutputModel(listOf(),0)
    )
}

fun createRandomChannelListOutputModel(): ChannelListOutputModel{
    val list = mutableListOf<ChannelOutputModel>()
    for (i in 1..10) {
        list.add(createRandomChannelItemModel())
    }
    return ChannelListOutputModel(list,0,0,0,0,false,false,0,0)
}

