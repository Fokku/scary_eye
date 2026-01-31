package com.example.scary_eye.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.DetectedObject
import com.example.scary_eye.ui.components.*
import com.example.scary_eye.ui.theme.*
import kotlinx.coroutines.launch

/**
 * Main camera screen with AR overlays
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainCameraScreen(
    onNavigateToCharacter: (String) -> Unit = {},
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToGallery: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToStickers: () -> Unit = {},
    onNavigateToQuests: () -> Unit = {}
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    // Mock detected objects
    val detectedObjects = remember { MockDataProvider.sampleDetectedObjects }
    var selectedObject by remember { mutableStateOf<DetectedObject?>(null) }
    var isVoiceEnabled by remember { mutableStateOf(true) }
    
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Surface
            ) {
                NavigationDrawerContent(
                    currentRoute = "camera",
                    onItemClick = { route ->
                        scope.launch { drawerState.close() }
                        when (route) {
                            "favorites" -> onNavigateToFavorites()
                            "gallery" -> onNavigateToGallery()
                            "settings" -> onNavigateToSettings()
                            "stickers" -> onNavigateToStickers()
                            "quests" -> onNavigateToQuests()
                        }
                    }
                )
            }
        }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Camera placeholder (gradient background simulating camera view)
            CameraPlaceholder(modifier = Modifier.fillMaxSize())
            
            // AR Eye overlays on detected objects
            detectedObjects.forEach { obj ->
                DetectedObjectOverlay(
                    detectedObject = obj,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            start = (obj.boundingBox.left * 300).dp,
                            top = (obj.boundingBox.top * 500).dp
                        ),
                    onClick = {
                        selectedObject = obj
                        // Generate character ID from object
                        val characterId = "char_${obj.id}"
                        onNavigateToCharacter(characterId)
                    }
                )
            }
            
            // Top bar with menu and settings
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Menu button
                IconButton(
                    onClick = { scope.launch { drawerState.open() } },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Surface.copy(alpha = 0.7f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Menu",
                        tint = OnSurface
                    )
                }
                
                // Settings button
                IconButton(
                    onClick = onNavigateToSettings,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Surface.copy(alpha = 0.7f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = OnSurface
                    )
                }
            }
            
            // Detection info chip
            DetectionInfoChip(
                objectCount = detectedObjects.size,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .statusBarsPadding()
                    .padding(top = 72.dp)
            )
            
            // Bottom action bar
            CameraBottomActionBar(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding(),
                onVoiceClick = { isVoiceEnabled = !isVoiceEnabled },
                onCaptureClick = { /* Capture functionality */ },
                onFavoriteClick = onNavigateToFavorites,
                isVoiceEnabled = isVoiceEnabled
            )
        }
    }
}

/**
 * Camera placeholder with gradient (simulates camera view)
 */
@Composable
private fun CameraPlaceholder(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.background(
            Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF1a1a2e),
                    Color(0xFF16213e),
                    Color(0xFF0f3460)
                )
            )
        )
    ) {
        // Simulated camera frame elements
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Camera Preview",
                style = MaterialTheme.typography.titleMedium,
                color = OnSurfaceVariant.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "(AR Camera would be here)",
                style = MaterialTheme.typography.bodySmall,
                color = OnSurfaceVariant.copy(alpha = 0.3f)
            )
        }
        
        // Corner markers (camera frame effect)
        CameraFrameCorners()
    }
}

/**
 * Camera frame corner markers
 */
@Composable
private fun BoxScope.CameraFrameCorners() {
    val cornerSize = 32.dp
    val cornerThickness = 3.dp
    val cornerColor = Primary.copy(alpha = 0.5f)
    
    // Top-left corner
    Box(
        modifier = Modifier
            .align(Alignment.TopStart)
            .padding(24.dp)
    ) {
        Box(
            modifier = Modifier
                .width(cornerSize)
                .height(cornerThickness)
                .background(cornerColor)
        )
        Box(
            modifier = Modifier
                .width(cornerThickness)
                .height(cornerSize)
                .background(cornerColor)
        )
    }
    
    // Top-right corner
    Box(
        modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(24.dp)
    ) {
        Box(
            modifier = Modifier
                .width(cornerSize)
                .height(cornerThickness)
                .align(Alignment.TopEnd)
                .background(cornerColor)
        )
        Box(
            modifier = Modifier
                .width(cornerThickness)
                .height(cornerSize)
                .align(Alignment.TopEnd)
                .background(cornerColor)
        )
    }
    
    // Bottom-left corner
    Box(
        modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(24.dp)
            .padding(bottom = 100.dp)
    ) {
        Box(
            modifier = Modifier
                .width(cornerSize)
                .height(cornerThickness)
                .align(Alignment.BottomStart)
                .background(cornerColor)
        )
        Box(
            modifier = Modifier
                .width(cornerThickness)
                .height(cornerSize)
                .align(Alignment.BottomStart)
                .background(cornerColor)
        )
    }
    
    // Bottom-right corner
    Box(
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(24.dp)
            .padding(bottom = 100.dp)
    ) {
        Box(
            modifier = Modifier
                .width(cornerSize)
                .height(cornerThickness)
                .align(Alignment.BottomEnd)
                .background(cornerColor)
        )
        Box(
            modifier = Modifier
                .width(cornerThickness)
                .height(cornerSize)
                .align(Alignment.BottomEnd)
                .background(cornerColor)
        )
    }
}

/**
 * Detected object overlay with animated eyes
 */
@Composable
private fun DetectedObjectOverlay(
    detectedObject: DetectedObject,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(modifier = modifier) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Eye overlay
            EyeOverlay(
                eyeStyle = detectedObject.eyeStyle,
                showLabel = true,
                label = detectedObject.label.replaceFirstChar { it.uppercase() },
                onClick = onClick
            )
        }
    }
}

/**
 * Detection info chip showing object count
 */
@Composable
private fun DetectionInfoChip(
    objectCount: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = Surface.copy(alpha = 0.8f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Scanning indicator
            val infiniteTransition = rememberInfiniteTransition(label = "scanning")
            val alpha by infiniteTransition.animateFloat(
                initialValue = 0.5f,
                targetValue = 1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(800),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "scanningAlpha"
            )
            
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(Success.copy(alpha = alpha))
            )
            
            Spacer(modifier = Modifier.width(8.dp))
            
            Text(
                text = "$objectCount objects detected",
                style = MaterialTheme.typography.labelMedium,
                color = OnSurface
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainCameraScreenPreview() {
    ScaryEyeTheme {
        MainCameraScreen()
    }
}
