package com.facetoface.app.ui.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.facetoface.app.ui.components.F2FBackButton
import com.facetoface.app.ui.components.F2FIcons
import com.facetoface.app.ui.components.F2FLabeledTextField
import com.facetoface.app.ui.components.F2FOutlinedSocialButton
import com.facetoface.app.ui.components.F2FPrimaryButton
import com.facetoface.app.ui.components.FaceToFaceLogo
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.F2FRadius
import com.facetoface.app.ui.theme.F2FSpacing
import com.facetoface.app.ui.theme.F2FTextStyles
import kotlinx.coroutines.delay

/**
 * 01-Welcome
 * Deep blue (#0B2A6F) canvas with overlapping electric blue (#2563EB) top-right circle,
 * FaceToFace logo, tagline, and primary/outlined onboarding buttons.
 */
@Composable
fun WelcomeScreen(
    onCreateAccount: () -> Unit,
    onAlreadyHaveAccount: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.DeepBlue)
    ) {
        // Large decorative Electric Blue circle top-right
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = F2FColors.ElectricBlue,
                radius = size.width * 0.46f,
                center = Offset(size.width * 0.86f, size.height * 0.14f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = F2FSpacing.Xl),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(1.1f))

            FaceToFaceLogo(circleSize = 46.dp)

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "FaceToFace",
                style = F2FTextStyles.Display34Bold.copy(
                    color = F2FColors.PureWhite,
                    fontSize = 32.sp
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Connect Beyond the Screen.",
                style = F2FTextStyles.Body15Regular.copy(
                    color = F2FColors.PureWhite.copy(alpha = 0.85f)
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "CONNECT · SHARE · DISCOVER",
                color = F2FColors.AccentCyan,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.4.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.weight(1.35f))

            F2FPrimaryButton(
                text = "Create account",
                onClick = onCreateAccount,
                height = 52.dp
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onAlreadyHaveAccount,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(F2FRadius.Full),
                border = BorderStroke(1.dp, F2FColors.ElectricBlue.copy(alpha = 0.75f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.Transparent,
                    contentColor = F2FColors.PureWhite
                )
            ) {
                Text(
                    text = "I already have an account",
                    style = F2FTextStyles.Body15SemiBold.copy(color = F2FColors.PureWhite)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "By continuing you agree to our Terms and Privacy Policy",
                fontSize = 11.sp,
                color = F2FColors.PureWhite.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

/**
 * 02-Login
 */
@Composable
fun LoginScreen(
    onBack: () -> Unit,
    onForgotPassword: () -> Unit,
    onLoginSuccess: () -> Unit,
    onGoToRegister: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = F2FSpacing.Xl)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        F2FBackButton(onClick = onBack, modifier = Modifier.padding(start = 0.dp))

        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Welcome back", style = F2FTextStyles.Title28Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Log in to continue connecting.",
            style = F2FTextStyles.Body15Regular.copy(color = F2FColors.MutedText)
        )

        Spacer(modifier = Modifier.height(24.dp))
        F2FLabeledTextField(
            label = "Email or username",
            value = email,
            onValueChange = { email = it },
            placeholder = "you@example.com",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(16.dp))
        F2FLabeledTextField(
            label = "Password",
            value = password,
            onValueChange = { password = it },
            placeholder = "••••••••",
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        Spacer(modifier = Modifier.height(10.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
            Text(
                text = "Forgot password?",
                style = F2FTextStyles.Caption12SemiBold.copy(color = F2FColors.ElectricBlue),
                modifier = Modifier
                    .clip(RoundedCornerShape(F2FRadius.Sm))
                    .clickable(onClick = onForgotPassword)
                    .padding(vertical = 4.dp, horizontal = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))
        F2FPrimaryButton(text = "Log in", onClick = onLoginSuccess, height = 50.dp)

        Spacer(modifier = Modifier.height(22.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = F2FColors.BorderDefault)
            Text(
                text = "or",
                style = F2FTextStyles.Caption12Medium,
                modifier = Modifier.padding(horizontal = 14.dp)
            )
            HorizontalDivider(modifier = Modifier.weight(1f), color = F2FColors.BorderDefault)
        }

        Spacer(modifier = Modifier.height(22.dp))
        F2FOutlinedSocialButton(text = "Continue with Google", onClick = onLoginSuccess)
        Spacer(modifier = Modifier.height(12.dp))
        F2FOutlinedSocialButton(text = "Continue with Apple", onClick = onLoginSuccess)

        Spacer(modifier = Modifier.weight(1f, fill = true))
        Spacer(modifier = Modifier.height(32.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = F2FColors.MutedText)) {
                        append("New here? ")
                    }
                    withStyle(SpanStyle(color = F2FColors.MutedText, fontWeight = FontWeight.SemiBold)) {
                        append("Create account")
                    }
                },
                style = F2FTextStyles.Caption12Medium,
                modifier = Modifier
                    .clickable(onClick = onGoToRegister)
                    .padding(8.dp)
            )
        }
    }
}

/**
 * 03-Register
 */
@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    onSignUp: (fullName: String, username: String) -> Unit,
    onGoToLogin: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = F2FSpacing.Xl)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        F2FBackButton(onClick = onBack)

        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Create your account", style = F2FTextStyles.Title28Bold)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Join people who value real connection.",
            style = F2FTextStyles.Body15Regular.copy(color = F2FColors.MutedText)
        )

        Spacer(modifier = Modifier.height(22.dp))
        F2FLabeledTextField(
            label = "Full name",
            value = fullName,
            onValueChange = { fullName = it },
            placeholder = "Amara Okafor"
        )
        Spacer(modifier = Modifier.height(14.dp))
        F2FLabeledTextField(
            label = "Username",
            value = username,
            onValueChange = { username = it },
            placeholder = "@amara.okafor"
        )
        Spacer(modifier = Modifier.height(14.dp))
        F2FLabeledTextField(
            label = "Email",
            value = email,
            onValueChange = { email = it },
            placeholder = "amara@example.com",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )
        Spacer(modifier = Modifier.height(14.dp))
        F2FLabeledTextField(
            label = "Password",
            value = password,
            onValueChange = { password = it },
            placeholder = "At least 8 characters",
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )

        Spacer(modifier = Modifier.height(24.dp))
        F2FPrimaryButton(
            text = "Sign up",
            onClick = {
                onSignUp(
                    fullName.ifBlank { "Amara Okafor" },
                    username.ifBlank { "@amara.okafor" }
                )
            },
            height = 50.dp
        )

        Spacer(modifier = Modifier.height(16.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                text = "Already have an account? Log in",
                style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.MutedText),
                modifier = Modifier
                    .clickable(onClick = onGoToLogin)
                    .padding(8.dp)
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

/**
 * 04-ForgetPassword
 */
@Composable
fun ForgotPasswordScreen(
    onBack: () -> Unit,
    onBackToLogin: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var sentMessage by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = F2FSpacing.Xl)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        F2FBackButton(onClick = onBack)

        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(F2FRadius.Md))
                .background(F2FColors.SoftBlueTint),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = F2FIcons.Lock,
                contentDescription = null,
                tint = F2FColors.ElectricBlue,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Forgot password?", style = F2FTextStyles.Title28Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Enter your email and we will send you a link to reset your password.",
            style = F2FTextStyles.Body15Regular.copy(color = F2FColors.MutedText)
        )

        Spacer(modifier = Modifier.height(24.dp))
        F2FLabeledTextField(
            label = "Email",
            value = email,
            onValueChange = { email = it },
            placeholder = "you@example.com",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(20.dp))
        F2FPrimaryButton(
            text = "Send reset link",
            onClick = { sentMessage = true },
            height = 50.dp
        )

        if (sentMessage) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Reset link sent! Check your inbox.",
                style = F2FTextStyles.Caption12Medium.copy(color = F2FColors.ElectricBlue),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                text = "Back to log in",
                style = F2FTextStyles.Caption12SemiBold.copy(color = F2FColors.ElectricBlue),
                modifier = Modifier
                    .clickable(onClick = onBackToLogin)
                    .padding(8.dp)
            )
        }
    }
}

