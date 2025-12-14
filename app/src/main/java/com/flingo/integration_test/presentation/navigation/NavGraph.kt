package com.flingo.integration_test.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.flingo.integration_test.data.repository.VideoRepository
import com.flingo.integration_test.presentation.screen.HomeScreen
import com.flingo.integration_test.presentation.screen.LoginScreen
import com.flingo.integration_test.presentation.screen.VideoPlayerScreen
import org.koin.compose.koinInject
import kotlinx.coroutines.runBlocking

@Composable
fun NavGraph(navController: NavHostController) {
    val videoRepository: VideoRepository = koinInject()
    val videos = remember {
        runBlocking { videoRepository.getVideos() }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onVideoClick = { videoId ->
                    navController.navigate(Screen.VideoPlayer.createRoute(videoId))
                }
            )
        }

        composable(
            route = Screen.VideoPlayer.route,
            arguments = listOf(navArgument("videoId") { type = NavType.StringType })
        ) { backStackEntry ->
            val videoId = backStackEntry.arguments?.getString("videoId") ?: ""
            val videoUrl = videos.firstOrNull { it.id == videoId }?.videoUrl ?: ""

            VideoPlayerScreen(
                videoId = videoId,
                videoUrl = videoUrl,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

