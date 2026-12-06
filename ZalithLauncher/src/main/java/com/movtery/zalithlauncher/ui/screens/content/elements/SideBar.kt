/*
 * Star Client bottom navigation
 * Based on Zalith Launcher 2; licensed under GPL-3.0-or-later.
 */
package com.movtery.zalithlauncher.ui.screens.content.elements

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.movtery.zalithlauncher.R

@Composable
fun SideBar(
    modifier: Modifier = Modifier,
    selectedItem: String,
    onPlayClick: () -> Unit,
    onVersionsClick: () -> Unit,
    onModsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onAccountClick: () -> Unit
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
        tonalElevation = 3.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem("Play", R.drawable.ic_play_arrow_filled, selectedItem == "play", Modifier.weight(1f), onPlayClick)
            BottomNavItem("Versions", R.drawable.ic_download, selectedItem == "versions", Modifier.weight(1f), onVersionsClick)
            BottomNavItem("Mods", R.drawable.ic_extension_outlined, selectedItem == "mods", Modifier.weight(1f), onModsClick)
            BottomNavItem("Settings", R.drawable.ic_settings_filled, selectedItem == "settings", Modifier.weight(1f), onSettingsClick)
            BottomNavItem("Account", R.drawable.ic_person_outlined, selectedItem == "account", Modifier.weight(1f), onAccountClick)
        }
    }
}

@Composable
private fun BottomNavItem(
    label: String,
    icon: Int,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(15.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(15.dp),
        color = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
            else MaterialTheme.colorScheme.surface.copy(alpha = 0f)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 2.dp, vertical = 7.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = label,
                modifier = Modifier.size(21.dp),
                tint = if (selected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontSize = 10.sp,
                color = if (selected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.82f),
                maxLines = 1
            )
        }
    }
}
