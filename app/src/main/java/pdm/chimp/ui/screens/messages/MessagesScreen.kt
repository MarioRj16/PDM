package pdm.chimp.ui.screens.messages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import pdm.chimp.R
import pdm.chimp.domain.MembershipRole
import pdm.chimp.models.output.MessageListOutputModel
import pdm.chimp.models.output.MessageOutputModel
import pdm.chimp.models.output.UserOutputModel
import pdm.chimp.ui.screens.ChimpScreen
import pdm.chimp.ui.screens.shared.components.IconButton
import kotlin.math.max

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessagesScreen(
    messages: MessageListOutputModel,
    user: UserOutputModel,
    onSendMessage: (String) -> Unit,
    onGoBack: () -> Unit,
    onGoSettings: () -> Unit,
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
        coroutineScope.launch {
            val lastItemIndex = max(messages.messages.size - 1, 0)
            listState.animateScrollToItem(lastItemIndex)

        }
    }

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
                            .testTag(MessagesScreenTags.BackButton)
                    )
                },
                actions = {
                    IconButton(
                        onClick = { onGoSettings() },
                        painter = painterResource(id = R.drawable.icon_settings),
                        contentDescription = "Settings",
                        modifier = Modifier
                            .size(36.dp)
                            .testTag(MessagesScreenTags.SettingsButton)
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
                        .padding(bottom = 60.dp)
                        .testTag(MessagesScreenTags.MessageList),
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
                        .testTag(MessagesScreenTags.MessageInputBox)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = messageText,
                            onValueChange = { messageText = it },
                            modifier = Modifier
                                .weight(1f)
                                .testTag(MessagesScreenTags.MessageTextField),
                            placeholder = { Text("Type a message...") },
                            enabled = (userRole == MembershipRole.OWNER.role || userRole == MembershipRole.MEMBER.role)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                if (messageText.isNotBlank()) {
                                    onSendMessage(messageText)
                                    messageText = ""
                                }
                            },
                            enabled = (userRole == MembershipRole.OWNER.role || userRole == MembershipRole.MEMBER.role),
                            modifier = Modifier.testTag(MessagesScreenTags.SendButton)
                        ) {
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
                modifier = Modifier
                    .padding(bottom = 4.dp)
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
        messages = messages,
        user = user,
        onSendMessage = { message ->
            messages = MessageListOutputModel(messages.messages + createMessage(++id,message, user), id)
        },
        onGoBack = {},
        onGoSettings = {},
        userRole = MembershipRole.VIEWER.role
    )
}
