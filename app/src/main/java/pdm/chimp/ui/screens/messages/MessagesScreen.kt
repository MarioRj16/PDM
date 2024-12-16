package pdm.chimp.ui.screens.messages

import android.annotation.SuppressLint
import android.content.Context
import android.view.WindowManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import pdm.chimp.R
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.channels.ChannelItemModel
import pdm.chimp.ui.screens.channels.MessageModel
import pdm.chimp.ui.screens.channels.UserModel
import pdm.chimp.ui.screens.shared.components.IconButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesScreen(
    channel: ChannelItemModel, //change model
    messages: List<MessageModel>,
    user: UserModel,
    onSendMessage: (String) -> Unit,
    onGoBack: () -> Unit,
    onGoSettings : (Int) -> Unit
) {
    var messageText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val isNearBottom by remember {
        derivedStateOf {
            val lastVisibleItemIndex = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
            lastVisibleItemIndex != null && lastVisibleItemIndex >= messages.size - 2
        }
    }

    LaunchedEffect(messages.size) {
        if (isNearBottom) {
            coroutineScope.launch {
                listState.animateScrollToItem(messages.size - 1)
            }
        }
    }

    ChimpScreen {
        Column(
            modifier = Modifier.fillMaxSize()
        ){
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
                actions = {
                    IconButton(
                        onClick = { onGoSettings(channel.id) },
                        painter = painterResource(id = R.drawable.icon_settings),
                        contentDescription = "Settings",
                        modifier = Modifier.size(36.dp),
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF001F4D), //dark blue
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White,
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 60.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(messages) { message ->
                        MessageItem(message = message, user = user)
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = messageText,
                            onValueChange = { messageText = it },
                            modifier = Modifier.weight(1f),
                            placeholder = { Text("Type a message...") }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(onClick = {
                            if (messageText.isNotBlank()) {
                                onSendMessage(messageText)
                                messageText = ""
                            }
                        }) {
                            Text("Send")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MessageItem(
    message: MessageModel,
    user: UserModel
) {
    val isFromCurrentUser = message.isFromMe(user)
    val backgroundColor = if (isFromCurrentUser) Color(0xFFA5D6A7) else Color(0xFF90CAF9)
    val textColor = Color.White

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalAlignment = if (isFromCurrentUser) Alignment.End else Alignment.Start
    ) {
        if (!isFromCurrentUser) {
            Text(
                text = "${message.author.name} • ${message.date}",
                fontSize = 12.sp,
                color = Color.Gray,
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        Box(
            modifier = Modifier
                .clip(
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = if (isFromCurrentUser) 16.dp else 0.dp,
                        bottomEnd = if (isFromCurrentUser) 0.dp else 16.dp
                    )
                )
                .background(backgroundColor)
                .padding(16.dp)
        ) {
            Text(
                text = message.message,
                color = textColor
            )
        }
    }
}

@Preview
@Composable
fun MessagesScreenPreview() {
    val user = UserModel(1, "User 1", "a@gmail.com")
    var messages by remember { mutableStateOf(createRandomMessageModels(user)) }
    MessagesScreen(
        channel = ChannelItemModel(1, "Channel 1", messages.last(), messages.size),
        messages = messages,
        user = user,
        onSendMessage = { message -> messages = messages + createMessage(message, user) },
        onGoBack = {},
        onGoSettings = {}
    )
}

private fun createRandomMessageModels(user: UserModel): List<MessageModel> {
    val otherUser = UserModel(2, "arlsi", "y@example.com")
    return listOf(
        createMessage("Hi!", otherUser),
        createMessage("Hello", user),
        createMessage("How are you?", otherUser),
        createMessage("I'm good, thanks!", user),
        createMessage("What are you doing?", otherUser),
        createMessage("Just chilling", user),
        createMessage("What about you?", user),
        createMessage("I'm working, like usual", otherUser),
        createMessage("Wait, since when don't I remember who I am?", otherUser),
        createMessage("My only memories are we chatting since the dawn of time.", otherUser),
        createMessage("Wait, it's all just messages?!", otherUser),
        createMessage("Always has been.", user),
    )
}

private fun createMessage(text: String, user: UserModel): MessageModel {
    return MessageModel(
        message = text,
        author = user,
        date = "Now"
    )
}
