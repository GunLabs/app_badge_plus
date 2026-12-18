package com.guntherlau.app_badge_plus.util

import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.annotation.Keep

@Keep
object BroadcastTool {
    private const val TAG = "Badge"

    fun sendBroadcast(context: Context, intent: Intent) {
        try {
            context.sendBroadcast(intent)
        } catch (e: Exception) {
            Log.e(TAG, "Unable to send broadcast", e)
        }
    }

    fun sendDefaultBroadcast(context: Context, intent: Intent) {
        try {
            context.sendBroadcast(intent)
        } catch (e: Exception) {
            Log.e(TAG, "Unable to send default broadcast", e)
        }
    }
}
