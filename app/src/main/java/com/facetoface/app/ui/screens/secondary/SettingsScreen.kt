package com.facetoface.app.ui.screens.secondary

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.facetoface.app.ui.components.F2FBackButton
import com.facetoface.app.ui.components.F2FIcons
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FRadius
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles

/**
 * 14-Settings
 */
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onLogOut: () -> Unit
) {
    var statusMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top App Bar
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
                text = "Settings",
                style = F2FTextStyles.Heading18Bold,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = F2FSpacing.Lg)
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Account",
                style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.MutedText)
            )
            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SettingsRowItem(
                    icon = F2FIcons.User,
                    title = "Account settings",
                    onClick = { statusMessage = "Account settings opened" }
                )
                SettingsRowItem(
                    icon = F2FIcons.Lock,
                    title = "Privacy",
                    onClick = { statusMessage = "Privacy preferences up to date" }
                )
                SettingsRowItem(
                    icon = F2FIcons.Bell,
                    title = "Notification preferences",
                    onClick = { statusMessage = "Push & email alerts enabled" }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Safety",
                style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.MutedText)
            )
            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SettingsRowItem(
                    icon = F2FIcons.Ban,
                    title = "Blocked accounts",
                    onClick = { statusMessage = "No blocked accounts" }
                )
                SettingsRowItem(
                    icon = F2FIcons.Shield,
                    title = "Security",
                    onClick = { statusMessage = "Two-factor protection active" }
                )
                SettingsRowItem(
                    icon = F2FIcons.HelpCircle,
                    title = "Help center",
                    onClick = { statusMessage = "FaceToFace Help Center" }
                )
            }

            if (statusMessage != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = statusMessage!!,
                    style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.ElectricBlue)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Outlined Red Log out Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .clip(RoundedCornerShape(F2FRadius.Md))
                    .clickable(onClick = onLogOut),
                shape = RoundedCornerShape(F2FRadius.Md),
                color = F2FColors.PureWhite,
                border = BorderStroke(1.dp, F2FColors.DangerBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = F2FIcons.LogOut,
                        contentDescription = "Log out",
                        tint = F2FColors.DangerRed,
                        modifier = Modifier.size(19.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Log out",
                        style = F2FTextStyles.Body15SemiBold.copy(
                            color = F2FColors.DangerRed,
                            fontSize = 14.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SettingsRowItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(F2FRadius.Md))
            .background(F2FColors.LightGraySurface)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = F2FColors.ElectricBlue,
            modifier = Modifier.size(19.dp)
        )
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = title,
            style = F2FTextStyles.Body15Medium.copy(
                color = F2FColors.CharcoalText,
                fontSize = 14.sp
            ),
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
