package com.example.scary_eye.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.GalleryItem
import com.example.scary_eye.data.model.MediaType
import com.example.scary_eye.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

/**
 * Gallery screen showing captured photos and videos
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(
    onNavigateBack: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Photos", "Videos")
    
    // Get gallery items from mock data
    val allItems = remember { MockDataProvider.sampleGalleryItems }
    val filteredItems = remember(allItems, selectedTab) {
        when (selectedTab) {
            0 -> allItems.filter { it.type == MediaType.PHOTO }
            1 -> allItems.filter { it.type == MediaType.VIDEO }
            else -> allItems
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gallery") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* Search */ }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Background,
                    titleContentColor = OnSurface
                )
            )
        },
        containerColor = Background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Tab row
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Background,
                contentColor = Primary
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                color = if (selectedTab == index) Primary else OnSurfaceVariant
                            )
                        }
                    )
                }
            }
            
            if (filteredItems.isEmpty()) {
                // Empty state
                EmptyGalleryState(
                    mediaType = if (selectedTab == 0) "photos" else "videos",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp)
                )
            } else {
                // Gallery grid
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    contentPadding = PaddingValues(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredItems) { item ->
                        GalleryThumbnail(
                            item = item,
                            onClick = { /* Open full preview */ }
                        )
                    }
                }
            }
        }
    }
}

/**
 * Gallery thumbnail item
 */
@Composable
private fun GalleryThumbnail(
    item: GalleryItem,
    onClick: () -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("MM/dd", Locale.getDefault()) }
    
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(8.dp))
            .background(SurfaceVariant)
            .clickable(onClick = onClick)
    ) {
        // Placeholder for actual image
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (item.type == MediaType.VIDEO) Icons.Default.Videocam else Icons.Default.Photo,
                contentDescription = null,
                tint = OnSurfaceVariant,
                modifier = Modifier.size(32.dp)
            )
        }
        
        // Video indicator
        if (item.type == MediaType.VIDEO) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Background.copy(alpha = 0.7f))
                    .padding(horizontal = 4.dp, vertical = 2.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = OnSurface,
                        modifier = Modifier.size(12.dp)
                    )
                    item.duration?.let { duration ->
                        Text(
                            text = formatDuration(duration),
                            style = MaterialTheme.typography.labelSmall,
                            color = OnSurface
                        )
                    }
                }
            }
        }
        
        // Date label
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .background(Background.copy(alpha = 0.5f))
                .padding(4.dp)
        ) {
            Text(
                text = dateFormat.format(Date(item.capturedAt)),
                style = MaterialTheme.typography.labelSmall,
                color = OnSurface
            )
        }
    }
}

/**
 * Format duration in milliseconds to MM:SS format
 */
private fun formatDuration(millis: Long): String {
    val seconds = millis / 1000
    val minutes = seconds / 60
    val remainingSeconds = seconds % 60
    return "%d:%02d".format(minutes, remainingSeconds)
}

/**
 * Empty state for gallery
 */
@Composable
private fun EmptyGalleryState(
    mediaType: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = if (mediaType == "photos") Icons.Default.PhotoLibrary else Icons.Default.VideoLibrary,
            contentDescription = null,
            tint = OnSurfaceVariant,
            modifier = Modifier.size(64.dp)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "No $mediaType yet",
            style = MaterialTheme.typography.titleMedium,
            color = OnSurface
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "Captured $mediaType will appear here",
            style = MaterialTheme.typography.bodyMedium,
            color = OnSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun GalleryScreenPreview() {
    ScaryEyeTheme {
        GalleryScreen()
    }
}
