package com.guntherlau.app_badge_plus.impl

import android.content.Context
import android.content.Intent
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.BroadcastTool
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class LGLauncherBadge : IBadge {

    companion object {
        private const val INTENT_UPDATE_BADGE = "android.intent.action.BADGE_COUNT_UPDATE"
        private const val PACKAGE_NAME = "badge_count_package_name"
        private const val CLASS_NAME = "badge_count_class_name"
        private const val COUNT = "badge_count"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)
        val intent = Intent(INTENT_UPDATE_BADGE)
        intent.putExtra(PACKAGE_NAME, componentName?.packageName)
        intent.putExtra(CLASS_NAME, componentName?.className)
        intent.putExtra(COUNT, count)
        BroadcastTool.sendBroadcast(context, intent)
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf("com.lge.launcher")
    }
}
