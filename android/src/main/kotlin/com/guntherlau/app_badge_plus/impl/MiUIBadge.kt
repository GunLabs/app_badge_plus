package com.guntherlau.app_badge_plus.impl

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.IBadge
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
class MiUIBadge : IBadge {

    companion object {
        private const val PROVIDER_CONTENT_URI = "content://com.miui.home.launcher.provider/badge"
        private const val EXTRA_UPDATE_APPLICATION_MESSAGE_TEXT = "android.intent.extra.update_application_message_text"
        private const val EXTRA_UPDATE_APPLICATION_COMPONENT_NAME = "android.intent.extra.update_application_component_name"
        private const val DEFAULT_INT_VALUE = "default_int_value"
    }

    override fun updateBadge(context: Context, count: Int) {
        val componentName = LauncherTool.getComponentName(context)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
            val bundle = Bundle().apply {
                putString(EXTRA_UPDATE_APPLICATION_COMPONENT_NAME, componentName?.flattenToShortString())
                putString(EXTRA_UPDATE_APPLICATION_MESSAGE_TEXT, if (count == 0) "" else count.toString())
            }
            context.contentResolver.call(
                Uri.parse(PROVIDER_CONTENT_URI), "setMessageCount", null, bundle
            )
        } else {
            val uri = Uri.parse(PROVIDER_CONTENT_URI)
            val values = ContentValues().apply {
                put(EXTRA_UPDATE_APPLICATION_COMPONENT_NAME, componentName?.flattenToShortString())
                put(EXTRA_UPDATE_APPLICATION_MESSAGE_TEXT, if (count == 0) "" else count.toString())
                put(DEFAULT_INT_VALUE, 0)
            }
            try {
                context.contentResolver.insert(uri, values)
            } catch (_: Exception) {
            }
        }
    }

    override fun getSupportLaunchers(): List<String> {
        return listOf("com.miui.home")
    }
}
