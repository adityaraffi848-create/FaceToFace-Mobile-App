package com.facetoface.app.ui.screens.main

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.facetoface.app.model.FaceToFaceState
import com.facetoface.app.ui.components.ArtPalette
import com.facetoface.app.ui.components.F2FIcons
import com.facetoface.app.ui.components.MountainLandscapeArt
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FRadius
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles

/**
 * 10-Profile
 */
@Composable
fun ProfileScreen(
    state: FaceToFaceState,
    onOpenSettings: () -> Unit,
    onOpenChat: () -> Unit,
    onOpenCommunity: () -> Unit
) {
    var selectedProfileTab by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
    ) {
        // Textured Crimson / Dark-Red Profile Header Banner matching 10-Profile
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(176.dp)
        ) {
            // Atmospheric crimson banner canvas
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(152.dp)
            ) {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            F2FColors.CrimsonDark,
                            F2FColors.CrimsonMid,
                            Color(0xFF991B1B),
                            F2FColors.CrimsonDark
                        )
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFD97706).copy(alpha = 0.45f), Color.Transparent),
                        center = Offset(size.width * 0.56f, size.height * 0.48f),
                        radius = size.width * 0.42f
                    )
                )
            }

            // Top row: @handle + settings trigger icon
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = F2FSpacing.Lg, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = state.currentUserHandle,
                    color = F2FColors.PureWhite,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onOpenSettings),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = F2FIcons.Sparkles,
                        contentDescription = "Settings",
                        tint = F2FColors.PureWhite,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            // Overlapping Portrait Avatar bottom-left
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = F2FSpacing.Lg)
                    .size(84.dp)
                    .clip(CircleShape)
                    .background(F2FColors.PureWhite)
                    .border(2.dp, F2FColors.PureWhite, CircleShape)
                    .padding(2.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFDBEAFE)),
                contentAlignment = Alignment.Center
            ) {
                // Clean illustrated avatar portrait
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawRect(color = Color(0xFFE2E8F0))
                    // Hijab / hair silhouette
                    drawCircle(
                        color = Color(0xFFF8FAFC),
                        radius = size.width * 0.38f,
                        center = Offset(size.width * 0.5f, size.height * 0.54f)
                    )
                    // Face
                    drawCircle(
                        color = Color(0xFFF5D0C5),
                        radius = size.width * 0.22f,
                        center = Offset(size.width * 0.5f, size.height * 0.44f)
                    )
                    // Shoulders
                    drawCircle(
                        color = Color(0xFF60A5FA),
                        radius = size.width * 0.42f,
                        center = Offset(size.width * 0.5f, size.height * 0.96f)
                    )
                }
            }

            // Name & stats aligned inside right side of banner
            Column(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = F2FSpacing.Lg, bottom = 30.dp)
                    .width(230.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = state.currentUserName,
                    color = F2FColors.PureWhite,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ProfileStat(count = "${115 + state.profileGridPalettes.size}", label = "Posts")
                    ProfileStat(count = "8.2K", label = "Followers")
                    ProfileStat(count = "391", label = "Following")
                }
            }
        }

        // Bio section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = F2FSpacing.Lg)
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Product designer ·",
                style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.CharcoalText, fontSize = 13.sp)
            )
            Text(
                text = "Lagos to Berlin",
                style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.CharcoalText, fontSize = 13.sp)
            )
            Text(
                text = "Building calm things for loud places.",
                style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.MutedText, fontSize = 13.sp)
            )
            Text(
                text = "sajda mutiah officials account",
                style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.MutedText, fontSize = 12.sp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Followed + Message buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { state.isFollowingProfile = !state.isFollowingProfile },
                    modifier = Modifier
                        .weight(1.7f)
                        .height(44.dp),
                    shape = RoundedCornerShape(F2FRadius.Full),
                    border = BorderStroke(1.dp, F2FColors.BorderDefault),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = F2FColors.PureWhite,
                        contentColor = F2FColors.CharcoalText
                    )
                ) {
                    Text(
                        text = if (state.isFollowingProfile) "Followed" else "Follow",
                        style = F2FTextStyles.Body15SemiBold.copy(fontSize = 14.sp)
                    )
                }

                Button(
                    onClick = onOpenChat,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp),
                    shape = RoundedCornerShape(F2FRadius.Full),
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = F2FColors.ElectricBlue,
                        contentColor = F2FColors.PureWhite
                    ),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
                ) {
                    Text(
                        text = "Message",
                        style = F2FTextStyles.Body15SemiBold.copy(
                            color = F2FColors.PureWhite,
                            fontSize = 14.sp
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(thickness = 1.dp, color = F2FColors.LightGraySurface)

        // 3 Profile tabs
        Row(modifier = Modifier.fillMaxWidth()) {
            ProfileTabIcon(
                icon = F2FIcons.LayoutGrid,
                selected = selectedProfileTab == 0,
                onClick = { selectedProfileTab = 0 },
                modifier = Modifier.weight(1f)
            )
            ProfileTabIcon(
                icon = F2FIcons.Users,
                selected = selectedProfileTab == 1,
                onClick = {
                    selectedProfileTab = 1
                    onOpenCommunity()
                },
                modifier = Modifier.weight(1f)
            )
            ProfileTabIcon(
                icon = F2FIcons.Heart,
                selected = selectedProfileTab == 2,
                onClick = { selectedProfileTab = 2 },
                modifier = Modifier.weight(1f)
            )
        }

        // 3-Column Posts Grid
        val itemsToDisplay = if (selectedProfileTab == 2) {
            listOf(
                ArtPalette.TEAL, ArtPalette.ELECTRIC_BLUE, ArtPalette.DEEP_BLUE,
                ArtPalette.ROYAL, ArtPalette.SLATE, ArtPalette.TEAL
            )
        } else {
            state.profileGridPalettes
        }

        val rows = itemsToDisplay.chunked(3)
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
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

@Composable
private fun ProfileStat(count: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = count,
            color = F2FColors.PureWhite,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
        Text(
            text = label,
            color = F2FColors.PureWhite.copy(alpha = 0.8f),
            fontSize = 11.sp
        )
    }
}

@Composable
private fun ProfileTabIcon(
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .height(46.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(2.dp))
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) F2FColors.ElectricBlue else F2FColors.MutedText,
            modifier = Modifier.size(20.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth(0.55f)
                .height(2.dp)
                .offset(y = 0.dp)
                .background(if (selected) F2FColors.ElectricBlue else Color.Transparent)
        )
    }
}
