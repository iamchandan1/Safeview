package com.iamchandan1.safeview.focus.blocker

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.iamchandan1.safeview.focus.ui.theme.SafeFocusTheme

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SafeFocusTheme {
                SettingsScreen()
            }
        }
    }
}

@Composable
fun SettingsScreen() {
    val ctx = LocalContext.current
    var newPkg by remember { mutableStateOf("") }
    var enabled by remember { mutableStateOf(BlockerManager.isBlockingEnabled(ctx)) }
    var onlyDuring by remember { mutableStateOf(BlockerManager.isOnlyDuringSession(ctx)) }
    var packages by remember { mutableStateOf(BlockerManager.getBlockedPackages(ctx).toList()) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Blocker Settings", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Text("Enable blocking")
            Spacer(modifier = Modifier.width(8.dp))
            Switch(checked = enabled, onCheckedChange = {
                enabled = it
                BlockerManager.setBlockingEnabled(ctx, it)
            })
        }

        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Text("Only during active focus session")
            Spacer(modifier = Modifier.width(8.dp))
            Switch(checked = onlyDuring, onCheckedChange = {
                onlyDuring = it
                BlockerManager.setOnlyDuringSession(ctx, it)
            })
        }

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(value = newPkg, onValueChange = { newPkg = it }, label = { Text("Package name to block (e.g. com.android.chrome)") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            if (newPkg.isBlank()) {
                Toast.makeText(ctx, "Enter a package name", Toast.LENGTH_SHORT).show()
            } else {
                BlockerManager.addPackage(ctx, newPkg.trim())
                packages = BlockerManager.getBlockedPackages(ctx).toList()
                newPkg = ""
            }
        }) { Text("Add package") }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Blocked packages:")
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(packages) { pkg ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(pkg)
                    Button(onClick = {
                        BlockerManager.removePackage(ctx, pkg)
                        packages = BlockerManager.getBlockedPackages(ctx).toList()
                    }) { Text("Remove") }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { AccessibilityHelper.openAccessibilitySettings(ctx) }) { Text("Open Accessibility Settings") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { DndHelper.openDndSettings(ctx) }) { Text("Open DND Settings") }
    }
}
