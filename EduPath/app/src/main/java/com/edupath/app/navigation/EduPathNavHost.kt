package com.edupath.app.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun EduPathNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) { PlaceholderScreen("Home") }
        composable(Routes.COURSES) { PlaceholderScreen("Course Library") }
        composable(Routes.LESSONS) { PlaceholderScreen("Lesson Reader") }
        composable(Routes.QUIZ) { PlaceholderScreen("Quiz Center") }
        composable(Routes.PROGRESS) { PlaceholderScreen("Progress") }
        composable(Routes.AI) { PlaceholderScreen("AI Tutor") }
        composable(Routes.AUTH) { PlaceholderScreen("Account") }
        composable(Routes.DOWNLOADS) { PlaceholderScreen("Downloads") }
        composable(Routes.SETTINGS) { PlaceholderScreen("Settings") }
    }
}

@Composable
private fun PlaceholderScreen(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = title)
    }
}
