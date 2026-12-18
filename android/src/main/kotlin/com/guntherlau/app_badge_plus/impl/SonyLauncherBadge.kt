package com.guntherlau.app_badge_plus.impl

import android.content.Context
import android.content.Intent
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.BroadcastTool
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class SonyLauncherBadge : IBadge {

    companion object {
        private const val INTENT_UPDATE_BADGE = "com.sonyericsson.home.action.UPDATE_BADGE"
        private const val INTENT_SET_BADGE = "com.sonyericsson.home.action.SET_BADGE"
        private const val PACKAGE_NAME = "packageName"
        private const val ACTIVITY_NAME = "activityName"
        private const val BADGE_MESSAGE = "message"
        private const val SHOW_MESSAGE = "showMessage"
        private const val BADGE_COUNT = "badgeCount"
        private const val RESUME_INTENT = "badge_resumed_intent"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)
        val intent = Intent(INTENT_UPDATE_BADGE)
        intent.putExtra(PACKAGE_NAME, componentName?.packageName)
        intent.putExtra(ACTIVITY_NAME, componentName?.className)
        intent.putExtra(BADGE_MESSAGE, count.toString())
        intent.putExtra(BADGE_COUNT, count)
        intent.putExtra(SHOW_MESSAGE, count > 0)
        BroadcastTool.sendBroadcast(context, intent)

        val intentSet = Intent(INTENT_SET_BADGE)
        intentSet.putExtra(RESUME_INTENT, context.packageManager.getLaunchIntentForPackage(componentName?.packageName ?: ""))
        intentSet.putExtra(PACKAGE_NAME, componentName?.packageName)
        intentSet.putExtra(BADGE_COUNT, count)
        BroadcastTool.sendBroadcast(context, intentSet)
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf(
            "com.sonyericsson.home",
            "com.sonymobile.home"
        )
    }
}
