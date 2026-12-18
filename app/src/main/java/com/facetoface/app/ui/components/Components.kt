package com.facetoface.app.ui.components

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FRadius
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles

/**
 * Dual overlapping circles brand logo for FaceToFace:
 * Left electric blue (#2563EB) + Right translucent cyan (#22D3EE).
 */
@Composable
fun FaceToFaceLogo(
    circleSize: Dp = 24.dp,
    modifier: Modifier = Modifier
) {
    val totalWidth = circleSize * 1.55f
    Box(modifier = modifier.size(width = totalWidth, height = circleSize)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val r = size.height / 2f
            drawCircle(
                color = F2FColors.ElectricBlue,
                radius = r,
                center = Offset(r, r)
            )
            drawCircle(
                color = F2FColors.AccentCyan.copy(alpha = 0.88f),
                radius = r,
                center = Offset(size.width - r, r)
            )
        }
    }
}

/**
 * Mountain + sun illustration used across Feed, Explore, CreatePost, Notifications, and Profile grids,
 * matching the exact geometric silhouette and color palettes in the design mocks.
 */
enum class ArtPalette(val skyColor: Color, val mountainBack: Color, val mountainFront: Color) {
    ELECTRIC_BLUE(Color(0xFF3B82F6), Color(0xFF60A5FA), Color(0xFF93C5FD)),
    TEAL(Color(0xFF0891B2), Color(0xFF22D3EE), Color(0xFF67E8F9)),
    DEEP_BLUE(Color(0xFF1E3A8A), Color(0xFF3B5998), Color(0xFF64748B)),
    SLATE(Color(0xFF475569), Color(0xFF64748B), Color(0xFF94A3B8)),
    ROYAL(Color(0xFF2563EB), Color(0xFF3B82F6), Color(0xFF60A5FA))
}

@Composable
fun MountainLandscapeArt(
    palette: ArtPalette = ArtPalette.ELECTRIC_BLUE,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        drawRect(color = palette.skyColor)

        val w = size.width
        val h = size.height

        // Sun circle top-right
        drawCircle(
            color = F2FColors.PureWhite,
            radius = minOf(w, h) * 0.085f,
            center = Offset(w * 0.78f, h * 0.24f)
        )

        // Left mountain peak
        val leftPeak = Path().apply {
            moveTo(0f, h)
            lineTo(w * 0.30f, h * 0.50f)
            lineTo(w * 0.72f, h)
            close()
        }
        drawPath(leftPeak, color = palette.mountainBack.copy(alpha = 0.78f))

        // Right mountain peak
        val rightPeak = Path().apply {
            moveTo(w * 0.34f, h)
            lineTo(w * 0.72f, h * 0.44f)
            lineTo(w, h * 0.78f)
            lineTo(w, h)
            close()
        }
        drawPath(rightPeak, color = palette.mountainFront.copy(alpha = 0.58f))
    }
}

@Composable
fun F2FBackButton(
    onClick: () -> Unit,
    tint: Color = F2FColors.CharcoalText,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(F2FSpacing.MinTouchTarget)
            .clip(CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = F2FIcons.ChevronLeft,
            contentDescription = "Back",
            tint = tint,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun F2FPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    height: Dp = 52.dp
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(height),
        shape = RoundedCornerShape(F2FRadius.Full),
        colors = ButtonDefaults.buttonColors(
            containerColor = F2FColors.ElectricBlue,
            contentColor = F2FColors.PureWhite
        ),
        elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
    ) {
        Text(
            text = text,
            style = F2FTextStyles.Body15SemiBold.copy(color = F2FColors.PureWhite)
        )
    }
}

@Composable
fun F2FGhostButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    borderColor: Color = F2FColors.ElectricBlue,
    textColor: Color = F2FColors.ElectricBlue,
    height: Dp = 48.dp
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(height),
        shape = RoundedCornerShape(F2FRadius.Full),
        border = BorderStroke(1.dp, borderColor),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color.Transparent,
            contentColor = textColor
        ),
        contentPadding = PaddingValues(horizontal = 24.dp)
    ) {
        Text(
            text = text,
            style = F2FTextStyles.Body15SemiBold.copy(color = textColor)
        )
    }
}

@Composable
fun F2FOutlinedSocialButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(F2FRadius.Full),
        border = BorderStroke(1.dp, F2FColors.BorderDefault),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = F2FColors.PureWhite,
            contentColor = F2FColors.CharcoalText
        )
    ) {
        Text(
            text = text,
            style = F2FTextStyles.Body15SemiBold.copy(color = F2FColors.CharcoalText)
        )
    }
}

