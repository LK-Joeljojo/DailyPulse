package com.lbb.dailypulse.android

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lbb.dailypulse.android.screens.AboutScreen
import com.lbb.dailypulse.android.screens.ArticleScreen
import com.lbb.dailypulse.android.screens.Screens
import com.lbb.dailypulse.android.screens.SourceScreen

@Composable
fun AppScaffold (){
    val navController = rememberNavController()

    Scaffold {
        AppNavHost(
            navController = navController,
            modifier = Modifier.fillMaxSize().padding(it),
        )
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
){
    NavHost(
        navController = navController,
        startDestination = Screens.ARTICLES.route,
        modifier = modifier,
    ) {
        composable(Screens.ARTICLES.route) {
            ArticleScreen(
                onSourceButtonCLick = {
                    navController.navigate(Screens.SOURCES.route)
                },
                onAboutButtonClick = {
                    navController.navigate(Screens.ABOUT_DEVICE.route)
                }
            )
        }

        composable(Screens.ABOUT_DEVICE.route) {
            AboutScreen(
                onUpButtonClick = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screens.SOURCES.route){
            SourceScreen (
                returnButtonClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}