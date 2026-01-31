package com.example.scary_eye.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scary_eye.ui.theme.*

/**
 * Bottom action bar for the camera screen
 */
@Composable
fun CameraBottomActionBar(
    modifier: Modifier = Modifier,
    onVoiceClick: () -> Unit = {},
    onCaptureClick: () -> Unit = {},
    onFavoriteClick: () -> Unit = {},
    isVoiceEnabled: Boolean = true,
    isFavorite: Boolean = false
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .background(Surface.copy(alpha = 0.9f))
            .padding(horizontal = 32.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Voice button
        ActionButton(
            icon = if (isVoiceEnabled) Icons.Default.Mic else Icons.Default.MicOff,
            label = "Voice",
            onClick = onVoiceClick,
            isActive = isVoiceEnabled
        )
        
        // Capture button (larger, centered)
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(Primary),
            contentAlignment = Alignment.Center
        ) {
            IconButton(
                onClick = onCaptureClick,
                modifier = Modifier.size(72.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Capture",
                    tint = OnPrimary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        
        // Favorite button
        ActionButton(
            icon = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
            label = "Save",
            onClick = onFavoriteClick,
            isActive = isFavorite,
            activeColor = Secondary
        )
    }
}

/**
 * Bottom action bar for character dialog screen
 */
@Composable
fun DialogBottomActionBar(
    modifier: Modifier = Modifier,
    onSaveClick: () -> Unit = {},
    onVoiceToggle: () -> Unit = {},
    isSaved: Boolean = false,
    isVoiceEnabled: Boolean = true
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Surface)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Save to favorites
        TextButton(
            onClick = onSaveClick,
            colors = ButtonDefaults.textButtonColors(
                contentColor = if (isSaved) Secondary else OnSurface
            )
        ) {
            Icon(
                imageVector = if (isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = if (isSaved) "Saved" else "Save")
        }
        
        // Voice toggle
        TextButton(
            onClick = onVoiceToggle,
            colors = ButtonDefaults.textButtonColors(
                contentColor = if (isVoiceEnabled) Primary else OnSurfaceVariant
            )
        ) {
            Icon(
                imageVector = if (isVoiceEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = if (isVoiceEnabled) "Voice On" else "Voice Off")
        }
    }
}

/**
 * Individual action button component
 */
@Composable
private fun ActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    isActive: Boolean = false,
    activeColor: androidx.compose.ui.graphics.Color = Primary
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(if (isActive) activeColor.copy(alpha = 0.2f) else SurfaceVariant)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (isActive) activeColor else OnSurfaceVariant,
                modifier = Modifier.size(24.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (isActive) activeColor else OnSurfaceVariant
        )
    }
}

@Preview
@Composable
private fun CameraBottomActionBarPreview() {
    ScaryEyeTheme {
        CameraBottomActionBar()
    }
}