@Composable
fun F2FLabeledTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true,
    minHeight: Dp = 48.dp
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.MutedText)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(minHeight)
                .clip(RoundedCornerShape(F2FRadius.Md))
                .background(F2FColors.LightGraySurface)
                .padding(horizontal = F2FSpacing.Lg),
            contentAlignment = if (singleLine) Alignment.CenterStart else Alignment.TopStart
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = singleLine,
                visualTransformation = visualTransformation,
                keyboardOptions = keyboardOptions,
                textStyle = F2FTextStyles.Body15Regular.copy(color = F2FColors.CharcoalText),
                cursorBrush = SolidColor(F2FColors.ElectricBlue),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = if (singleLine) 0.dp else 12.dp),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = F2FTextStyles.Body15Regular.copy(color = F2FColors.MutedText.copy(alpha = 0.7f))
                        )
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Composable
fun InitialAvatar(
    initial: String,
    backgroundColor: Color,
    size: Dp = 40.dp,
    fontSizeSp: Int = 15,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = initial,
            color = F2FColors.PureWhite,
            fontWeight = FontWeight.Bold,
            fontSize = fontSizeSp.sp
        )
    }
}

@Composable
fun StoryAvatarItem(
    initial: String,
    label: String,
    avatarColor: Color,
    ringColors: List<Color>,
    onClick: () -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(62.dp)
                .border(
                    width = 2.dp,
                    brush = Brush.linearGradient(ringColors),
                    shape = CircleShape
                )
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            InitialAvatar(
                initial = initial,
                backgroundColor = avatarColor,
                size = 52.dp,
                fontSizeSp = 17
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = F2FTextStyles.Caption12Medium.copy(
                color = F2FColors.CharcoalText,
                fontSize = 11.sp
            )
        )
    }
}

enum class MainTab(val label: String) {
    HOME("Home"),
    EXPLORE("Explore"),
    CREATE("Create"),
    ALERTS("Alerts"),
    PROFILE("Profile")
}

@Composable
fun F2FBottomNavigationBar(
    currentTab: MainTab,
    onSelectTab: (MainTab) -> Unit,
    onCreateClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(F2FColors.PureWhite)
            .navigationBarsPadding()
    ) {
        HorizontalDivider(thickness = 1.dp, color = F2FColors.BorderDefault)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = F2FSpacing.Sm),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            BottomNavItem(
                icon = F2FIcons.Home,
                label = "Home",
                selected = currentTab == MainTab.HOME,
                usePillHighlight = true,
                onClick = { onSelectTab(MainTab.HOME) }
            )
            BottomNavItem(
                icon = F2FIcons.Search,
                label = "Explore",
                selected = currentTab == MainTab.EXPLORE,
                usePillHighlight = false,
                onClick = { onSelectTab(MainTab.EXPLORE) }
            )
            // Center Electric Blue '+' FAB pill matching the screenshot
            Box(
                modifier = Modifier
                    .width(50.dp)
                    .height(38.dp)
                    .clip(RoundedCornerShape(F2FRadius.Full))
                    .background(F2FColors.ElectricBlue)
                    .clickable(onClick = onCreateClick),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = F2FIcons.Plus,
                    contentDescription = "Create post",
                    tint = F2FColors.PureWhite,
                    modifier = Modifier.size(22.dp)
                )
            }
            BottomNavItem(
                icon = F2FIcons.Bell,
                label = "Alerts",
                selected = currentTab == MainTab.ALERTS,
                usePillHighlight = false,
                onClick = { onSelectTab(MainTab.ALERTS) }
            )
            BottomNavItem(
                icon = F2FIcons.User,
                label = "Profile",
                selected = currentTab == MainTab.PROFILE,
                usePillHighlight = false,
                onClick = { onSelectTab(MainTab.PROFILE) }
            )
        }
    }
}

@Composable
private fun BottomNavItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    usePillHighlight: Boolean,
    onClick: () -> Unit
) {
    val activeColor = F2FColors.ElectricBlue
    val inactiveColor = F2FColors.MutedText
    val tint = if (selected) activeColor else inactiveColor

    Box(
        modifier = Modifier
            .size(width = 60.dp, height = 50.dp)
            .clip(RoundedCornerShape(F2FRadius.Full))
            .background(if (selected && usePillHighlight) F2FColors.BorderDefault.copy(alpha = 0.7f) else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = tint,
                modifier = Modifier.size(21.dp)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                fontSize = 10.sp,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                color = tint,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun F2FFilterChipRow(
    items: List<String>,
    selectedItem: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(F2FSpacing.Sm)
    ) {
        items.forEach { item ->
            val selected = item == selectedItem
            Surface(
                shape = RoundedCornerShape(F2FRadius.Full),
                color = if (selected) F2FColors.ElectricBlue else F2FColors.LightGraySurface,
                modifier = Modifier
                    .height(34.dp)
                    .clickable { onSelect(item) }
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item,
                        style = F2FTextStyles.Caption12Medium.copy(
                            color = if (selected) F2FColors.PureWhite else F2FColors.CharcoalText,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                        )
                    )
                }
            }
        }
    }
}
