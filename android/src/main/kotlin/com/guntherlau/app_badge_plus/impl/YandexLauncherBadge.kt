package com.guntherlau.app_badge_plus.impl

import android.content.Context
import android.content.Intent
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.BroadcastTool
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class YandexLauncherBadge : IBadge {

    companion object {
        private const val INTENT_UPDATE_BADGE = "com.yandex.launcher.action.UPDATE_BADGE"
        private const val PACKAGE_NAME = "package"
        private const val CLASS_NAME = "class"
        private const val BADGE_COUNT = "badgeValue"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)
        val intent = Intent(INTENT_UPDATE_BADGE)
        intent.putExtra(PACKAGE_NAME, componentName?.packageName)
        intent.putExtra(CLASS_NAME, componentName?.className)
        intent.putExtra(BADGE_COUNT, count)
        BroadcastTool.sendBroadcast(context, intent)
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf("com.yandex.launcher")
    }
}
