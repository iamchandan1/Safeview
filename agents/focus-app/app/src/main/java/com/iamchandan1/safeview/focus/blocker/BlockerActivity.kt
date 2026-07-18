package com.iamchandan1.safeview.focus.blocker

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.iamchandan1.safeview.focus.ui.theme.SafeFocusTheme

class BlockerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SafeFocusTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val pkg = intent?.getStringExtra("blocked_package") ?: "unknown"
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(text = "App blocked", style = MaterialTheme.typography.headlineSmall)
                        Text(text = "The app "$pkg" is blocked by SafeFocus.", modifier = Modifier.padding(top = 8.dp))

                        Button(onClick = {
                            // return to main app
                            val i = Intent(this@BlockerActivity, Class.forName("com.iamchandan1.safeview.focus.MainActivity")).apply {
                                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            }
                            startActivity(i)
                            finish()
                        }, modifier = Modifier.padding(top = 24.dp)) {
                            Text("Return to SafeFocus")
                        }
                    }
                }
            }
        }
    }

    override fun onBackPressed() {
        // prevent back navigation to blocked app
        // simply bring user back to the home screen
        val i = Intent(Intent.ACTION_MAIN).apply { addCategory(Intent.CATEGORY_HOME) }
        startActivity(i)
    }
}
