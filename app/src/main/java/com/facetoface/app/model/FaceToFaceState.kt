package com.facetoface.app.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.facetoface.app.ui.components.ArtPalette
import com.facetoface.app.ui.theme.F2FColors

data class StoryUser(
    val id: String,
    val initial: String,
    val label: String,
    val avatarColor: Color,
    val ringColors: List<Color>
)

data class FeedPost(
    val id: String,
    val authorInitial: String,
    val authorName: String,
    val authorAvatarColor: Color,
    val locationAndTime: String,
    val artPalette: ArtPalette,
    val likesCount: Int,
    val isLiked: Boolean = false,
    val isBookmarked: Boolean = false,
    val caption: String,
    val commentsCount: Int,
    val previewCommentUser: String,
    val previewCommentText: String
)

data class TrendingTopic(
    val tag: String,
    val postsCount: String,
    val category: String
)

data class SuggestedUser(
    val id: String,
    val initial: String,
    val name: String,
    val handle: String,
    val avatarColor: Color,
    val isFollowing: Boolean = false
)

enum class NotificationType { LIKES, COMMENTS, FOLLOWERS, MENTIONS }

data class AppNotification(
    val id: String,
    val initial: String,
    val avatarColor: Color,
    val actor: String,
    val actionText: String,
    val timeAgo: String,
    val type: NotificationType,
    val thumbnailPalette: ArtPalette
)

data class CommunityItem(
    val id: String,
    val name: String,
    val members: String,
    val description: String,
    val badgeColor: Color,
    val isJoined: Boolean
)

data class ChatMessage(
    val id: String,
    val text: String,
    val time: String,
    val isFromMe: Boolean
)

data class ConversationThread(
    val id: String,
    val initial: String,
    val name: String,
    val handle: String,
    val avatarColor: Color,
    val lastMessage: String,
    val time: String,
    val unreadCount: Int,
    val messages: List<ChatMessage>
)

class FaceToFaceState {
    var currentUserName by mutableStateOf("Amara Okafor")
    var currentUserHandle by mutableStateOf("@amara.okafor")
    var isFollowingProfile by mutableStateOf(true)

    val stories = listOf(
        StoryUser(
            id = "you",
            initial = "Y",
            label = "You",
            avatarColor = F2FColors.AvatarGray,
            ringColors = listOf(F2FColors.SubtleRingGray, F2FColors.SubtleRingGray)
        ),
        StoryUser(
            id = "maya",
            initial = "M",
            label = "maya",
            avatarColor = F2FColors.ElectricBlue,
            ringColors = listOf(F2FColors.ElectricBlue, F2FColors.AccentCyan)
        ),
        StoryUser(
            id = "jonas",
            initial = "J",
            label = "jonas",
            avatarColor = F2FColors.AvatarTeal,
            ringColors = listOf(F2FColors.ElectricBlue, F2FColors.AccentCyan)
        ),
        StoryUser(
            id = "lina",
            initial = "L",
            label = "lina",
            avatarColor = F2FColors.DeepBlue,
            ringColors = listOf(F2FColors.StoryGreen, F2FColors.AccentCyan)
        ),
        StoryUser(
            id = "rafi",
            initial = "R",
            label = "rafi",
            avatarColor = F2FColors.AvatarPurple,
            ringColors = listOf(F2FColors.ElectricBlue, F2FColors.AccentCyan)
        )
    )

    val feedPosts = mutableStateListOf(
        FeedPost(
            id = "p1",
            authorInitial = "M",
            authorName = "maya.lin",
            authorAvatarColor = F2FColors.ElectricBlue,
            locationAndTime = "Kyoto, Japan · 2h",
            artPalette = ArtPalette.ELECTRIC_BLUE,
            likesCount = 2481,
            caption = "Morning light over the old town. Slow walks, good coffee.",
            commentsCount = 89,
            previewCommentUser = "jonas",
            previewCommentText = "Stunning shot!"
        ),
        FeedPost(
            id = "p2",
            authorInitial = "J",
            authorName = "jonas",
            authorAvatarColor = F2FColors.AvatarTeal,
            locationAndTime = "Berlin, Germany · 5h",
            artPalette = ArtPalette.TEAL,
            likesCount = 1340,
            caption = "Sketching quiet studio corners before the weekend meetup.",
            commentsCount = 42,
            previewCommentUser = "maya.lin",
            previewCommentText = "Love the calm tones."
        ),
        FeedPost(
            id = "p3",
            authorInitial = "L",
            authorName = "lina",
            authorAvatarColor = F2FColors.DeepBlue,
            locationAndTime = "Lisbon, Portugal · 8h",
            artPalette = ArtPalette.DEEP_BLUE,
            likesCount = 918,
            caption = "Coastal trails at dusk with the community photography walk.",
            commentsCount = 27,
            previewCommentUser = "rafi",
            previewCommentText = "Count me in next week!"
        )
    )

