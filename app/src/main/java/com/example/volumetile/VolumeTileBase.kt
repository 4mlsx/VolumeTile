package com.example.volumetile

import android.graphics.drawable.Icon
import android.media.AudioManager
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.util.Log
import android.widget.Toast

/** Shared tile behaviour: show the media volume, and run [onTap] when tapped. */
abstract class VolumeTileBase(
    private val labelRes: Int,
    private val iconRes: Int,
    private val mutedIconRes: Int,
    private val showSubtitle: Boolean = true,
    private val alwaysGrey: Boolean = false,
) : TileService() {

    protected abstract fun onTap()

    // Keeps the tile current while Quick Settings stays open, e.g. under the system volume panel.
    private val watcher = VolumeWatcher(this) { refresh() }

    override fun onStartListening() {
        super.onStartListening()
        watcher.start()
        refresh()
    }

    override fun onStopListening() {
        watcher.stop()
        super.onStopListening()
    }

    override fun onDestroy() {
        watcher.stop()
        super.onDestroy()
    }

    override fun onClick() {
        super.onClick()
        try {
            onTap()
        } catch (e: Exception) {
            Log.e("VolumeTile", "Tile tap failed", e)
            Toast.makeText(this, R.string.tile_error, Toast.LENGTH_SHORT).show()
        }
    }

    private fun refresh() {
        try {
            val tile = qsTile ?: return
            val audio = getSystemService(AudioManager::class.java)
            val max = audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
            val current = audio.getStreamVolume(AudioManager.STREAM_MUSIC)
            val percent = if (max > 0) current * 100 / max else 0

            tile.label = getString(labelRes)
            tile.subtitle = if (showSubtitle) "$percent%" else null
            tile.state = if (!alwaysGrey && current > 0) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            tile.icon = Icon.createWithResource(this, if (current > 0) iconRes else mutedIconRes)
            tile.updateTile()
        } catch (e: Exception) {
            Log.e("VolumeTile", "Tile refresh failed", e)
        }
    }
}
