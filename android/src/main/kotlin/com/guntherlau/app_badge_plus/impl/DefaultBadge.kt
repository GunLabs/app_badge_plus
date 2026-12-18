package com.guntherlau.app_badge_plus.impl

import android.content.Context
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.badge.BadgeException
import com.guntherlau.app_badge_plus.badge.IBadge

@Keep
class DefaultBadge : IBadge {
    override fun updateBadge(context: Context, count: Int) {
        throw BadgeException("ShortcutBadger.setBadge not implemented")
    }

    override fun getSupportLaunchers(): List<String> {
        return emptyList()
    }
}
