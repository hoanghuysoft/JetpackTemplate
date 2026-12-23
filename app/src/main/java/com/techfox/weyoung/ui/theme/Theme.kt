package com.techfox.weyoung.ui.theme

import android.app.Activity
import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.core.view.WindowCompat
import com.techfox.weyoung.R

const val PREF_THEME = "pref_theme"
const val THEME_SYSTEM = 0
const val THEME_LIGHT = 1
const val THEME_DARK = 2

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    background = Color.Black,
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

@ExperimentalTextApi
val GoogleSansFlex = FontFamily(
    Font(
        resId = R.font.google_sans_flex,
        weight = FontWeight.Normal,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(400),
            FontVariation.width(100f),
//            FontVariation.Setting("ROND", 100f)
        )
    )
)

@OptIn(
    ExperimentalMaterial3ExpressiveApi::class,
    ExperimentalTextApi::class,
    ExperimentalSharedTransitionApi::class
)
@Composable
fun WeYoungTheme(
    themeOverride: Int? = null,
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val view = LocalView.current

    val prefs = remember { context.getSharedPreferences("weyoung_settings", Context.MODE_PRIVATE) }
    val themePref = themeOverride ?: prefs.getInt(PREF_THEME, THEME_SYSTEM)

    var trueBlackEnabled by remember {
        mutableStateOf(prefs.getBoolean("pref_true_black", true))
    }

    DisposableEffect(prefs) {
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { sharedPreferences, key ->
            if (key == "pref_true_black") {
                trueBlackEnabled = sharedPreferences.getBoolean("pref_true_black", true)
            }
        }
        prefs.registerOnSharedPreferenceChangeListener(listener)
        onDispose { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
    }

    val darkTheme = when (themePref) {
        THEME_LIGHT -> false
        THEME_DARK -> true
        else -> isSystemInDarkTheme()
    }

    val colorScheme = when {
        dynamicColor -> {
            if (darkTheme) {
                val base = dynamicDarkColorScheme(context)
                if (trueBlackEnabled) {
                    base.copy(
                        background = Color.Black
                    )
                } else {
                    base
                }
            } else {
                dynamicLightColorScheme(context)
            }
        }
        darkTheme -> {
            if (trueBlackEnabled) {
                DarkColorScheme.copy(
                    background = Color.Black
                )
            } else {
                darkColorScheme(
                    primary = Purple80,
                    secondary = PurpleGrey80,
                    tertiary = Pink80
                )
            }
        }
        else -> LightColorScheme
    }

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            if (Build.VERSION.SDK_INT < 35) {
                @Suppress("DEPRECATION")
                window.statusBarColor = Color.Transparent.toArgb()
                @Suppress("DEPRECATION")
                window.navigationBarColor = Color.Transparent.toArgb()
            }
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        typography = Typography(
            displayLarge = MaterialTheme.typography.displayLarge.copy(fontFamily = GoogleSansFlex),
            displayMedium = MaterialTheme.typography.displayMedium.copy(fontFamily = GoogleSansFlex),
            displaySmall = MaterialTheme.typography.displaySmall.copy(fontFamily = GoogleSansFlex),
            headlineLarge = MaterialTheme.typography.headlineLarge.copy(fontFamily = GoogleSansFlex),
            headlineMedium = MaterialTheme.typography.headlineMedium.copy(fontFamily = GoogleSansFlex),
            headlineSmall = MaterialTheme.typography.headlineSmall.copy(fontFamily = GoogleSansFlex),
            titleLarge = MaterialTheme.typography.titleLarge.copy(fontFamily = GoogleSansFlex),
            titleMedium = MaterialTheme.typography.titleMedium.copy(fontFamily = GoogleSansFlex),
            titleSmall = MaterialTheme.typography.titleSmall.copy(fontFamily = GoogleSansFlex),
            bodyLarge = MaterialTheme.typography.bodyLarge.copy(fontFamily = GoogleSansFlex),
            bodyMedium = MaterialTheme.typography.bodyMedium.copy(fontFamily = GoogleSansFlex),
            bodySmall = MaterialTheme.typography.bodySmall.copy(fontFamily = GoogleSansFlex),
            labelLarge = MaterialTheme.typography.labelLarge.copy(fontFamily = GoogleSansFlex),
            labelMedium = MaterialTheme.typography.labelMedium.copy(fontFamily = GoogleSansFlex),
            labelSmall = MaterialTheme.typography.labelSmall.copy(fontFamily = GoogleSansFlex)
        ),
        content = content
    )
}

@Composable
fun isAppInDarkTheme(): Boolean {
    return MaterialTheme.colorScheme.surface.luminance() < 0.5f
}