package com.example.scary_eye.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.ui.theme.*

/**
 * Navigation drawer item
 */
data class DrawerItem(
    val icon: ImageVector,
    val label: String,
    val route: String,
    val badge: Int? = null
)

/**
 * Main navigation drawer content
 */
@Composable
fun NavigationDrawerContent(
    currentRoute: String,
    modifier: Modifier = Modifier,
    onItemClick: (String) -> Unit = {},
    onShareClick: () -> Unit = {},
    onRateClick: () -> Unit = {}
) {
    val mainItems = listOf(
        DrawerItem(Icons.Filled.CameraAlt, "Camera", "camera"),
        DrawerItem(Icons.Filled.Favorite, "Favorites", "favorites"),
        DrawerItem(Icons.Filled.PhotoLibrary, "Gallery", "gallery"),
        DrawerItem(Icons.Filled.EmojiEvents, "Quests", "quests", badge = 2),
        DrawerItem(Icons.Filled.Collections, "Stickers", "stickers"),
        DrawerItem(Icons.Filled.Settings, "Settings", "settings")
    )
    
    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(280.dp)
            .background(Surface)
            .padding(16.dp)
    ) {
        // App Header
        DrawerHeader()
        
        Spacer(modifier = Modifier.height(24.dp))
        
        HorizontalDivider(color = SurfaceVariant)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Main navigation items
        mainItems.forEach { item ->
            DrawerNavigationItem(
                item = item,
                isSelected = currentRoute == item.route,
                onClick = { onItemClick(item.route) }
            )
            Spacer(modifier = Modifier.height(4.dp))
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        HorizontalDivider(color = SurfaceVariant)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Share and Rate buttons
        DrawerActionItem(
            icon = Icons.Outlined.Share,
            label = "Share App",
            onClick = onShareClick
        )
        
        Spacer(modifier = Modifier.height(4.dp))
        
        DrawerActionItem(
            icon = Icons.Outlined.Star,
            label = "Rate Us",
            onClick = onRateClick
        )
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

/**
 * Drawer header with app logo and version
 */
@Composable
private fun DrawerHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        // App logo
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Primary.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "👁️ 👁️",
                style = MaterialTheme.typography.titleLarge
            )
        }
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column {
            Text(
                text = "Scary Eye",
                style = MaterialTheme.typography.titleLarge,
                color = OnSurface
            )
            Text(
                text = "v1.0.0",
                style = MaterialTheme.typography.bodySmall,
                color = OnSurfaceVariant
            )
        }
    }
}

/**
 * Individual navigation item in drawer
 */
@Composable
private fun DrawerNavigationItem(
    item: DrawerItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) Primary.copy(alpha = 0.15f) else androidx.compose.ui.graphics.Color.Transparent)
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.label,
            tint = if (isSelected) Primary else OnSurfaceVariant,
            modifier = Modifier.size(24.dp)
        )
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Text(
            text = item.label,
            style = MaterialTheme.typography.bodyLarge,
            color = if (isSelected) Primary else OnSurface,
            modifier = Modifier.weight(1f)
        )
        
        // Badge for notifications
        item.badge?.let { count ->
            Badge(
                containerColor = Secondary
            ) {
                Text(
                    text = count.toString(),
                    color = OnSecondary
                )
            }
        }
    }
}

/**
 * Action item (share, rate) in drawer
 */
@Composable
private fun DrawerActionItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = OnSurfaceVariant,
            modifier = Modifier.size(24.dp)
        )
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = OnSurface
        )
    }
}

@Preview
@Composable
private fun NavigationDrawerPreview() {
    ScaryEyeTheme {
        NavigationDrawerContent(currentRoute = "camera")
    }
}
