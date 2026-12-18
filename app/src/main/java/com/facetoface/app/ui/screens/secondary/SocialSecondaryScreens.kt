package com.facetoface.app.ui.screens.secondary

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.facetoface.app.model.FaceToFaceState
import com.facetoface.app.ui.components.F2FBackButton
import com.facetoface.app.ui.components.F2FIcons
import com.facetoface.app.ui.components.InitialAvatar
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FRadius
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles

/**
 * 11-Community
 */
@Composable
fun CommunityScreen(
    state: FaceToFaceState,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .padding(horizontal = F2FSpacing.Sm)
        ) {
            F2FBackButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterStart))
            Text(
                text = "Communities",
                style = F2FTextStyles.Heading18Bold,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        LazyColumn(
            contentPadding = PaddingValues(F2FSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(state.communities, key = { it.id }) { community ->
                Surface(
                    shape = RoundedCornerShape(F2FRadius.Md),
                    color = F2FColors.PureWhite,
                    border = BorderStroke(1.dp, F2FColors.BorderDefault)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            InitialAvatar(
                                initial = community.name.first().toString(),
                                backgroundColor = community.badgeColor,
                                size = 44.dp,
                                fontSizeSp = 16
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = community.name,
                                    style = F2FTextStyles.Body15SemiBold
                                )
                                Text(
                                    text = community.members,
                                    style = F2FTextStyles.Caption12Medium
                                )
                            }
                            Button(
                                onClick = { state.toggleCommunityJoin(community.id) },
                                shape = RoundedCornerShape(F2FRadius.Full),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (community.isJoined) F2FColors.LightGraySurface else F2FColors.ElectricBlue,
                                    contentColor = if (community.isJoined) F2FColors.CharcoalText else F2FColors.PureWhite
                                ),
                                elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
                            ) {
                                Text(
                                    text = if (community.isJoined) "Joined" else "Join",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = community.description,
                            style = F2FTextStyles.Body15Regular.copy(
                                color = F2FColors.MutedText,
                                fontSize = 13.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

/**
 * 12-Messages
 */
@Composable
fun MessagesScreen(
    state: FaceToFaceState,
    onBack: () -> Unit,
    onOpenChat: (String) -> Unit
) {
    var search by remember { mutableStateOf("") }
    val filtered = remember(search, state.conversations.toList()) {
        if (search.isBlank()) state.conversations
        else state.conversations.filter {
            it.name.contains(search, ignoreCase = true) ||
                it.lastMessage.contains(search, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .padding(horizontal = F2FSpacing.Sm)
        ) {
            F2FBackButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterStart))
            Text(
                text = "Messages",
                style = F2FTextStyles.Heading18Bold,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // Search box
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = F2FSpacing.Lg, vertical = 8.dp)
                .height(44.dp)
                .clip(RoundedCornerShape(F2FRadius.Full))
                .background(F2FColors.LightGraySurface)
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = F2FIcons.Search,
                contentDescription = null,
                tint = F2FColors.MutedText,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            BasicTextField(
                value = search,
                onValueChange = { search = it },
                singleLine = true,
                textStyle = F2FTextStyles.Body15Regular.copy(fontSize = 14.sp),
                cursorBrush = SolidColor(F2FColors.ElectricBlue),
                modifier = Modifier.fillMaxWidth(),
                decorationBox = { inner ->
                    if (search.isEmpty()) {
                        Text(
                            text = "Search conversations",
                            style = F2FTextStyles.Caption12Medium.copy(fontSize = 13.sp)
                        )
                    }
                    inner()
                }
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(filtered, key = { it.id }) { thread ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenChat(thread.id) }
                        .padding(horizontal = F2FSpacing.Lg, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    InitialAvatar(
                        initial = thread.initial,
                        backgroundColor = thread.avatarColor,
                        size = 48.dp,
                        fontSizeSp = 17
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = thread.name,
                                style = F2FTextStyles.Body15SemiBold.copy(fontSize = 14.sp)
                            )
                            Text(
                                text = thread.time,
                                style = F2FTextStyles.Caption12Medium
                            )
                        }
                        Spacer(modifier = Modifier.height(3.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = thread.lastMessage,
                                style = F2FTextStyles.Caption12Medium.copy(
                                    color = if (thread.unreadCount > 0) F2FColors.CharcoalText else F2FColors.MutedText,
                                    fontSize = 13.sp
                                ),
                                maxLines = 1,
                                modifier = Modifier.weight(1f)
                            )
                            if (thread.unreadCount > 0) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(CircleShape)
                                        .background(F2FColors.ElectricBlue),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${thread.unreadCount}",
                                        color = F2FColors.PureWhite,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * 13-Chat
 */
@Composable
fun ChatScreen(
    state: FaceToFaceState,
    threadId: String,
    onBack: () -> Unit
) {
    val thread = state.conversations.find { it.id == threadId } ?: state.conversations.first()
    var draft by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.SoftWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(F2FColors.PureWhite)
                .height(58.dp)
                .padding(horizontal = F2FSpacing.Sm),
            verticalAlignment = Alignment.CenterVertically
        ) {
            F2FBackButton(onClick = onBack)
            Spacer(modifier = Modifier.width(4.dp))
            InitialAvatar(
                initial = thread.initial,
                backgroundColor = thread.avatarColor,
                size = 36.dp,
                fontSizeSp = 14
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = thread.name,
                    style = F2FTextStyles.Body15SemiBold.copy(fontSize = 14.sp)
                )
                Text(
                    text = thread.handle,
                    style = F2FTextStyles.Caption12Medium.copy(fontSize = 11.sp)
                )
            }
        }
        HorizontalDivider(thickness = 1.dp, color = F2FColors.BorderDefault)

        // Messages list
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(F2FSpacing.Lg),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(thread.messages, key = { it.id }) { msg ->
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (msg.isFromMe) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Column(
                        horizontalAlignment = if (msg.isFromMe) Alignment.End else Alignment.Start
                    ) {
                        Surface(
                            shape = RoundedCornerShape(F2FRadius.Lg),
                            color = if (msg.isFromMe) F2FColors.ElectricBlue else F2FColors.PureWhite,
                            border = if (msg.isFromMe) null else BorderStroke(1.dp, F2FColors.BorderDefault),
                            modifier = Modifier.widthIn(max = 268.dp)
                        ) {
                            Text(
                                text = msg.text,
                                style = F2FTextStyles.Body15Regular.copy(
                                    color = if (msg.isFromMe) F2FColors.PureWhite else F2FColors.CharcoalText,
                                    fontSize = 14.sp
                                ),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = msg.time,
                            style = F2FTextStyles.Caption12Medium.copy(fontSize = 10.sp)
                        )
                    }
                }
            }
        }

        // Message Composer
        HorizontalDivider(thickness = 1.dp, color = F2FColors.BorderDefault)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(F2FColors.PureWhite)
                .padding(horizontal = F2FSpacing.Md, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .clip(RoundedCornerShape(F2FRadius.Full))
                    .background(F2FColors.LightGraySurface)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                BasicTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    singleLine = true,
                    textStyle = F2FTextStyles.Body15Regular.copy(fontSize = 14.sp),
                    cursorBrush = SolidColor(F2FColors.ElectricBlue),
                    modifier = Modifier.fillMaxWidth(),
                    decorationBox = { inner ->
                        if (draft.isEmpty()) {
                            Text(
                                text = "Write a message...",
                                style = F2FTextStyles.Caption12Medium.copy(fontSize = 13.sp)
                            )
                        }
                        inner()
                    }
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(F2FColors.ElectricBlue)
                    .clickable {
                        state.sendMessage(thread.id, draft)
                        draft = ""
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = F2FIcons.Send,
                    contentDescription = "Send",
                    tint = F2FColors.PureWhite,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
