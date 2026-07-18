@@
 @Composable
 fun TimerScreen(viewModel: TimerViewModel) {
     val remaining by viewModel.remainingMillis.collectAsState()
     val isRunning by viewModel.isRunning.collectAsState()
     val cycles by viewModel.cyclesCompleted.collectAsState()
     val context = LocalContext.current
 
     val minutes = (remaining / 1000) / 60
     val seconds = (remaining / 1000) % 60
@@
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
+
+        Spacer(modifier = Modifier.height(24.dp))
+        // Accessibility-based blocking controls (opt-in)
+        AccessibilityHelper.AccessibilityButtons(onAddSample = {
+            // add a sample package to the block list; user must enable accessibility service manually
+            BlockerManager.addPackage(context, "com.android.chrome")
+        })
     }
 }
