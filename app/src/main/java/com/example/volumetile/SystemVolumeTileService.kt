package com.example.volumetile

/** "System volume" tile: shows the built-in Android volume panel directly, opening no screen. */
class SystemVolumeTileService : VolumeTileBase(
    labelRes = R.string.tile_system_label,
    iconRes = R.drawable.ic_volume,
    mutedIconRes = R.drawable.ic_volume_off,
) {
    override fun onTap() = showSystemVolumePanel(this)
}
