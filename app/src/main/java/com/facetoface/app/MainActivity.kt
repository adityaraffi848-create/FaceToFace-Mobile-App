package com.facetoface.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.facetoface.app.model.FaceToFaceState
import com.facetoface.app.ui.components.F2FBottomNavigationBar
import com.facetoface.app.ui.components.MainTab
import com.facetoface.app.ui.screens.auth.ForgotPasswordScreen
import com.facetoface.app.ui.screens.auth.LoginScreen
import com.facetoface.app.ui.screens.auth.RegisterScreen
import com.facetoface.app.ui.screens.auth.VerificationScreen
import com.facetoface.app.ui.screens.auth.WelcomeScreen
import com.facetoface.app.ui.screens.main.CreatePostScreen
import com.facetoface.app.ui.screens.main.ExploreScreen
import com.facetoface.app.ui.screens.main.HomeFeedScreen
import com.facetoface.app.ui.screens.main.NotificationsScreen
import com.facetoface.app.ui.screens.main.ProfileScreen
import com.facetoface.app.ui.screens.secondary.ChatScreen
import com.facetoface.app.ui.screens.secondary.CommunityScreen
import com.facetoface.app.ui.screens.secondary.MessagesScreen
import com.facetoface.app.ui.screens.secondary.SettingsScreen
import com.facetoface.app.ui.theme.F2FColors
import com.facetoface.app.ui.theme.FaceToFaceTheme

object Routes {
    const val WELCOME = "welcome"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val FORGOT_PASSWORD = "forgot_password"
    const val VERIFICATION = "verification"
    const val MAIN = "main"
    const val CREATE_POST = "create_post"
    const val SETTINGS = "settings"
    const val COMMUNITY = "community"
    const val MESSAGES = "messages"
    const val CHAT = "chat/{threadId}"

    fun chat(threadId: String) = "chat/$threadId"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FaceToFaceTheme {
                FaceToFaceApp()
            }
        }
    }
}

@Composable
fun FaceToFaceApp() {
    val navController = rememberNavController()
    val appState = remember { FaceToFaceState() }
    var currentTab by rememberSaveable { mutableStateOf(MainTab.HOME) }

    NavHost(
        navController = navController,
        startDestination = Routes.WELCOME
    ) {
        composable(Routes.WELCOME) {
            WelcomeScreen(
                onCreateAccount = { navController.navigate(Routes.REGISTER) },
                onAlreadyHaveAccount = { navController.navigate(Routes.LOGIN) }
            )
        }

        composable(Routes.LOGIN) {
            LoginScreen(
                onBack = { navController.popBackStack() },
                onForgotPassword = { navController.navigate(Routes.FORGOT_PASSWORD) },
                onLoginSuccess = {
                    currentTab = MainTab.HOME
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                },
                onGoToRegister = { navController.navigate(Routes.REGISTER) }
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                onBack = { navController.popBackStack() },
                onSignUp = { fullName, username ->
                    appState.currentUserName = fullName
                    appState.currentUserHandle = if (username.startsWith("@")) username else "@$username"
                    navController.navigate(Routes.VERIFICATION)
                },
                onGoToLogin = { navController.navigate(Routes.LOGIN) }
            )
        }

        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                onBack = { navController.popBackStack() },
                onBackToLogin = { navController.popBackStack() }
            )
        }

        composable(Routes.VERIFICATION) {
            VerificationScreen(
                onBack = { navController.popBackStack() },
                onVerified = {
                    currentTab = MainTab.HOME
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.MAIN) {
            Scaffold(
                containerColor = F2FColors.PureWhite,
                bottomBar = {
                    F2FBottomNavigationBar(
                        currentTab = currentTab,
                        onSelectTab = { tab -> currentTab = tab },
                        onCreateClick = { navController.navigate(Routes.CREATE_POST) }
                    )
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = innerPadding.calculateBottomPadding())
                ) {
                    when (currentTab) {
                        MainTab.HOME -> HomeFeedScreen(
                            state = appState,
                            onOpenAlerts = { currentTab = MainTab.ALERTS },
                            onOpenMessages = { navController.navigate(Routes.MESSAGES) }
                        )
                        MainTab.EXPLORE -> ExploreScreen(
                            state = appState,
                            onOpenCommunity = { navController.navigate(Routes.COMMUNITY) }
                        )
                        MainTab.CREATE -> Unit
                        MainTab.ALERTS -> NotificationsScreen(state = appState)
                        MainTab.PROFILE -> ProfileScreen(
                            state = appState,
                            onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                            onOpenChat = { navController.navigate(Routes.chat("t1")) },
                            onOpenCommunity = { navController.navigate(Routes.COMMUNITY) }
                        )
                    }
                }
            }
        }

        composable(Routes.CREATE_POST) {
            CreatePostScreen(
                state = appState,
                onBack = { navController.popBackStack() },
                onPublished = {
                    currentTab = MainTab.HOME
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onLogOut = {
                    navController.navigate(Routes.WELCOME) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.COMMUNITY) {
            CommunityScreen(
                state = appState,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.MESSAGES) {
            MessagesScreen(
                state = appState,
                onBack = { navController.popBackStack() },
                onOpenChat = { threadId -> navController.navigate(Routes.chat(threadId)) }
            )
        }

        composable(
            route = Routes.CHAT,
            arguments = listOf(navArgument("threadId") { type = NavType.StringType })
        ) { backStackEntry ->
            val threadId = backStackEntry.arguments?.getString("threadId") ?: "t1"
            ChatScreen(
                state = appState,
                threadId = threadId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
