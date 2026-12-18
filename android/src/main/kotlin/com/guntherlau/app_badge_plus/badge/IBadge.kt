package com.guntherlau.app_badge_plus.badge

import android.content.Context
import androidx.annotation.Keep

@Keep
interface IBadge {
    fun updateBadge(context: Context, count: Int)

    fun getSupportLaunchers(): List<String>
}
