package com.iamchandan1.safeview.focus.blocker

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

object AccessibilityHelper {
    fun openAccessibilitySettings(context: android.content.Context) {
        val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }

    @Composable
    fun AccessibilityButtons(onAddSample: () -> Unit) {
        val ctx = LocalContext.current
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(onClick = { openAccessibilitySettings(ctx) }, modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                Text("Open Accessibility Settings")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onAddSample, modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                Text("Block sample app (com.android.chrome)")
            }
        }
    }
}
