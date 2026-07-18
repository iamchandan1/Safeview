package com.iamchandan1.safeview.focus.ui

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iamchandan1.safeview.focus.TimerViewModel
import com.iamchandan1.safeview.focus.blocker.AccessibilityHelper
import com.iamchandan1.safeview.focus.blocker.BlockerManager
import com.iamchandan1.safeview.focus.blocker.BlockerManager as BM
import com.iamchandan1.safeview.focus.blocker.BlockerManager.setSessionActive
import com.iamchandan1.safeview.focus.blocker.BlockerManager.isBlockingActive
import com.iamchandan1.safeview.focus.service.FocusForegroundService

@Composable
fun TimerScreen(viewModel: TimerViewModel) {
    val remaining by viewModel.remainingMillis.collectAsState()
    val isRunning by viewModel.isRunning.collectAsState()
    val cycles by viewModel.cyclesCompleted.collectAsState()
    val context = LocalContext.current

    val minutes = (remaining / 1000) / 60
    val seconds = (remaining / 1000) % 60

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "SafeFocus", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = String.format("%02d:%02d", minutes, seconds), fontSize = 56.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { viewModel.start() }, enabled = !isRunning) { Text("Start") }
            Button(onClick = { viewModel.pause() }, enabled = isRunning) { Text("Pause") }
            Button(onClick = { viewModel.reset() }) { Text("Reset") }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Cycles completed: $cycles")

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            // start foreground service so timer will keep running in background
            val intent = Intent(context, FocusForegroundService::class.java).apply {
                action = FocusForegroundService.ACTION_START
            }
            context.startForegroundService(intent)
        }) {
            Text("Start background service")
        }

        Spacer(modifier = Modifier.height(24.dp))
        // Accessibility-based blocking controls (opt-in)
        AccessibilityHelper.AccessibilityButtons(onAddSample = {
            // add a sample package to the block list; user must enable accessibility service manually
            BlockerManager.addPackage(context, "com.android.chrome")
        })

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            // open settings activity
            openSettings(context)
        }) {
            Text("Settings")
        }
    }
}

private fun openSettings(context: Context) {
    val i = Intent(context, Class.forName("com.iamchandan1.safeview.focus.blocker.SettingsActivity")).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    context.startActivity(i)
}
