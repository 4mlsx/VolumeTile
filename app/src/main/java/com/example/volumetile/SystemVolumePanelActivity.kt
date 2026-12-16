package com.example.volumetile

import android.app.Activity
import android.os.Bundle

/**
 * Invisible activity. The "System volume" tile starts it so the Quick Settings shade closes,
 * then it shows the built-in volume panel and disappears.
 */
class SystemVolumePanelActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showSystemVolumePanel(this)
        finish()
    }
}
