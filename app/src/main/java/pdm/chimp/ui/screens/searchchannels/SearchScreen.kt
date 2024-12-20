package pdm.chimp.ui.screens.searchchannels

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pdm.chimp.DEFAULT_PAGE
import pdm.chimp.DEFAULT_PAGE_SIZE
import pdm.chimp.R
import pdm.chimp.models.output.ChannelListOutputModel
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.shared.components.PaginationFooter
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.IconButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    channels: ChannelListOutputModel,
    searchChannels: (String, Int, Int) -> ChannelListOutputModel,
    joinChannel: (Int) -> Unit,
    navigateToChannel: (Int) -> Unit,
    currentUserId: Int,
    onGoBack: ()-> Unit,
    page: Int,
    pageSize: Int,
    searchTerm: String
) {
    var searchTerm by remember { mutableStateOf(searchTerm) }
    var page by remember { mutableIntStateOf(page) }
    val pageSize by remember { mutableIntStateOf(pageSize) }
    var totalPages by remember { mutableIntStateOf(channels.totalPages) }
    val hasPrevious by remember { mutableStateOf(channels.hasPrevious) }
    val hasNext by remember { mutableStateOf(channels.hasNext) }
    val publicChannels by remember { mutableStateOf(channels.channels) }
    val loading by remember { mutableStateOf(false) }

    ChimpScreen {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            TopAppBar(
                title = { Text("Search Channels") },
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
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicTextField(
                    value = searchTerm,
                    onValueChange = { searchTerm = it },
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp),
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = Color.White), // Set text color to white
                    decorationBox = { innerTextField ->
                        if (searchTerm.isEmpty()) {
                            Text(
                                "Search Channels",
                                style = MaterialTheme.typography.bodyMedium.copy(color = Color.White.copy(alpha = 0.5f)), // Set placeholder text color
                            )
                        }
                        innerTextField()
                    }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {
                    searchChannels(searchTerm, 1, pageSize)
                })
                { // Reset to page 1 on search

                    Text("Search")
                }
            }

            // Channels List or Loading/Empty Message
            when{
                loading -> {
                    Text("Loading channels...", style = MaterialTheme.typography.bodyLarge)
                }
                publicChannels.isEmpty() -> {
                    Text("No channels found.", style = MaterialTheme.typography.bodyLarge)
                }
                else -> {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        LazyColumn(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(publicChannels) { channel ->
                                ChannelListItem(
                                    channel = channel,
                                    currentUserId = currentUserId,
                                    onJoin = {
                                        joinChannel(it)
                                        navigateToChannel(it) // Navigate after joining
                                    },
                                    onGoToChannel = { navigateToChannel(it) }
                                )
                            }
                        }
                    }
                }
            }

            PaginationFooter(
                hasPrevious = hasPrevious,
                hasNext = hasNext,
                currentPage = page,
                onPrevious = { if(hasPrevious) {
                    page--
                    searchChannels(searchTerm,page,pageSize)
                }
                             },
                onNext = { if(hasNext) {
                    page++
                    searchChannels(searchTerm,page,pageSize)
                } }
            )
        }
    }
}

@Composable
fun ChannelListItem(
    channel: ChannelOutputModel,
    currentUserId: Int,
    onJoin: (Int) -> Unit,
    onGoToChannel: (Int) -> Unit
) {
    android.util.Log.v("SearchScreen", "channel: ${channel.members.memberships}")
    android.util.Log.v("USER", "currentUserId: $currentUserId")
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f).padding(8.dp)
        ) {
            Text(
                text = channel.channelName,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Owner: ${channel.owner.username}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
        if (channel.members.memberships.any { it.user.userId == currentUserId }) {
            Button(
                onClick = { onGoToChannel(channel.channelId) },
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.primary)
            ) {
                Text("Go")
            }
        } else {
            Button(
                onClick = { onJoin(channel.channelId) },
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary)
            ) {
                Text("Join")
            }
        }
    }
}


@Preview
@Composable
fun SearchScreenPreview() {

    val channels = createMultipleChannels(20)
    SearchScreen(
        searchChannels = { _, _, _ ->
            ChannelListOutputModel(
                channels = channels,
                totalPages = 1,
                page = 1,
                pageSize = 20,
                hasPrevious = false,
                hasNext = false,
                totalSize = 20,
                nextPage = null,
                previousPage = null
            )
        },
        joinChannel = {},
        navigateToChannel = {},
        currentUserId = 1,
        onGoBack = {},
        channels =ChannelListOutputModel(
            channels = channels,
            totalPages = 1,
            page = 1,
            pageSize = 20,
            hasPrevious = false,
            hasNext = false,
            totalSize = 20,
            nextPage = null,
            previousPage = null
        ),
        pageSize = 1,
        page = 1,
        searchTerm = ""
    )
}

fun createMultipleChannels(number: Int):List<ChannelOutputModel>{

    val channels = mutableListOf<ChannelOutputModel>()
    for (i in 1..number){
        channels.add(ChannelOutputModel(i, "Channel $i", UserOutputModel(i, "Owner $i"), "",true,
            MembershipListOutputModel(listOf(),0)
        ))
    }
    return channels
}