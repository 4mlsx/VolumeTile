package com.example.volumetile

/** "Volume slider" tile: opens our own slider panel. */
class VolumeTileService : VolumeTileBase(
    labelRes = R.string.tile_label,
    target = VolumePanelActivity::class.java,
    iconRes = R.drawable.ic_tune,
    mutedIconRes = R.drawable.ic_tune,
    showSubtitle = false,
)
