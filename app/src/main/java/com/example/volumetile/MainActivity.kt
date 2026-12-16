package com.example.volumetile

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.widget.Toast

/** Launcher screen: setup steps, two test buttons, and the optional Do Not Disturb access shortcut. */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<View>(R.id.open_panel).setOnClickListener {
            startActivity(Intent(this, VolumePanelActivity::class.java))
        }

        findViewById<View>(R.id.open_system_panel).setOnClickListener {
            showSystemVolumePanel(this)
        }

        findViewById<View>(R.id.dnd_access).setOnClickListener {
            try {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS))
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, R.string.dnd_unavailable, Toast.LENGTH_LONG).show()
            }
        }
    }
}
