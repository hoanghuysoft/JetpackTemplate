package com.techfox.weyoung

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import com.techfox.weyoung.ui.components.WeYoungSplashScreen
import com.techfox.weyoung.ui.components.core.Nav3TransitionPreset
import com.techfox.weyoung.ui.components.core.Nav3Transitions
import com.techfox.weyoung.ui.components.core.PredictiveNavDisplay
import com.techfox.weyoung.ui.main.AppRoute
import com.techfox.weyoung.ui.main.GlobalNavigator
import com.techfox.weyoung.ui.main.LocalSharedTransitionScope
import com.techfox.weyoung.ui.main.MainScreen
import com.techfox.weyoung.ui.main.NavigationEvent
import com.techfox.weyoung.ui.main.WeYoungNavigator
import com.techfox.weyoung.ui.screens.EmptyTabScreen
import com.techfox.weyoung.ui.screens.SettingsScreen
import com.techfox.weyoung.ui.theme.PREF_THEME
import com.techfox.weyoung.ui.theme.THEME_SYSTEM
import com.techfox.weyoung.ui.theme.WeYoungTheme
import com.techfox.weyoung.ui.viewmodels.MainViewModel

class MainActivity : FragmentActivity() {
    private val mainViewModel: MainViewModel by viewModels()

    @OptIn(ExperimentalSharedTransitionApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        setTheme(R.style.Theme_WeYoung)
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            val context = LocalContext.current
            val prefs = remember { context.getSharedPreferences("weyoung_settings", MODE_PRIVATE) }
            var showSplash by rememberSaveable {
                mutableStateOf(savedInstanceState == null)
            }

            var currentTheme by remember {
                mutableIntStateOf(prefs.getInt(PREF_THEME, THEME_SYSTEM))
            }

            DisposableEffect(prefs) {
                val listener =
                    SharedPreferences.OnSharedPreferenceChangeListener { sharedPreferences, key ->
                        if (key == PREF_THEME) {
                            currentTheme = sharedPreferences.getInt(PREF_THEME, THEME_SYSTEM)
                        }
                    }
                prefs.registerOnSharedPreferenceChangeListener(listener)
                onDispose { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
            }

            WeYoungTheme(themeOverride = currentTheme) {
                val backStack = rememberNavBackStack(AppRoute.Main)
                val navigator = remember(backStack) { WeYoungNavigator(backStack) }

                LaunchedEffect(navigator) {
                    GlobalNavigator.navigationEvents.collect { event ->
                        when (event) {
                            is NavigationEvent.NavigateTo -> navigator.navigate(event.route)
                            is NavigationEvent.ReplaceWith -> navigator.replace(event.route)
                            is NavigationEvent.PopBackStack -> navigator.goBack()
                        }
                    }
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    SharedTransitionLayout {
                        CompositionLocalProvider(
                            LocalSharedTransitionScope provides this@SharedTransitionLayout
                        ) {
                            PredictiveNavDisplay(
                                backStack = backStack,
                                onBack = { navigator.goBack() },
                                entryDecorators = listOf(
                                    rememberSaveableStateHolderNavEntryDecorator(),
                                    rememberViewModelStoreNavEntryDecorator(),
                                ),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(MaterialTheme.colorScheme.background),
                                entryProvider = entryProvider {
                                    entry<AppRoute.Main> {
                                        MainScreen(mainViewModel = mainViewModel)
                                    }
                                    entry<AppRoute.Settings>(
                                        metadata = Nav3Transitions.metadata(Nav3TransitionPreset.ModalRise)
                                    ) {
                                        SettingsScreen(
                                            onBack = { GlobalNavigator.popBackStack() }
                                        )
                                    }
                                    entry<AppRoute.Detail> { key ->
                                        EmptyTabScreen(
                                            title = "Detail",
                                            subtitle = key.id.ifEmpty { "Detail screen" },
                                            actionLabel = "Back",
                                            onActionClick = { GlobalNavigator.popBackStack() }
                                        )
                                    }
                                }
                            )
                        }
                    }

                    if (showSplash) {
                        WeYoungSplashScreen(
                            onAnimationFinished = {
                                showSplash = false
                            }
                        )
                    }
                }
            }
        }
    }
}
