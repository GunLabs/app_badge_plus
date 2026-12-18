package com.guntherlau.app_badge_plus.impl

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class AsusLauncherBadge : IBadge {

    companion object {
        private const val CONTENT_URI = "content://com.android.badge/badge"
        private const val COLUMN_PACKAGE = "package"
        private const val COLUMN_CLASS = "class"
        private const val COLUMN_BADGE_COUNT = "badgecount"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)
        val uri = Uri.parse(CONTENT_URI)
        val values = ContentValues().apply {
            put(COLUMN_PACKAGE, componentName?.packageName)
            put(COLUMN_CLASS, componentName?.className)
            put(COLUMN_BADGE_COUNT, count)
        }
        try {
            context.contentResolver.insert(uri, values)
        } catch (_: Exception) {
        }
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf(
            "com.asus.launcher",
            "com.google.android.apps.nexuslauncher"
        )
    }
}
