package com.example.scary_eye.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.data.MockDataProvider
import com.example.scary_eye.data.model.Quest
import com.example.scary_eye.data.model.QuestType
import com.example.scary_eye.data.model.Streak
import com.example.scary_eye.ui.theme.*

/**
 * Quests screen showing daily/weekly quests and streaks
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestsScreen(
    onNavigateBack: () -> Unit = {}
) {
    // Get quests from mock data
    val allQuests = remember { MockDataProvider.sampleQuests }
    val streak = remember { MockDataProvider.sampleStreak }
    
    val dailyQuests = allQuests.filter { it.type == QuestType.DAILY }
    val weeklyQuests = allQuests.filter { it.type == QuestType.WEEKLY }
    val achievements = allQuests.filter { it.type == QuestType.ONE_TIME }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quests") },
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Streak card
            item {
                StreakCard(streak = streak)
            }
            
            // Daily quests section
            item {
                QuestSectionHeader(
                    title = "Daily Quests",
                    icon = Icons.Default.Today,
                    questCount = dailyQuests.size
                )
            }
            
            items(dailyQuests) { quest ->
                QuestCard(quest = quest)
            }
            
            // Weekly quests section
            item {
                Spacer(modifier = Modifier.height(8.dp))
                QuestSectionHeader(
                    title = "Weekly Quests",
                    icon = Icons.Default.CalendarMonth,
                    questCount = weeklyQuests.size
                )
            }
            
            items(weeklyQuests) { quest ->
                QuestCard(quest = quest)
            }
            
            // Achievements section
            item {
                Spacer(modifier = Modifier.height(8.dp))
                QuestSectionHeader(
                    title = "Achievements",
                    icon = Icons.Default.EmojiEvents,
                    questCount = achievements.size
                )
            }
            
            items(achievements) { quest ->
                QuestCard(quest = quest)
            }
        }
    }
}

/**
 * Streak display card
 */
@Composable
private fun StreakCard(
    streak: Streak
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Fire icon with streak count
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Secondary.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.LocalFireDepartment,
                        contentDescription = null,
                        tint = Secondary,
                        modifier = Modifier.size(28.dp)
                    )
                    Text(
                        text = "${streak.currentStreak}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Secondary
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Current Streak",
                    style = MaterialTheme.typography.titleMedium,
                    color = OnSurface
                )
                Text(
                    text = "${streak.currentStreak} day${if (streak.currentStreak != 1) "s" else ""} in a row!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceVariant
                )
            }
            
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "Best",
                    style = MaterialTheme.typography.labelSmall,
                    color = OnSurfaceVariant
                )
                Text(
                    text = "${streak.longestStreak} days",
                    style = MaterialTheme.typography.titleSmall,
                    color = Primary
                )
            }
        }
    }
}

/**
 * Quest section header
 */
@Composable
private fun QuestSectionHeader(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    questCount: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier.size(20.dp)
        )
        
        Spacer(modifier = Modifier.width(8.dp))
        
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = OnSurface
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        Text(
            text = "$questCount quests",
            style = MaterialTheme.typography.bodySmall,
            color = OnSurfaceVariant
        )
    }
}

/**
 * Individual quest card
 */
@Composable
private fun QuestCard(
    quest: Quest
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Surface
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Quest icon based on completion
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (quest.isCompleted) Success.copy(alpha = 0.2f)
                            else SurfaceVariant
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (quest.isCompleted) Icons.Default.Check else Icons.Default.Flag,
                        contentDescription = null,
                        tint = if (quest.isCompleted) Success else OnSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = quest.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = OnSurface
                    )
                    Text(
                        text = quest.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = OnSurfaceVariant
                    )
                }
                
                // Reward indicator
                quest.rewardStickerId?.let {
                    Icon(
                        imageVector = Icons.Default.CardGiftcard,
                        contentDescription = "Reward available",
                        tint = Secondary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            
            // Progress bar
            if (!quest.isCompleted) {
                Spacer(modifier = Modifier.height(12.dp))
                
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LinearProgressIndicator(
                        progress = { quest.progressPercentage },
                        modifier = Modifier
                            .weight(1f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = Primary,
                        trackColor = SurfaceVariant
                    )
                    
                    Spacer(modifier = Modifier.width(12.dp))
                    
                    Text(
                        text = "${quest.currentProgress}/${quest.targetCount}",
                        style = MaterialTheme.typography.labelMedium,
                        color = OnSurfaceVariant
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun QuestsScreenPreview() {
    ScaryEyeTheme {
        QuestsScreen()
    }
}
