package com.example.volumetile

/** "System volume" tile: opens the built-in Android volume panel. */
class SystemVolumeTileService : VolumeTileBase(
    labelRes = R.string.tile_system_label,
    target = SystemVolumePanelActivity::class.java,
    iconRes = R.drawable.ic_volume,
    mutedIconRes = R.drawable.ic_volume_off,
)