    val trendingTopics = listOf(
        TrendingTopic("#slowliving", "12.4K posts", "For you"),
        TrendingTopic("#designweek", "8.9K posts", "Design"),
        TrendingTopic("#coastaltrails", "6.1K posts", "Travel")
    )

    val suggestedUsers = mutableStateListOf(
        SuggestedUser("u1", "N", "Noor", "@noor.studio", F2FColors.ElectricBlue),
        SuggestedUser("u2", "T", "Theo", "@theo.lens", F2FColors.AvatarTeal),
        SuggestedUser("u3", "I", "Ines", "@ines.notes", F2FColors.AvatarPurple)
    )

    val popularPostPalettes = listOf(
        ArtPalette.ELECTRIC_BLUE,
        ArtPalette.TEAL,
        ArtPalette.DEEP_BLUE,
        ArtPalette.SLATE,
        ArtPalette.ROYAL,
        ArtPalette.TEAL,
        ArtPalette.DEEP_BLUE,
        ArtPalette.ELECTRIC_BLUE,
        ArtPalette.SLATE
    )

    val profileGridPalettes = mutableStateListOf(
        ArtPalette.ELECTRIC_BLUE,
        ArtPalette.TEAL,
        ArtPalette.DEEP_BLUE,
        ArtPalette.ELECTRIC_BLUE,
        ArtPalette.TEAL,
        ArtPalette.DEEP_BLUE,
        ArtPalette.ELECTRIC_BLUE,
        ArtPalette.TEAL,
        ArtPalette.DEEP_BLUE
    )

    val notifications = listOf(
        AppNotification(
            id = "n1",
            initial = "M",
            avatarColor = F2FColors.ElectricBlue,
            actor = "maya.lin",
            actionText = "liked your photo",
            timeAgo = "2m ago",
            type = NotificationType.LIKES,
            thumbnailPalette = ArtPalette.ELECTRIC_BLUE
        ),
        AppNotification(
            id = "n2",
            initial = "J",
            avatarColor = F2FColors.AvatarTeal,
            actor = "jonas",
            actionText = "commented: Love this!",
            timeAgo = "18m ago",
            type = NotificationType.COMMENTS,
            thumbnailPalette = ArtPalette.TEAL
        ),
        AppNotification(
            id = "n3",
            initial = "R",
            avatarColor = F2FColors.AvatarPurple,
            actor = "rafi",
            actionText = "started following you",
            timeAgo = "1h ago",
            type = NotificationType.FOLLOWERS,
            thumbnailPalette = ArtPalette.ELECTRIC_BLUE
        ),
        AppNotification(
            id = "n4",
            initial = "L",
            avatarColor = F2FColors.DeepBlue,
            actor = "lina",
            actionText = "mentioned you in a post",
            timeAgo = "3h ago",
            type = NotificationType.MENTIONS,
            thumbnailPalette = ArtPalette.DEEP_BLUE
        )
    )

    val communities = mutableStateListOf(
        CommunityItem(
            id = "c1",
            name = "Slow Living Berlin",
            members = "4.2K members",
            description = "Weekly coffee walks, film photography, and screen-free Sundays.",
            badgeColor = F2FColors.ElectricBlue,
            isJoined = true
        ),
        CommunityItem(
            id = "c2",
            name = "Design Systems Circle",
            members = "11.8K members",
            description = "Product designers sharing crisp typography, tokens, and critiques.",
            badgeColor = F2FColors.AvatarTeal,
            isJoined = true
        ),
        CommunityItem(
            id = "c3",
            name = "Coastal Trails & Hikes",
            members = "6.5K members",
            description = "Offline weekend trail routes and sunrise photo meetups.",
            badgeColor = F2FColors.DeepBlue,
            isJoined = false
        )
    )

