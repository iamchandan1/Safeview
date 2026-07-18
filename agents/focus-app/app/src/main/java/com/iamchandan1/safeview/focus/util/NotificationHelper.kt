package com.iamchandan1.safeview.focus.util

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.graphics.Color
import androidx.core.app.NotificationCompat

object NotificationHelper {
    private const val CHANNEL_ID = "safe_focus_channel"
    private const val CHANNEL_NAME = "SafeFocus"

    fun createNotification(context: Context, title: String, text: String): Notification {
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (nm.getNotificationChannel(CHANNEL_ID) == null) {
            val ch = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_LOW).apply {
                enableLights(false)
                lightColor = Color.BLUE
                enableVibration(false)
            }
            nm.createNotificationChannel(ch)
        }

        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(text)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setOnlyAlertOnce(true)
            .build()
    }
}