/**
 * 05-Verification
 */
@Composable
fun VerificationScreen(
    onBack: () -> Unit,
    onVerified: () -> Unit
) {
    var code by remember { mutableStateOf("48") }
    var secondsLeft by remember { mutableIntStateOf(42) }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(secondsLeft) {
        if (secondsLeft > 0) {
            delay(1000L)
            secondsLeft -= 1
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(F2FColors.PureWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = F2FSpacing.Xl)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        F2FBackButton(onClick = onBack)

        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Verify your account", style = F2FTextStyles.Title28Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Enter the 6-digit code sent to a***@example.com",
            style = F2FTextStyles.Body15Regular.copy(color = F2FColors.MutedText)
        )

        Spacer(modifier = Modifier.height(26.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            // Hidden input capturing keyboard typing for the 6 OTP boxes
            BasicTextField(
                value = code,
                onValueChange = { next ->
                    val filtered = next.filter { it.isDigit() }.take(6)
                    code = filtered
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                modifier = Modifier
                    .size(1.dp)
                    .alpha(0f)
                    .focusRequester(focusRequester)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (i in 0 until 6) {
                    val char = code.getOrNull(i)?.toString() ?: ""
                    val isActive = i == code.length.coerceAtMost(5)
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .clip(RoundedCornerShape(F2FRadius.Md))
                            .background(F2FColors.LightGraySurface)
                            .then(
                                if (isActive) {
                                    Modifier.border(
                                        width = 1.5.dp,
                                        color = F2FColors.ElectricBlue,
                                        shape = RoundedCornerShape(F2FRadius.Md)
                                    )
                                } else Modifier
                            )
                            .clickable { focusRequester.requestFocus() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = char,
                            style = F2FTextStyles.Heading18Bold.copy(color = F2FColors.CharcoalText)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
        F2FPrimaryButton(text = "Verify", onClick = onVerified, height = 50.dp)

        Spacer(modifier = Modifier.height(16.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            val formatted = secondsLeft.toString().padStart(2, '0')
            Text(
                text = if (secondsLeft > 0) "Resend code in 00:$formatted" else "Resend code",
                style = F2FTextStyles.Caption12Medium.copy(
                    color = if (secondsLeft > 0) F2FColors.MutedText else F2FColors.ElectricBlue
                ),
                modifier = Modifier
                    .clickable(enabled = secondsLeft == 0) {
                        secondsLeft = 42
                    }
                    .padding(8.dp)
            )
        }
    }
}
