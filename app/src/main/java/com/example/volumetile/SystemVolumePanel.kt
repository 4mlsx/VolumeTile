package com.example.volumetile

import android.content.Context
import android.media.AudioManager

/**
 * Pops up the built-in Android volume panel, like pressing a volume key would:
 * the call volume during a call, otherwise the media volume.
 * Android hides the panel again after a few seconds.
 */
fun showSystemVolumePanel(context: Context) {
    val audio = context.getSystemService(AudioManager::class.java)
    val stream = when (audio.mode) {
        AudioManager.MODE_IN_CALL, AudioManager.MODE_IN_COMMUNICATION -> AudioManager.STREAM_VOICE_CALL
        else -> AudioManager.STREAM_MUSIC
    }
    audio.adjustStreamVolume(stream, AudioManager.ADJUST_SAME, AudioManager.FLAG_SHOW_UI)
}
