package com.facetoface.app.ui.screens.main

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.facetoface.app.ui.components.F2FFilterChipRow
import com.facetoface.app.ui.components.F2FIcons
import com.facetoface.app.ui.components.InitialAvatar
import com.facetoface.app.ui.components.MountainLandscapeArt
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FRadius
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles

/**
 * 07-Explore
 */
@Composable
fun ExploreScreen(
    state: FaceToFaceState,
    onOpenCommunity: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedChip by remember { mutableStateOf("For you") }
    val categories = listOf("For you", "Travel", "Design", "Music", "Food")

    val filteredTopics = remember(searchQuery, state.trendingTopics) {
        if (searchQuery.isBlank()) state.trendingTopics
        else state.trendingTopics.filter {
            it.tag.contains(searchQuery, ignoreCase = true) ||
                it.category.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = F2FSpacing.Lg)
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        // Search pill bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .clip(RoundedCornerShape(F2FRadius.Full))
                .background(F2FColors.LightGraySurface)
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = F2FIcons.Search,
                contentDescription = "Search",
                tint = F2FColors.MutedText,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            BasicTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                singleLine = true,
                textStyle = F2FTextStyles.Body15Regular.copy(fontSize = 14.sp),
                cursorBrush = SolidColor(F2FColors.ElectricBlue),
                modifier = Modifier.fillMaxWidth(),
                decorationBox = { inner ->
                    if (searchQuery.isEmpty()) {
                        Text(
                            text = "Search people, topics, communities",
                            style = F2FTextStyles.Caption12Medium.copy(
                                color = F2FColors.MutedText,
                                fontSize = 13.sp
                            )
                        )
                    }
                    inner()
                }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Filter Chips
        Box(modifier = Modifier.horizontalScroll(rememberScrollState())) {
            F2FFilterChipRow(
                items = categories,
                selectedItem = selectedChip,
                onSelect = { selectedChip = it }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Trending topics", style = F2FTextStyles.Heading18Bold)
            Text(
                text = "Communities",
                style = F2FTextStyles.Caption12SemiBold.copy(color = F2FColors.ElectricBlue),
                modifier = Modifier
                    .clip(RoundedCornerShape(F2FRadius.Sm))
                    .clickable(onClick = onOpenCommunity)
                    .padding(4.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Trending topic cards
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            filteredTopics.forEach { topic ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(F2FRadius.Md))
                        .background(F2FColors.LightGraySurface)
                        .clickable { searchQuery = topic.tag }
                        .padding(horizontal = 16.dp, vertical = 13.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = topic.tag,
                        style = F2FTextStyles.Body15SemiBold.copy(
                            color = F2FColors.ElectricBlue,
                            fontSize = 14.sp
                        )
                    )
                    Text(
                        text = topic.postsCount,
                        style = F2FTextStyles.Caption12Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Suggested for you", style = F2FTextStyles.Heading18Bold)
        Spacer(modifier = Modifier.height(12.dp))

        // 3 Suggested cards side by side
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            state.suggestedUsers.forEach { user ->
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(F2FRadius.Md),
                    color = F2FColors.PureWhite,
                    border = BorderStroke(1.dp, F2FColors.BorderDefault)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        InitialAvatar(
                            initial = user.initial,
                            backgroundColor = user.avatarColor,
                            size = 44.dp,
                            fontSizeSp = 16
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = user.name,
                            style = F2FTextStyles.Caption12SemiBold.copy(fontSize = 13.sp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = { state.toggleFollowSuggested(user.id) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(30.dp),
                            shape = RoundedCornerShape(F2FRadius.Full),
                            contentPadding = PaddingValues(0.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (user.isFollowing) F2FColors.LightGraySurface else F2FColors.ElectricBlue,
                                contentColor = if (user.isFollowing) F2FColors.CharcoalText else F2FColors.PureWhite
                            ),
                            elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
                        ) {
                            Text(
                                text = if (user.isFollowing) "Following" else "Follow",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))
        Text(text = "Popular posts", style = F2FTextStyles.Heading18Bold)
        Spacer(modifier = Modifier.height(12.dp))

        // 3-column Popular posts grid
        val rows = state.popularPostPalettes.chunked(3)
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    rowItems.forEach { palette ->
                        MountainLandscapeArt(
                            palette = palette,
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                        )
                    }
                    repeat(3 - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
