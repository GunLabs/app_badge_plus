package com.guntherlau.app_badge_plus.impl

import android.content.Context
import android.content.Intent
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.BroadcastTool
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class ApexLauncherBadge : IBadge {

    companion object {
        private const val INTENT_UPDATE_COUNTER = "com.anddoes.launcher.COUNTER_CHANGED"
        private const val PACKAGE_NAME = "package"
        private const val CLASS_NAME = "class"
        private const val COUNT = "count"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)
        val intent = Intent(INTENT_UPDATE_COUNTER)
        intent.putExtra(PACKAGE_NAME, componentName?.packageName)
        intent.putExtra(CLASS_NAME, componentName?.className)
        intent.putExtra(COUNT, count)
        BroadcastTool.sendBroadcast(context, intent)
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf("com.anddoes.launcher")
    }
}
