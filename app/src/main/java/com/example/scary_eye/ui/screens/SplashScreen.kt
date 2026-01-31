package com.example.scary_eye.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scary_eye.ui.components.SplashLoadingIndicator
import com.example.scary_eye.ui.theme.*
import kotlinx.coroutines.delay

/**
 * Splash screen shown at app launch
 */
@Composable
fun SplashScreen(
    onNavigateToOnboarding: () -> Unit = {},
    onNavigateToCamera: () -> Unit = {}
) {
    // Simulate checking if onboarding is completed
    // In production, this would check SharedPreferences or DataStore
    var hasCompletedOnboarding by remember { mutableStateOf(false) }
    
    // Animation states
    val logoAlpha = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.8f) }
    var showLoadingIndicator by remember { mutableStateOf(false) }
    
    // Eye blink animation
    var isBlinking by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        // Fade in and scale up logo
        logoAlpha.animateTo(1f, animationSpec = tween(500))
        logoScale.animateTo(1f, animationSpec = spring(dampingRatio = 0.6f))
        
        // Show loading indicator
        delay(300)
        showLoadingIndicator = true
        
        // Blink animation
        delay(500)
        repeat(2) {
            isBlinking = true
            delay(150)
            isBlinking = false
            delay(800)
        }
        
        // Wait for splash duration
        delay(500)
        
        // Navigate based on onboarding status
        if (hasCompletedOnboarding) {
            onNavigateToCamera()
        } else {
            onNavigateToOnboarding()
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(GradientStart, GradientEnd)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .alpha(logoAlpha.value)
                .scale(logoScale.value)
        ) {
            // Animated eyes logo
            Text(
                text = if (isBlinking) "➖ ➖" else "👁️ 👁️",
                fontSize = 64.sp
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // App name
            Text(
                text = "SCARY",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                color = OnSurface,
                letterSpacing = 8.sp
            )
            
            Text(
                text = "EYE",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                color = Primary,
                letterSpacing = 8.sp
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Loading indicator
            if (showLoadingIndicator) {
                SplashLoadingIndicator()
            }
        }
        
        // Version text at bottom
        Text(
            text = "v1.0.0",
            style = MaterialTheme.typography.bodySmall,
            color = OnSurfaceVariant,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    ScaryEyeTheme {
        SplashScreen()
    }
}
