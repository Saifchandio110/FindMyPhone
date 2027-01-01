package com.saifchandio.findmyphone

import android.content.Context
import android.media.AudioAttributes
import android.media.Ringtone
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build

/**
 * Plays the device's configured default alarm ringtone.
 *
 * This deliberately uses the alarm audio usage so the phone's ringer/silent
 * switch does not normally silence it. The user's alarm-volume setting and
 * Do Not Disturb policy can still affect audibility.
 */
class AlarmController(context: Context) {
    private val appContext = context.applicationContext
    private var ringtone: Ringtone? = null

    @Synchronized
    fun start(): Boolean {
        if (ringtone?.isPlaying == true) return true

        return try {
            val alarmUri: Uri? = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            if (alarmUri == null) return false

            val player = RingtoneManager.getRingtone(appContext, alarmUri) ?: return false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                player.audioAttributes = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
                player.isLooping = true
            } else {
                @Suppress("DEPRECATION")
                player.streamType = android.media.AudioManager.STREAM_ALARM
            }
            ringtone = player
            player.play()
            true
        } catch (_: RuntimeException) {
            ringtone = null
            false
        }
    }

    @Synchronized
    fun stop() {
        ringtone?.stop()
        ringtone = null
    }
}
