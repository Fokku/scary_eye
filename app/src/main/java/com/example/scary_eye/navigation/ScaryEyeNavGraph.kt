package com.example.scary_eye.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.scary_eye.ui.screens.*

/**
 * Navigation routes for the app
 */
object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val CAMERA = "camera"
    const val CHARACTER_DIALOG = "character/{characterId}"
    const val FAVORITES = "favorites"
    const val GALLERY = "gallery"
    const val SETTINGS = "settings"
    const val STICKERS = "stickers"
    const val QUESTS = "quests"
    
    fun characterDialog(characterId: String) = "character/$characterId"
}

/**
 * Main navigation graph for Scary Eye app
 */
@Composable
fun ScaryEyeNavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigateToOnboarding = {
                    navController.navigate(Routes.ONBOARDING) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToCamera = {
                    navController.navigate(Routes.CAMERA) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onComplete = {
                    navController.navigate(Routes.CAMERA) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Routes.CAMERA) {
            MainCameraScreen(
                onNavigateToCharacter = { characterId ->
                    navController.navigate(Routes.characterDialog(characterId))
                },
                onNavigateToFavorites = {
                    navController.navigate(Routes.FAVORITES)
                },
                onNavigateToGallery = {
                    navController.navigate(Routes.GALLERY)
                },
                onNavigateToSettings = {
                    navController.navigate(Routes.SETTINGS)
                },
                onNavigateToStickers = {
                    navController.navigate(Routes.STICKERS)
                },
                onNavigateToQuests = {
                    navController.navigate(Routes.QUESTS)
                }
            )
        }
        
        composable(
            route = Routes.CHARACTER_DIALOG,
            arguments = listOf(
                navArgument("characterId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val characterId = backStackEntry.arguments?.getString("characterId") ?: ""
            CharacterDialogScreen(
                characterId = characterId,
                onDismiss = { navController.popBackStack() },
                onSaveToFavorites = { /* Will be implemented with backend */ }
            )
        }
        
        composable(Routes.FAVORITES) {
            FavoritesScreen(
                onNavigateBack = { navController.popBackStack() },
                onCharacterClick = { characterId ->
                    navController.navigate(Routes.characterDialog(characterId))
                }
            )
        }
        
        composable(Routes.GALLERY) {
            GalleryScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Routes.SETTINGS) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Routes.STICKERS) {
            StickersScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Routes.QUESTS) {
            QuestsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
