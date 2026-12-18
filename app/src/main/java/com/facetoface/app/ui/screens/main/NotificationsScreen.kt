package com.facetoface.app.ui.screens.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.facetoface.app.model.FaceToFaceState
import com.facetoface.app.model.NotificationType
import com.facetoface.app.ui.components.F2FFilterChipRow
import com.facetoface.app.ui.components.InitialAvatar
import com.facetoface.app.ui.components.MountainLandscapeArt
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FRadius
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles

/**
 * 09-Notifications
 */
@Composable
fun NotificationsScreen(state: FaceToFaceState) {
    val filters = listOf("All", "Likes", "Comments", "Followers", "Mentions")
    var selectedFilter by remember { mutableStateOf("All") }

    val filtered = remember(selectedFilter, state.notifications) {
        when (selectedFilter) {
            "Likes" -> state.notifications.filter { it.type == NotificationType.LIKES }
            "Comments" -> state.notifications.filter { it.type == NotificationType.COMMENTS }
            "Followers" -> state.notifications.filter { it.type == NotificationType.FOLLOWERS }
            "Mentions" -> state.notifications.filter { it.type == NotificationType.MENTIONS }
            else -> state.notifications
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .padding(horizontal = F2FSpacing.Lg)
    ) {
        Spacer(modifier = Modifier.height(14.dp))
        Text(text = "Notifications", style = F2FTextStyles.Title28Bold)

        Spacer(modifier = Modifier.height(14.dp))
        Box(modifier = Modifier.horizontalScroll(rememberScrollState())) {
            F2FFilterChipRow(
                items = filters,
                selectedItem = selectedFilter,
                onSelect = { selectedFilter = it }
            )
        }

        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "Today",
            style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.MutedText)
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(filtered, key = { it.id }) { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(F2FRadius.Sm))
                        .clickable { }
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    InitialAvatar(
                        initial = item.initial,
                        backgroundColor = item.avatarColor,
                        size = 42.dp,
                        fontSizeSp = 15
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = buildAnnotatedString {
                                withStyle(
                                    SpanStyle(
                                        fontWeight = FontWeight.Bold,
                                        color = F2FColors.CharcoalText
                                    )
                                ) {
                                    append("${item.actor} ")
                                }
                                withStyle(
                                    SpanStyle(
                                        fontWeight = FontWeight.Normal,
                                        color = F2FColors.CharcoalText
                                    )
                                ) {
                                    append(item.actionText)
                                }
                            },
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.timeAgo,
                            style = F2FTextStyles.Caption12Medium.copy(fontSize = 11.sp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    MountainLandscapeArt(
                        palette = item.thumbnailPalette,
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(F2FRadius.Sm))
                    )
                }
            }
        }
    }
}
