package com.iamchandan1.safeview.focus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.iamchandan1.safeview.focus.ui.TimerScreen
import com.iamchandan1.safeview.focus.ui.theme.SafeFocusTheme

class MainActivity : ComponentActivity() {
    private val viewModel: TimerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SafeFocusTheme {
                TimerScreen(viewModel = viewModel)
            }
        }
    }
}
