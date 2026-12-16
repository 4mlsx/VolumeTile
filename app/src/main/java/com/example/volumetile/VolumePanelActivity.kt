package com.example.volumetile

import android.app.Activity
import android.database.ContentObserver
import android.media.AudioManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.provider.Settings
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast

/**
 * Bottom panel with one slider per audio stream. Opened from the Quick Settings tile.
 * Tap outside the card (or press Back) to close it.
 */
class VolumePanelActivity : Activity() {

    private class Row(
        val stream: Int,
        val min: Int,
        val max: Int,
        val seek: SeekBar,
        val value: TextView,
    )

    private lateinit var audio: AudioManager
    private val rows = mutableListOf<Row>()
    private var lastWarning = 0L

    // Keeps the sliders in sync if the volume changes elsewhere (system panel, another app).
    private val observer = object : ContentObserver(Handler(Looper.getMainLooper())) {
        override fun onChange(selfChange: Boolean) {
            syncRows()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_volume_panel)
        audio = getSystemService(AudioManager::class.java)

        findViewById<View>(R.id.root).setOnClickListener { finish() }
        findViewById<View>(R.id.system_panel).setOnClickListener {
            audio.adjustStreamVolume(
                AudioManager.STREAM_MUSIC,
                AudioManager.ADJUST_SAME,
                AudioManager.FLAG_SHOW_UI,
            )
        }

        val container = findViewById<LinearLayout>(R.id.rows)
        val inflater = LayoutInflater.from(this)

        for ((stream, label) in STREAMS) {
            val view = inflater.inflate(R.layout.row_stream, container, false)
            view.findViewById<TextView>(R.id.label).text = getString(label)

            val row = Row(
                stream = stream,
                min = audio.getStreamMinVolume(stream),
                max = audio.getStreamMaxVolume(stream),
                seek = view.findViewById<SeekBar>(R.id.seek),
                value = view.findViewById<TextView>(R.id.value),
            )
            row.seek.max = row.max
            row.seek.min = row.min
            row.seek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                    showPercent(row, progress)
                    if (fromUser) setVolume(row, progress)
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {}

                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })

            rows.add(row)
            container.addView(view)
        }
        syncRows()
    }

    override fun onStart() {
        super.onStart()
        contentResolver.registerContentObserver(Settings.System.CONTENT_URI, true, observer)
        syncRows()
    }

    override fun onStop() {
        contentResolver.unregisterContentObserver(observer)
        super.onStop()
    }

    private fun setVolume(row: Row, index: Int) {
        try {
            audio.setStreamVolume(row.stream, index, 0)
        } catch (e: SecurityException) {
            // Android blocks leaving silent mode without Do Not Disturb access.
            row.seek.progress = audio.getStreamVolume(row.stream)
            val now = SystemClock.elapsedRealtime()
            if (now - lastWarning > 4000) {
                lastWarning = now
                Toast.makeText(this, R.string.dnd_needed, Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun syncRows() {
        for (row in rows) {
            val volume = audio.getStreamVolume(row.stream)
            // Do not fight the finger while a slider is being dragged.
            if (!row.seek.isPressed && row.seek.progress != volume) {
                row.seek.progress = volume
            }
            showPercent(row, row.seek.progress)
        }
    }

    private fun showPercent(row: Row, progress: Int) {
        val range = maxOf(row.max - row.min, 1)
        row.value.text = "${(progress - row.min) * 100 / range}%"
    }

    private companion object {
        val STREAMS = listOf(
            AudioManager.STREAM_MUSIC to R.string.stream_media,
            AudioManager.STREAM_RING to R.string.stream_ring,
            AudioManager.STREAM_NOTIFICATION to R.string.stream_notification,
            AudioManager.STREAM_ALARM to R.string.stream_alarm,
            AudioManager.STREAM_VOICE_CALL to R.string.stream_call,
        )
    }
}
