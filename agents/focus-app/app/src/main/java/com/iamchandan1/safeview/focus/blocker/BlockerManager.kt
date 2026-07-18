package com.iamchandan1.safeview.focus.blocker

import android.content.Context

object BlockerManager {
    private const val PREFS_NAME = "blocker_prefs"
    private const val KEY_BLOCKED = "blocked_packages"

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
}
