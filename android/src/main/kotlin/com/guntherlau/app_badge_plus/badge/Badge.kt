package com.guntherlau.app_badge_plus.badge

import android.app.Notification
import android.content.Context
import android.content.Intent
import android.content.pm.ResolveInfo
import android.util.Log
import androidx.annotation.Keep
import com.guntherlau.app_badge_plus.impl.ApexLauncherBadge
import com.guntherlau.app_badge_plus.impl.AsusLauncherBadge
import com.guntherlau.app_badge_plus.impl.DefaultBadge
import com.guntherlau.app_badge_plus.impl.HtcLauncherBadge
import com.guntherlau.app_badge_plus.impl.HuaweiLauncherBadge
import com.guntherlau.app_badge_plus.impl.LGLauncherBadge
import com.guntherlau.app_badge_plus.impl.MiUIBadge
import com.guntherlau.app_badge_plus.impl.NowaLauncherBadge
import com.guntherlau.app_badge_plus.impl.OPPOLauncherBadge
import com.guntherlau.app_badge_plus.impl.SamsungLauncherBadge
import com.guntherlau.app_badge_plus.impl.SonyLauncherBadge
import com.guntherlau.app_badge_plus.impl.VivoLauncherBadge
import com.guntherlau.app_badge_plus.impl.YandexLauncherBadge
import com.guntherlau.app_badge_plus.impl.ZTELauncherBadge
import com.guntherlau.app_badge_plus.util.LauncherTool

@Keep
object Badge {

    private const val TAG = "Badge"
    private var badges: MutableList<Class<out IBadge>> = mutableListOf()
    private var badgeImpl: IBadge? = null
    var notification: Notification? = null

    @Volatile
    private var isBadgeSupported: Boolean? = null
    private val badgeSupportedLock = Any()

    init {
        badges.add(DefaultBadge::class.java)
        badges.add(ApexLauncherBadge::class.java)
        badges.add(AsusLauncherBadge::class.java)
        badges.add(HtcLauncherBadge::class.java)
        badges.add(HuaweiLauncherBadge::class.java)
        badges.add(LGLauncherBadge::class.java)
        badges.add(MiUIBadge::class.java)
        badges.add(NowaLauncherBadge::class.java)
        badges.add(OPPOLauncherBadge::class.java)
        badges.add(SamsungLauncherBadge::class.java)
        badges.add(SonyLauncherBadge::class.java)
        badges.add(VivoLauncherBadge::class.java)
        badges.add(YandexLauncherBadge::class.java)
        badges.add(ZTELauncherBadge::class.java)
    }

    fun applyNotification(notification: Notification?) {
        this.notification = notification
    }

    fun isBadgeSupported(context: Context): Boolean {
        if (isBadgeSupported == null) {
            synchronized(badgeSupportedLock) {
                if (isBadgeSupported == null) {
                    repeat(3) { attempt ->
                        try {
                            Log.i(TAG, "Checking launcher badge support, attempt ${attempt + 1}")
                            if (initBadge(context)) {
                                updateBadge(context, 0)
                                isBadgeSupported = true
                                Log.i(TAG, "Badge is supported by launcher")
                                return@synchronized true
                            } else {
                                Log.e(TAG, "Failed to initialize badge provider")
                                isBadgeSupported = false
                            }
                        } catch (e: BadgeException) {
                            Log.e(TAG, "Badge init failed", e)
                            isBadgeSupported = false
                        }
                    }
                }
            }
        }
        return isBadgeSupported ?: false
    }

    fun updateBadge(context: Context, count: Int) {
        try {
            updateBadgeOrThrow(context, count)
        } catch (e: BadgeException) {
            Log.e(TAG, "Unable to update badge", e)
        }
    }

    @Throws(BadgeException::class)
    private fun updateBadgeOrThrow(context: Context, count: Int) {
        if (badgeImpl == null) {
            val launcherReady = initBadge(context)
            if (!launcherReady) {
                throw BadgeException("No default launcher available")
            }
        }
        try {
            badgeImpl?.updateBadge(context, count)
        } catch (e: Exception) {
            throw BadgeException("Unable to update badge", e)
        }
    }

    private fun initBadge(context: Context): Boolean {
        val launchIntent: Intent? = context.packageManager.getLaunchIntentForPackage(context.packageName)
        if (launchIntent == null) {
            Log.e(TAG, "Unable to find launch intent for package: ${context.packageName}")
            return false
        }

        val resolveList: List<ResolveInfo?> = LauncherTool.getLauncherList(context)
        for (resolveInfo in resolveList) {
            val activityInfo = resolveInfo?.activityInfo?.packageName
            Log.i(TAG, "Checking launcher $activityInfo")

            for (badgeClass in badges) {
                val candidate: IBadge? = try {
                    badgeClass.getDeclaredConstructor().newInstance()
                } catch (ignore: Exception) {
                    null
                }

                if (candidate != null && candidate.getSupportLaunchers().contains(activityInfo)) {
                    badgeImpl = candidate
                    break
                }
            }
            if (badgeImpl != null) {
                break
            }
        }

        return badgeImpl != null
    }
}
