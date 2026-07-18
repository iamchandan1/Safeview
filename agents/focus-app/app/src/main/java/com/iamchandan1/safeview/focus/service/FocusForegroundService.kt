package com.iamchandan1.safeview.focus.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.iamchandan1.safeview.focus.util.NotificationHelper

class FocusForegroundService : Service() {
    companion object {
        const val ACTION_START = "com.iamchandan1.safeview.focus.action.START"
        const val ACTION_STOP = "com.iamchandan1.safeview.focus.action.STOP"
        const val NOTIFICATION_ID = 1001
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                val notification = NotificationHelper.createNotification(this, "Focus session running", "Tap to return")
                startForeground(NOTIFICATION_ID, notification)
            }
            ACTION_STOP -> {
                stopForeground(true)
                stopSelf()
            }
        }
        return START_STICKY
    }
}
