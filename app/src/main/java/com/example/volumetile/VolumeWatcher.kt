package com.example.volumetile

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioDeviceCallback
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.os.Build

/**
 * Between [start] and [stop], calls [onChange] on the main thread when a volume, a mute state,
 * the ringer mode or the connected audio devices change.
 */
class VolumeWatcher(private val context: Context, private val onChange: () -> Unit) {

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) = onChange()
    }

    // Speaker, headphones and Bluetooth each keep their own volume levels.
    private val devices = object : AudioDeviceCallback() {
        override fun onAudioDevicesAdded(addedDevices: Array<out AudioDeviceInfo>) = onChange()
        override fun onAudioDevicesRemoved(removedDevices: Array<out AudioDeviceInfo>) = onChange()
    }

    private var watching = false

    fun start() {
        if (watching) return
        val filter = IntentFilter(AudioManager.RINGER_MODE_CHANGED_ACTION)
        // Hidden from the SDK, but sent by Android's AudioService.
        filter.addAction("android.media.VOLUME_CHANGED_ACTION")
        filter.addAction("android.media.STREAM_MUTE_CHANGED_ACTION")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED)
        } else {
            context.registerReceiver(receiver, filter)
        }
        context.getSystemService(AudioManager::class.java).registerAudioDeviceCallback(devices, null)
        watching = true
    }

    fun stop() {
        if (!watching) return
        watching = false
        context.unregisterReceiver(receiver)
        context.getSystemService(AudioManager::class.java).unregisterAudioDeviceCallback(devices)
    }
}
