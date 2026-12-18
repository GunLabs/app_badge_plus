package com.guntherlau.app_badge_plus.impl

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class VivoLauncherBadge : IBadge {

    companion object {
        private const val CONTENT_URI = "content://com.vivo.launcher.badge/badge"
        private const val PACKAGE_NAME = "package_name"
        private const val CLASS_NAME = "class_name"
        private const val BADGE_NUMBER = "badge_number"
        private const val UPDATE_APP_ID = "update_app_id"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)
        val uri = Uri.parse(CONTENT_URI)
        val values = ContentValues().apply {
            put(PACKAGE_NAME, componentName?.packageName)
            put(CLASS_NAME, componentName?.className)
            put(BADGE_NUMBER, count)
            put(UPDATE_APP_ID, componentName?.packageName)
        }
        try {
            context.contentResolver.insert(uri, values)
        } catch (_: Exception) {
        }
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf(
            "com.vivo.launcher",
            "com.bbk.launcher2"
        )
    }
}
