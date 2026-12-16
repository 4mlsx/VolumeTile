package com.example.volumetile

import android.app.Activity
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.service.quicksettings.TileService

/** Starts [target] and closes the Quick Settings shade, using the right API for the Android version. */
@Suppress("DEPRECATION")
fun TileService.startActivityAndCollapseCompat(target: Class<out Activity>) {
    val intent = Intent(this, target).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_USER_ACTION)

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
        val pending = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        startActivityAndCollapse(pending)
    } else {
        startActivityAndCollapse(intent)
    }
}
