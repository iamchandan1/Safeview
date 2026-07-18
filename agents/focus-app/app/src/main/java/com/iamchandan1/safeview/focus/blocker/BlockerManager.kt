package com.iamchandan1.safeview.focus.blocker

import android.content.Context

object BlockerManager {
    private const val PREFS_NAME = "blocker_prefs"
    private const val KEY_BLOCKED = "blocked_packages"
    private const val KEY_ENABLED = "blocker_enabled"
    private const val KEY_ONLY_DURING_SESSION = "blocker_only_during_session"
    private const val KEY_SESSION_ACTIVE = "blocker_session_active"

    private fun prefs(context: Context) = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getBlockedPackages(context: Context): MutableSet<String> {
        return prefs(context).getStringSet(KEY_BLOCKED, mutableSetOf())?.toMutableSet() ?: mutableSetOf()
    }

    fun isPackageBlocked(context: Context, pkg: String): Boolean {
        return getBlockedPackages(context).contains(pkg)
    }

    fun addPackage(context: Context, pkg: String) {
        val set = getBlockedPackages(context)
        set.add(pkg)
        prefs(context).edit().putStringSet(KEY_BLOCKED, set).apply()
    }

    fun removePackage(context: Context, pkg: String) {
        val set = getBlockedPackages(context)
        set.remove(pkg)
        prefs(context).edit().putStringSet(KEY_BLOCKED, set).apply()
    }

    fun isBlockingEnabled(context: Context): Boolean = prefs(context).getBoolean(KEY_ENABLED, false)
    fun setBlockingEnabled(context: Context, enabled: Boolean) = prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply()

    fun isOnlyDuringSession(context: Context): Boolean = prefs(context).getBoolean(KEY_ONLY_DURING_SESSION, true)
    fun setOnlyDuringSession(context: Context, onlyDuring: Boolean) = prefs(context).edit().putBoolean(KEY_ONLY_DURING_SESSION, onlyDuring).apply()

    internal fun setSessionActive(context: Context, active: Boolean) = prefs(context).edit().putBoolean(KEY_SESSION_ACTIVE, active).apply()
    internal fun isSessionActive(context: Context): Boolean = prefs(context).getBoolean(KEY_SESSION_ACTIVE, false)

    /**
     * Returns whether the blocker should act right now (considering enabled flag and session-only setting).
     */
    fun isBlockingActive(context: Context): Boolean {
        val enabled = isBlockingEnabled(context)
        if (!enabled) return false
        val onlyDuring = isOnlyDuringSession(context)
        return if (onlyDuring) isSessionActive(context) else true
    }
}
