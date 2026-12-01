package com.example.gamechaos.componentes

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessibilityNew
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.FlashOn
import androidx.compose.material.icons.rounded.Fort
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.Grass
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.Hardware
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Terrain
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.VideogameAsset
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.Whatshot
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.ui.graphics.vector.ImageVector

object IconesUtils {

    fun obterIconeAvatar(id: String?): ImageVector {
        val key = id?.lowercase() ?: "gamepad"
        return when (key) {
            "gamepad" -> Icons.Rounded.SportsEsports
            "flash" -> Icons.Rounded.FlashOn
            "fire" -> Icons.Rounded.Whatshot
            "trophy" -> Icons.Rounded.EmojiEvents
            "crown" -> Icons.Rounded.MilitaryTech
            "rocket" -> Icons.Rounded.RocketLaunch
            "target" -> Icons.Rounded.TrackChanges
            "star" -> Icons.Rounded.Star
            "shield" -> Icons.Rounded.Shield
            "diamond" -> Icons.Rounded.Diamond
            else -> Icons.Rounded.SportsEsports
        }
    }

    fun obterIconeJogo(key: String?): ImageVector {
        val id = key?.lowercase() ?: "gamepad"
        return when (id) {
            "minecraft" -> Icons.Rounded.Terrain
            "easportsfc" -> Icons.Rounded.SportsSoccer
            "amongus" -> Icons.Rounded.Group
            "thesims4" -> Icons.Rounded.Home
            "roblox" -> Icons.Rounded.Extension
            "fortnite" -> Icons.Rounded.Fort
            "valorant" -> Icons.Rounded.GpsFixed
            "freefire" -> Icons.Rounded.Whatshot
            "gtav" -> Icons.Rounded.DirectionsCar
            "stardewvalley" -> Icons.Rounded.Grass
            "terraria" -> Icons.Rounded.Hardware
            "brawlstars" -> Icons.Rounded.AutoAwesome
            "rocketleague" -> Icons.Rounded.Speed
            "fallguys" -> Icons.Rounded.Psychology
            "overcooked" -> Icons.Rounded.Restaurant
            "mariokart" -> Icons.Rounded.Flag
            "cs2" -> Icons.Rounded.TrackChanges
            "lol" -> Icons.Rounded.Shield
            "pummelparty" -> Icons.Rounded.VideogameAsset
            "humanfallflat" -> Icons.Rounded.AccessibilityNew
            else -> Icons.Rounded.SportsEsports
        }
    }

    fun obterIconeConquista(key: String?): ImageVector {
        val id = key?.lowercase() ?: "trophy"
        return when (id) {
            "c_1", "first_win" -> Icons.Rounded.WorkspacePremium
            "c_2", "veteran" -> Icons.Rounded.MilitaryTech
            "c_3", "legend" -> Icons.Rounded.EmojiEvents
            "c_4", "unstoppable" -> Icons.Rounded.Whatshot
            "c_5", "chaos_master" -> Icons.Rounded.AutoAwesome
            "c_6", "competitor" -> Icons.Rounded.Flag
            "c_7", "king" -> Icons.Rounded.MilitaryTech
            "c_8", "explorer" -> Icons.Rounded.SportsEsports
            else -> Icons.Rounded.EmojiEvents
        }
    }
}
