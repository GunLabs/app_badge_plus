package com.guntherlau.app_badge_plus.impl

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class SamsungLauncherBadge : IBadge {

    companion object {
        private const val CONTENT_URI = "content://com.sec.badge/apps"
        private const val PACKAGE_NAME = "package"
        private const val CLASS_NAME = "class"
        private const val BADGE_COUNT = "badgecount"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)
        val uri = Uri.parse(CONTENT_URI)
        val values = ContentValues().apply {
            put(PACKAGE_NAME, componentName?.packageName)
            put(CLASS_NAME, componentName?.className)
            put(BADGE_COUNT, count)
        }
        try {
            context.contentResolver.update(uri, values, null, null)
        } catch (_: Exception) {
        }
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf(
            "com.sec.android.app.launcher",
            "com.sec.android.app.twlauncher"
        )
    }
}
