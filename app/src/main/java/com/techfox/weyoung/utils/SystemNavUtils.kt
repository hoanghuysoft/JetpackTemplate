package com.techfox.weyoung.utils

import android.content.Context
import android.content.Intent
import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

object SystemNavUtils {

    /**
     * Returns true if 3-button (or 2-button) system navigation is currently active.
     */
    fun isThreeButtonNavigation(context: Context): Boolean {
        // Check 1: config_navBarInteractionMode
        // 0 = 3 button, 1 = 2 button, 2 = fully gestural
        try {
            val resourceId = context.resources.getIdentifier("config_navBarInteractionMode", "integer", "android")
            if (resourceId > 0) {
                val mode = context.resources.getInteger(resourceId)
                if (mode == 0 || mode == 1) return true
                if (mode == 2) return false
            }
        } catch (_: Exception) {}

        // Check 2: Settings.Secure "navigation_mode"
        try {
            val mode = Settings.Secure.getInt(context.contentResolver, "navigation_mode", -1)
            if (mode == 0 || mode == 1) return true
            if (mode == 2) return false
        } catch (_: Exception) {}

        return false
    }

    /**
     * Opens system navigation settings or general settings if direct route is unavailable.
     */
    fun openSystemNavigationSettings(context: Context) {
        try {
            val intent = Intent("android.settings.SYSTEM_NAVIGATION_SETTINGS").apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            if (intent.resolveActivity(context.packageManager) != null) {
                context.startActivity(intent)
                return
            }
        } catch (_: Exception) {}

        try {
            val intent = Intent(Settings.ACTION_SETTINGS).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
        } catch (_: Exception) {}
    }
}

/**
 * Lifecycle-aware composable state that reacts when the user changes navigation mode in Android settings.
 */
@Composable
fun rememberIsThreeButtonNavigation(): Boolean {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var isThreeButton by remember { mutableStateOf(SystemNavUtils.isThreeButtonNavigation(context)) }

    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                isThreeButton = SystemNavUtils.isThreeButtonNavigation(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    return isThreeButton
}
