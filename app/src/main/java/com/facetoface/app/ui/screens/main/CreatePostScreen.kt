package com.facetoface.app.ui.screens.main

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.facetoface.app.model.FaceToFaceState
import com.facetoface.app.ui.components.ArtPalette
import com.facetoface.app.ui.components.F2FBackButton
import com.facetoface.app.ui.components.F2FIcons
import com.facetoface.app.ui.components.F2FLabeledTextField
import com.facetoface.app.ui.components.F2FPrimaryButton
import com.facetoface.app.ui.components.MountainLandscapeArt
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FRadius
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles

/**
 * 08-CreatePost
 */
@Composable
fun CreatePostScreen(
    state: FaceToFaceState,
    onBack: () -> Unit,
    onPublished: () -> Unit
) {
    var caption by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var hashtags by remember { mutableStateOf("") }
    val audiences = listOf("Everyone", "Followers", "Close friends")
    var audienceIndex by remember { mutableIntStateOf(0) }

    val palettes = ArtPalette.entries
    var paletteIndex by remember { mutableIntStateOf(0) }
    val selectedPalette = palettes[paletteIndex % palettes.size]

    val publishAction = {
        val fullCaption = buildString {
            append(caption.trim())
            if (hashtags.isNotBlank()) {
                if (isNotEmpty()) append(" ")
                append(hashtags.trim())
            }
        }
        state.publishPost(
            caption = fullCaption,
            location = location.trim(),
            palette = selectedPalette
        )
        onPublished()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .padding(horizontal = F2FSpacing.Sm)
        ) {
            F2FBackButton(
                onClick = onBack,
                modifier = Modifier.align(Alignment.CenterStart)
            )
            Text(
                text = "New post",
                style = F2FTextStyles.Heading18Bold,
                modifier = Modifier.align(Alignment.Center)
            )
            Text(
                text = "Share",
                style = F2FTextStyles.Body15SemiBold.copy(color = F2FColors.ElectricBlue),
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(F2FRadius.Sm))
                    .clickable { publishAction() }
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = F2FSpacing.Lg)
        ) {
            // Square media preview (tap to cycle artwork palette)
            MountainLandscapeArt(
                palette = selectedPalette,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.05f)
                    .clickable { paletteIndex += 1 }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Media picker selector pill
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .clip(RoundedCornerShape(F2FRadius.Md))
                    .background(F2FColors.LightGraySurface)
                    .clickable { paletteIndex += 1 },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Select from gallery · Camera · Video",
                    style = F2FTextStyles.Caption12Medium.copy(
                        color = F2FColors.MutedText,
                        fontSize = 12.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            F2FLabeledTextField(
                label = "Caption",
                value = caption,
                onValueChange = { caption = it },
                placeholder = "Write something meaningful...",
                singleLine = false,
                minHeight = 96.dp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                CreateOptionRow(
                    icon = F2FIcons.MapPin,
                    text = if (location.isBlank()) "Add location" else location,
                    onClick = {
                        location = if (location.isBlank()) "Kyoto, Japan" else ""
                    }
                )
                CreateOptionRow(
                    icon = F2FIcons.Hash,
                    text = if (hashtags.isBlank()) "Add hashtags" else hashtags,
                    onClick = {
                        hashtags = if (hashtags.isBlank()) "#slowliving" else ""
                    }
                )
                CreateOptionRow(
                    icon = F2FIcons.Users,
                    text = "Audience: ${audiences[audienceIndex]}",
                    onClick = {
                        audienceIndex = (audienceIndex + 1) % audiences.size
                    }
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = F2FSpacing.Lg, vertical = 12.dp)
        ) {
            F2FPrimaryButton(
                text = "Publish",
                onClick = { publishAction() },
                height = 50.dp
            )
        }
    }
}

@Composable
private fun CreateOptionRow(
    icon: ImageVector,
    text: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(RoundedCornerShape(F2FRadius.Md))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(F2FRadius.Md),
        color = F2FColors.PureWhite,
        border = BorderStroke(1.dp, F2FColors.BorderDefault)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = F2FColors.MutedText,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = text,
                style = F2FTextStyles.Body15Regular.copy(fontSize = 14.sp),
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = F2FIcons.ChevronRight,
                contentDescription = null,
                tint = F2FColors.MutedText,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
