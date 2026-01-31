package com.example.scary_eye.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.Sticker
import com.example.scary_eye.data.model.StickerCategory
import com.example.scary_eye.data.model.StickerRarity
import com.example.scary_eye.ui.theme.*

/**
 * Stickers collection screen
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StickersScreen(
    onNavigateBack: () -> Unit = {}
) {
    var selectedCategory by remember { mutableStateOf<StickerCategory?>(null) }
    
    // Get stickers from mock data
    val allStickers = remember { MockDataProvider.sampleStickers }
    val filteredStickers = remember(allStickers, selectedCategory) {
        selectedCategory?.let { category ->
            allStickers.filter { it.category == category }
        } ?: allStickers
    }
    
    val unlockedCount = allStickers.count { it.isUnlocked }
    val totalCount = allStickers.size
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Stickers") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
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
            // Progress header
            CollectionProgress(
                unlockedCount = unlockedCount,
                totalCount = totalCount,
                modifier = Modifier.padding(16.dp)
            )
            
            // Category filter chips
            CategoryFilterChips(
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Stickers grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredStickers) { sticker ->
                    StickerCard(sticker = sticker)
                }
            }
        }
    }
}

/**
 * Collection progress indicator
 */
@Composable
private fun CollectionProgress(
    unlockedCount: Int,
    totalCount: Int,
    modifier: Modifier = Modifier
) {
    val progress = unlockedCount.toFloat() / totalCount
    
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Surface
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Collection Progress",
                    style = MaterialTheme.typography.titleMedium,
                    color = OnSurface
                )
                Text(
                    text = "$unlockedCount / $totalCount",
                    style = MaterialTheme.typography.titleMedium,
                    color = Primary
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = Primary,
                trackColor = SurfaceVariant
            )
        }
    }
}

/**
 * Category filter chips
 */
@Composable
private fun CategoryFilterChips(
    selectedCategory: StickerCategory?,
    onCategorySelected: (StickerCategory?) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = selectedCategory == null,
            onClick = { onCategorySelected(null) },
            label = { Text("All") },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = Primary,
                selectedLabelColor = OnPrimary
            )
        )
        
        StickerCategory.entries.forEach { category ->
            FilterChip(
                selected = selectedCategory == category,
                onClick = { onCategorySelected(category) },
                label = { Text(category.name.lowercase().replaceFirstChar { it.uppercase() }) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Primary,
                    selectedLabelColor = OnPrimary
                )
            )
        }
    }
}

/**
 * Individual sticker card
 */
@Composable
private fun StickerCard(
    sticker: Sticker
) {
    val rarityColor = when (sticker.rarity) {
        StickerRarity.COMMON -> OnSurfaceVariant
        StickerRarity.UNCOMMON -> Success
        StickerRarity.RARE -> Primary
        StickerRarity.EPIC -> Secondary
        StickerRarity.LEGENDARY -> Warning
    }
    
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Surface,
        modifier = Modifier.alpha(if (sticker.isUnlocked) 1f else 0.5f)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Sticker emoji or lock
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(SurfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (sticker.isUnlocked) {
                    Text(
                        text = sticker.emoji,
                        fontSize = 32.sp
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Locked",
                        tint = OnSurfaceVariant,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Sticker name
            Text(
                text = sticker.name,
                style = MaterialTheme.typography.labelMedium,
                color = OnSurface,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            // Rarity indicator
            Text(
                text = sticker.rarity.name,
                style = MaterialTheme.typography.labelSmall,
                color = rarityColor
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StickersScreenPreview() {
    ScaryEyeTheme {
        StickersScreen()
    }
}
