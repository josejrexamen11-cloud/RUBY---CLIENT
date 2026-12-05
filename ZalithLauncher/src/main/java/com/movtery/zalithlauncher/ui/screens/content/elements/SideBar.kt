/*
 * Star Client sidebar
 * Based on Zalith Launcher 2; licensed under GPL-3.0-or-later.
 */
package com.movtery.zalithlauncher.ui.screens.content.elements

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
    onModsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onSkinsClick: () -> Unit,
    onAccountClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .width(154.dp)
            .fillMaxHeight()
            .padding(start = 8.dp, top = 8.dp, bottom = 8.dp),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 9.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Text(
                text = "STAR CLIENT",
                modifier = Modifier.padding(start = 10.dp, bottom = 10.dp),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                letterSpacing = 1.4.sp
            )
            SideBarItem("Play", R.drawable.ic_play_arrow_filled, selectedItem == "play", onPlayClick)
            SideBarItem("Mods", R.drawable.ic_extension_outlined, selectedItem == "mods", onModsClick)
            SideBarItem("Settings", R.drawable.ic_settings_filled, selectedItem == "settings", onSettingsClick)
            SideBarItem("Skins", R.drawable.ic_person_outlined, selectedItem == "skins", onSkinsClick)
            SideBarItem("Account", R.drawable.ic_person_outlined, selectedItem == "account", onAccountClick)
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun SideBarItem(
    label: String,
    icon: Int,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(13.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(13.dp),
        color = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.22f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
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
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.82f)
            )
        }
    }
}
