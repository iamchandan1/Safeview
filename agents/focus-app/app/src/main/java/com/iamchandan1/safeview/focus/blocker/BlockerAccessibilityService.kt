package com.iamchandan1.safeview.focus.blocker

import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityService

class BlockerAccessibilityService : AccessibilityService() {
    override fun onServiceConnected() {
        // No-op for now. Service must be enabled by the user in Accessibility settings.
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        val pkg = event.packageName?.toString() ?: return
        try {
            if (BlockerManager.isPackageBlocked(this, pkg)) {
                val i = Intent(this, BlockerActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    putExtra("blocked_package", pkg)
                }
                startActivity(i)
            }
        } catch (t: Throwable) {
            // swallow any errors; accessibility services can be fragile across OEMs
            t.printStackTrace()
        }
    }

    override fun onInterrupt() { /* No-op */ }
}
