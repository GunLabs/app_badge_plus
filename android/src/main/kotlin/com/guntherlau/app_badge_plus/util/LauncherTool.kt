package com.guntherlau.app_badge_plus.util

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import android.util.Log
import androidx.annotation.Keep

@Keep
object LauncherTool {
    private const val TAG = "Badge"

    fun getClassName(context: Context): String {
        val component = getComponentName(context)
        return component?.className ?: ""
    }

    fun getComponentName(context: Context): ComponentName? {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(context.packageName)
        return launchIntent?.component
    }

    fun getLauncherList(context: Context): List<ResolveInfo?> {
        val intent = Intent(Intent.ACTION_MAIN).apply { addCategory(Intent.CATEGORY_HOME) }
        val resolveList: List<ResolveInfo> = context.packageManager.queryIntentActivities(
            intent,
            PackageManager.MATCH_DEFAULT_ONLY
        )
        val defaultActivity: ResolveInfo? = context.packageManager.resolveActivity(
            intent,
            PackageManager.MATCH_DEFAULT_ONLY
        )
        val list = resolveList.toMutableList()
        if (defaultActivity != null && !resolveList.contains(defaultActivity)) {
            list.add(defaultActivity)
        }
        if (list.isEmpty()) {
            Log.e(TAG, "No launchers found")
        }
        return list
    }
}