    val conversations = mutableStateListOf(
        ConversationThread(
            id = "t1",
            initial = "M",
            name = "Maya Lin",
            handle = "@maya.lin",
            avatarColor = F2FColors.ElectricBlue,
            lastMessage = "See you at the coffee walk on Saturday!",
            time = "2m",
            unreadCount = 2,
            messages = listOf(
                ChatMessage("m1", "Hey Amara! Loved your latest design post.", "10:14", false),
                ChatMessage("m2", "Thank you Maya! Are you joining the Kyoto meetup?", "10:16", true),
                ChatMessage("m3", "See you at the coffee walk on Saturday!", "10:18", false)
            )
        ),
        ConversationThread(
            id = "t2",
            initial = "J",
            name = "Jonas Weber",
            handle = "@jonas",
            avatarColor = F2FColors.AvatarTeal,
            lastMessage = "Stunning shot from the old town!",
            time = "1h",
            unreadCount = 0,
            messages = listOf(
                ChatMessage("m4", "Stunning shot from the old town!", "09:05", false),
                ChatMessage("m5", "Appreciate it Jonas! Let's shoot together soon.", "09:12", true)
            )
        ),
        ConversationThread(
            id = "t3",
            initial = "L",
            name = "Lina Costa",
            handle = "@lina",
            avatarColor = F2FColors.DeepBlue,
            lastMessage = "Shared the Berlin design meetup link",
            time = "3h",
            unreadCount = 0,
            messages = listOf(
                ChatMessage("m6", "Shared the Berlin design meetup link", "Yesterday", false)
            )
        )
    )

    fun toggleLike(postId: String) {
        val index = feedPosts.indexOfFirst { it.id == postId }
        if (index != -1) {
            val post = feedPosts[index]
            val nextLiked = !post.isLiked
            feedPosts[index] = post.copy(
                isLiked = nextLiked,
                likesCount = if (nextLiked) post.likesCount + 1 else post.likesCount - 1
            )
        }
    }

    fun toggleBookmark(postId: String) {
        val index = feedPosts.indexOfFirst { it.id == postId }
        if (index != -1) {
            val post = feedPosts[index]
            feedPosts[index] = post.copy(isBookmarked = !post.isBookmarked)
        }
    }

    fun toggleFollowSuggested(userId: String) {
        val index = suggestedUsers.indexOfFirst { it.id == userId }
        if (index != -1) {
            val user = suggestedUsers[index]
            suggestedUsers[index] = user.copy(isFollowing = !user.isFollowing)
        }
    }

    fun toggleCommunityJoin(communityId: String) {
        val index = communities.indexOfFirst { it.id == communityId }
        if (index != -1) {
            val item = communities[index]
            communities[index] = item.copy(isJoined = !item.isJoined)
        }
    }

    fun publishPost(caption: String, location: String, palette: ArtPalette) {
        val cleanCaption = caption.ifBlank { "Sharing a calm moment beyond the screen." }
        val cleanLocation = if (location.isBlank()) "Berlin, Germany · Just now" else "$location · Just now"
        val initial = currentUserName.firstOrNull()?.uppercase() ?: "A"
        val handle = currentUserHandle.removePrefix("@")

        feedPosts.add(
            0,
            FeedPost(
                id = "p_${System.currentTimeMillis()}",
                authorInitial = initial,
                authorName = handle,
                authorAvatarColor = F2FColors.ElectricBlue,
                locationAndTime = cleanLocation,
                artPalette = palette,
                likesCount = 1,
                isLiked = true,
                caption = cleanCaption,
                commentsCount = 0,
                previewCommentUser = "maya.lin",
                previewCommentText = "Welcome back!"
            )
        )
        profileGridPalettes.add(0, palette)
    }

    fun sendMessage(threadId: String, text: String) {
        if (text.isBlank()) return
        val index = conversations.indexOfFirst { it.id == threadId }
        if (index != -1) {
            val thread = conversations[index]
            val updatedMessages = thread.messages + ChatMessage(
                id = "msg_${System.currentTimeMillis()}",
                text = text.trim(),
                time = "Now",
                isFromMe = true
            )
            conversations[index] = thread.copy(
                lastMessage = text.trim(),
                time = "Now",
                unreadCount = 0,
                messages = updatedMessages
            )
        }
    }
}
