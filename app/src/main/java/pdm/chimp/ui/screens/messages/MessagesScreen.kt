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
import pdm.chimp.models.output.ChannelOutputModel
import pdm.chimp.models.output.MembershipListOutputModel
import pdm.chimp.models.output.MessageListOutputModel
import pdm.chimp.models.output.MessageOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.IconButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesScreen(
    messages: MessageListOutputModel,
    user: UserOutputModel,
    onSendMessage: (String) -> Unit,
    onGoBack: () -> Unit,
    onGoSettings : () -> Unit,
    userRole: String
) {
    var messageText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    android.util.Log.v("MessagesScreen", "userRole: $userRole")
    val isNearBottom by remember {
        derivedStateOf {
            val lastVisibleItemIndex = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
            lastVisibleItemIndex != null && lastVisibleItemIndex >= messages.messages.size - 2
        }
    }

    LaunchedEffect(messages.messages.size) {
        if (isNearBottom) {
            coroutineScope.launch {
                listState.animateScrollToItem(messages.messages.size - 1)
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
                        onClick = { onGoSettings() },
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
                    items(messages.messages) { message ->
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
                            placeholder = { Text("Type a message...") },
                            enabled = userRole == "owner" || userRole == "member"
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(onClick = {
                            if (messageText.isNotBlank()) {
                                onSendMessage(messageText)
                                messageText = ""
                            }
                        }, enabled = userRole == "owner" || userRole == "member") {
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
    message: MessageOutputModel,
    user: UserOutputModel
) {
    val isFromCurrentUser = message.senderInfo.username == user.username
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
                text = "${message.senderInfo.username} • ${message.createdAt}",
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
                text = message.content,
                color = textColor
            )
        }
    }
}

@Preview
@Composable
fun MessagesScreenPreview() {
    val user = UserOutputModel(1, "User 1")
    var messages by remember { mutableStateOf(createRandomMessageModels(user)) }
    var id = messages.messages.size
    MessagesScreen(
        //channel = ChannelOutputModel(1, "Channel 1",user, "",true, MembershipListOutputModel(listOf(),0)),
        messages = messages,
        user = user,
        onSendMessage = { message ->
            messages = MessageListOutputModel(messages.messages + createMessage(++id,message, user), id)
                        },
        onGoBack = {},
        onGoSettings = {},
        userRole = "viewer"
    )
}

private fun createRandomMessageModels(user: UserOutputModel): MessageListOutputModel {
    val otherUser = UserOutputModel(2, "arlsi")
    var id = 1
    return MessageListOutputModel(
        listOf(
        createMessage(id++,"Hi!", otherUser),
        createMessage(id++,"Hello", user),
        createMessage(id++,"How are you?", otherUser),
        createMessage(id++,"I'm good, thanks!", user),
        createMessage(id++,"What are you doing?", otherUser),
        createMessage(id++,"Just chilling", user),
        createMessage(id++,"What about you?", user),
        createMessage(id++,"I'm working, like usual", otherUser),
        createMessage(id++,"Wait, since when don't I remember who I am?", otherUser),
        createMessage(id++,"My only memories are we chatting since the dawn of time.", otherUser),
        createMessage(id++,"Wait, it's all just messages?!", otherUser),
        createMessage(id,"Always has been.", user),
    ),
        id)

}

private fun createMessage(id:Int,text: String, user: UserOutputModel): MessageOutputModel {
    return MessageOutputModel(
        messageId = id,
        channelId = 1,
        content = text,
        senderInfo = user,
        createdAt = "Now"
    )
}
