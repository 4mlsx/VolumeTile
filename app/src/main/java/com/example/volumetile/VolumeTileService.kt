package com.example.volumetile

/** "Volume slider" tile: opens our own slider panel. */
class VolumeTileService : VolumeTileBase(
    labelRes = R.string.tile_label,
    iconRes = R.drawable.ic_tune,
    mutedIconRes = R.drawable.ic_tune,
    showSubtitle = false,
    alwaysGrey = true,
) {
    override fun onTap() = startActivityAndCollapseCompat(VolumePanelActivity::class.java)
}
