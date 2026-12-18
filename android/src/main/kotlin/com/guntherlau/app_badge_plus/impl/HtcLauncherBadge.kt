package com.guntherlau.app_badge_plus.impl

import android.content.Context
import android.content.Intent
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.BroadcastTool
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class HtcLauncherBadge : IBadge {

    companion object {
        private const val INTENT_UPDATE_SHORTCUT = "com.htc.launcher.action.UPDATE_SHORTCUT"
        private const val INTENT_SET_NOTIFICATION = "com.htc.launcher.action.SET_NOTIFICATION"
        private const val PACKAGE_NAME = "packagename"
        private const val COUNT = "badgecount"
        private const val COMPONENT_NAME = "componentname"
        private const val COUNT_INTEGER = "count"
    }

    @Suppress("DEPRECATION")
    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)

        val intent1 = Intent(INTENT_SET_NOTIFICATION)
        intent1.putExtra(PACKAGE_NAME, componentName?.packageName)
        intent1.putExtra(COUNT, count)
        BroadcastTool.sendBroadcast(context, intent1)

        val intent = Intent(INTENT_UPDATE_SHORTCUT)
        intent.putExtra(COMPONENT_NAME, componentName?.flattenToShortString())
        intent.putExtra(COUNT_INTEGER, count)
        BroadcastTool.sendBroadcast(context, intent)
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf("com.htc.launcher")
    }
}
