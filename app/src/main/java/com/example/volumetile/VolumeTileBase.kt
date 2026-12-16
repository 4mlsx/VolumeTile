package com.example.volumetile

import android.app.Activity
import android.graphics.drawable.Icon
import android.media.AudioManager
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

/** Shared tile behaviour: show the media volume, and open [target] when tapped. */
abstract class VolumeTileBase(
    private val labelRes: Int,
    private val target: Class<out Activity>,
    private val iconRes: Int,
    private val mutedIconRes: Int,
    private val showSubtitle: Boolean = true,
) : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        refresh()
    }

    override fun onClick() {
        super.onClick()
        startActivityAndCollapseCompat(target)
    }

    private fun refresh() {
        val tile = qsTile ?: return
        val audio = getSystemService(AudioManager::class.java)
        val max = audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
        val current = audio.getStreamVolume(AudioManager.STREAM_MUSIC)
        val percent = if (max > 0) current * 100 / max else 0

        tile.label = getString(labelRes)
        tile.subtitle = if (showSubtitle) "$percent%" else null
        tile.state = if (current > 0) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.icon = Icon.createWithResource(this, if (current > 0) iconRes else mutedIconRes)
        tile.updateTile()
    }
}
