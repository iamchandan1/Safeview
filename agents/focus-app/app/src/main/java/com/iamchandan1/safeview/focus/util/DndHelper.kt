package com.iamchandan1.safeview.focus.util

import android.content.Context
import android.content.Intent
import android.provider.Settings

object DndHelper {
    fun openDndSettings(context: Context) {
        val intent = Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}
