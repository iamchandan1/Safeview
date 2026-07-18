package com.iamchandan1.safeview.focus

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.iamchandan1.safeview.focus.blocker.BlockerManager
import com.iamchandan1.safeview.focus.ui.TimerScreen
import com.iamchandan1.safeview.focus.ui.theme.SafeFocusTheme
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val viewModel: TimerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SafeFocusTheme {
                TimerScreen(viewModel = viewModel)
            }
        }

        // Observe running state and update blocker session flag (used when blocker is set to only block during sessions)
        lifecycleScope.launch {
            viewModel.isRunning.collectLatest { running ->
                BlockerManager.setSessionActive(this@MainActivity, running)
            }
        }

        // If the activity is launched from the blocker activity return-to-app flow, ensure session flag is false
        if (intent?.action == Intent.ACTION_MAIN) {
            BlockerManager.setSessionActive(this, false)
        }
    }
}
