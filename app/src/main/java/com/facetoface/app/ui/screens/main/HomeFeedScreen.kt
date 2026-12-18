package com.facetoface.app.ui.screens.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.facetoface.app.model.FeedPost
import com.facetoface.app.ui.components.F2FIcons
import com.facetoface.app.ui.components.FaceToFaceLogo
import com.facetoface.app.ui.components.InitialAvatar
import com.facetoface.app.ui.components.MountainLandscapeArt
import com.facetoface.app.ui.components.StoryAvatarItem
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles
import java.text.NumberFormat
import java.util.Locale

/**
 * 06-HomeFeed
 */
@Composable
fun HomeFeedScreen(
    state: FaceToFaceState,
    onOpenAlerts: () -> Unit,
    onOpenMessages: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
    ) {
        // Top App Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .padding(horizontal = F2FSpacing.Lg)
        ) {
            FaceToFaceLogo(
                circleSize = 18.dp,
                modifier = Modifier.align(Alignment.CenterStart)
            )
            Text(
                text = "FaceToFace",
                style = F2FTextStyles.Heading18Bold.copy(color = F2FColors.DeepBlue),
                modifier = Modifier.align(Alignment.Center)
            )
            Row(
                modifier = Modifier.align(Alignment.CenterEnd),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onOpenAlerts),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = F2FIcons.Heart,
                        contentDescription = "Activity",
                        tint = F2FColors.CharcoalText,
                        modifier = Modifier.size(21.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onOpenMessages),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = F2FIcons.Send,
                        contentDescription = "Messages",
                        tint = F2FColors.CharcoalText,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            // Stories Row
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = F2FSpacing.Md, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(state.stories, key = { it.id }) { story ->
                        StoryAvatarItem(
                            initial = story.initial,
                            label = story.label,
                            avatarColor = story.avatarColor,
                            ringColors = story.ringColors
                        )
                    }
                }
                HorizontalDivider(thickness = 1.dp, color = F2FColors.LightGraySurface)
            }

            // Feed Posts
            items(state.feedPosts, key = { it.id }) { post ->
                FeedPostCard(
                    post = post,
                    onLikeClick = { state.toggleLike(post.id) },
                    onBookmarkClick = { state.toggleBookmark(post.id) },
                    onShareClick = onOpenMessages
                )
            }
        }
    }
}

@Composable
private fun FeedPostCard(
    post: FeedPost,
    onLikeClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    onShareClick: () -> Unit
) {
    val numberFormatter = NumberFormat.getNumberInstance(Locale.US)

    Column(modifier = Modifier.fillMaxWidth()) {
        // Post header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = F2FSpacing.Lg, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            InitialAvatar(
                initial = post.authorInitial,
                backgroundColor = post.authorAvatarColor,
                size = 38.dp,
                fontSizeSp = 14
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = post.authorName,
                    style = F2FTextStyles.Body15SemiBold.copy(fontSize = 14.sp)
                )
                Text(
                    text = post.locationAndTime,
                    style = F2FTextStyles.Caption12Medium.copy(fontSize = 11.sp)
                )
            }
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .clickable { },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = F2FIcons.MoreHorizontal,
                    contentDescription = "More options",
                    tint = F2FColors.MutedText,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Square Artwork / Media
        MountainLandscapeArt(
            palette = post.artPalette,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )

        // Action row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onLikeClick),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = F2FIcons.Heart,
                    contentDescription = "Like",
                    tint = if (post.isLiked) F2FColors.DangerRed else F2FColors.CharcoalText,
                    modifier = Modifier.size(22.dp)
                )
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable { },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = F2FIcons.MessageCircle,
                    contentDescription = "Comment",
                    tint = F2FColors.CharcoalText,
                    modifier = Modifier.size(22.dp)
                )
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onShareClick),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = F2FIcons.Send,
                    contentDescription = "Share",
                    tint = F2FColors.CharcoalText,
                    modifier = Modifier.size(21.dp)
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onBookmarkClick),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = F2FIcons.Bookmark,
                    contentDescription = "Save",
                    tint = if (post.isBookmarked) F2FColors.ElectricBlue else F2FColors.CharcoalText,
                    modifier = Modifier.size(21.dp)
                )
            }
        }

        // Likes, Caption, Comments preview
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = F2FSpacing.Lg)
                .padding(bottom = 16.dp)
        ) {
            Text(
                text = "${numberFormatter.format(post.likesCount)} likes",
                style = F2FTextStyles.Caption12SemiBold.copy(fontSize = 13.sp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = F2FColors.CharcoalText)) {
                        append("${post.authorName} ")
                    }
                    withStyle(SpanStyle(fontWeight = FontWeight.Normal, color = F2FColors.CharcoalText)) {
                        append(post.caption)
                    }
                },
                fontSize = 13.sp,
                lineHeight = 18.sp
            )
            if (post.commentsCount > 0) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "View all ${post.commentsCount} comments",
                    style = F2FTextStyles.Caption12Medium.copy(fontSize = 12.sp)
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = F2FColors.CharcoalText)) {
                            append("${post.previewCommentUser}: ")
                        }
                        withStyle(SpanStyle(color = F2FColors.CharcoalText)) {
                            append(post.previewCommentText)
                        }
                    },
                    fontSize = 12.sp
                )
            }
        }
    }
}
