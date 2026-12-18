package com.guntherlau.app_badge_plus.impl

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class NowaLauncherBadge : IBadge {

    companion object {
        private const val CONTENT_URI = "content://cn.nowa.launcher.settings/badge/"
        private const val PACKAGE_NAME = "package"
        private const val CLASS_NAME = "class"
        private const val BADGE_VALUE = "badgeValue"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)
        val uri = Uri.parse(CONTENT_URI)
        val values = ContentValues().apply {
            put(PACKAGE_NAME, componentName?.packageName)
            put(CLASS_NAME, componentName?.className)
            put(BADGE_VALUE, count)
        }
        try {
            context.contentResolver.insert(uri, values)
        } catch (_: Exception) {
        }
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf("cn.nowa.launcher")
    }
}
