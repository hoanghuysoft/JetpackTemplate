package com.techfox.weyoung.ui.main

import android.content.Context
import android.content.SharedPreferences
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.techfox.weyoung.ui.components.core.LiquidBottomTab
import com.techfox.weyoung.ui.components.core.LiquidBottomTabs
import com.techfox.weyoung.ui.components.core.LiquidCircleButton
import com.techfox.weyoung.ui.screens.EmptyTabScreen
import com.techfox.weyoung.ui.theme.isAppInDarkTheme
import com.techfox.weyoung.ui.viewmodels.MainViewModel
import com.techfox.weyoung.ui.viewmodels.TabDestination
import com.techfox.weyoung.utils.rememberIsThreeButtonNavigation

@Composable
fun MainScreen(
    mainViewModel: MainViewModel,
    separateCircleTab: TabDestination? = TabDestination.SEARCH
) {
    val currentTab by mainViewModel.currentTab.collectAsState()
    val context = LocalContext.current

    val prefs = remember { context.getSharedPreferences("weyoung_settings", Context.MODE_PRIVATE) }
    var liquidGlassEnabled by remember {
        mutableStateOf(prefs.getBoolean("pref_liquid_glass", true))
    }
    var previousTab by remember { mutableStateOf<TabDestination?>(null) }

    val separateTab = remember(prefs, separateCircleTab) {
        separateCircleTab ?: run {
            val prefValue = prefs.getString("pref_separate_circle_tab", null)
            prefValue?.let { name ->
                try {
                    TabDestination.valueOf(name)
                } catch (_: Exception) {
                    null
                }
            }
        }
    }

    val isThreeButtonNav = rememberIsThreeButtonNavigation()
    val isLiquidGlassActive = liquidGlassEnabled && !isThreeButtonNav
    val isCircleTabActive = isLiquidGlassActive && separateTab != null && currentTab == separateTab

    BackHandler(enabled = isCircleTabActive) {
        val targetTab = previousTab ?: TabDestination.HOME
        mainViewModel.selectTab(targetTab)
        previousTab = null
    }

    DisposableEffect(prefs) {
        val listener =
            SharedPreferences.OnSharedPreferenceChangeListener { sharedPreferences, key ->
                if (key == "pref_liquid_glass") {
                    liquidGlassEnabled = sharedPreferences.getBoolean("pref_liquid_glass", true)
                }
            }
        prefs.registerOnSharedPreferenceChangeListener(listener)
        onDispose { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
    }

    val backgroundColor = MaterialTheme.colorScheme.background
    val backdrop = rememberLayerBackdrop {
        drawRect(backgroundColor)
        drawContent()
    }

    Scaffold(
        bottomBar = {
            val isDark = isAppInDarkTheme()
            val activeColor = if (isDark) Color.White else Color.Black
            val inactiveColor =
                if (isDark) Color.White.copy(alpha = 0.55f) else Color.Black.copy(alpha = 0.55f)

            val mainTabs = remember(separateTab) {
                if (separateTab != null) {
                    TabDestination.entries.filter { it != separateTab }
                } else {
                    TabDestination.entries
                }
            }

            if (isLiquidGlassActive) {
                if (separateTab == null) {
                    LiquidBottomTabs(
                        selectedTabIndex = { mainTabs.indexOf(currentTab) },
                        onTabSelected = { index ->
                            if (index in mainTabs.indices) {
                                previousTab = currentTab
                                mainViewModel.selectTab(mainTabs[index])
                            }
                        },
                        backdrop = backdrop,
                        tabsCount = mainTabs.size,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        blurIntensity = 8f
                    ) {
                        mainTabs.forEach { tab ->
                            val selected = currentTab == tab
                            val tabColor = if (selected) activeColor else inactiveColor
                            LiquidBottomTab(
                                onClick = {
                                    if (!selected) {
                                        previousTab = currentTab
                                        mainViewModel.selectTab(tab)
                                    }
                                }
                            ) {
                                Icon(
                                    painter = painterResource(id = tab.iconResId),
                                    contentDescription = tab.label,
                                    modifier = Modifier.size(20.dp),
                                    tint = tabColor
                                )
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = tabColor
                                )
                            }
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .navigationBarsPadding()
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        LiquidBottomTabs(
                            selectedTabIndex = { mainTabs.indexOf(currentTab) },
                            onTabSelected = { index ->
                                if (index in mainTabs.indices) {
                                    previousTab = currentTab
                                    mainViewModel.selectTab(mainTabs[index])
                                }
                            },
                            backdrop = backdrop,
                            tabsCount = mainTabs.size,
                            modifier = Modifier.weight(1f),
                            blurIntensity = 8f
                        ) {
                            mainTabs.forEach { tab ->
                                val selected = currentTab == tab
                                val tabColor = if (selected) activeColor else inactiveColor
                                LiquidBottomTab(
                                    onClick = {
                                        if (!selected) {
                                            previousTab = currentTab
                                            mainViewModel.selectTab(tab)
                                        }
                                    }
                                ) {
                                    Icon(
                                        painter = painterResource(id = tab.iconResId),
                                        contentDescription = tab.label,
                                        modifier = Modifier.size(20.dp),
                                        tint = tabColor
                                    )
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = tabColor
                                    )
                                }
                            }
                        }

                        val isCircleSelected = currentTab == separateTab
                        val circleTabColor =
                            if (isCircleSelected) activeColor else inactiveColor
                        val circleSurfaceColor = if (isCircleSelected) {
                            if (isDark) Color.White.copy(alpha = 0.12f) else Color.Black.copy(alpha = 0.08f)
                        } else {
                            Color.Unspecified
                        }

                        LiquidCircleButton(
                            onClick = {
                                if (currentTab != separateTab) {
                                    previousTab = currentTab
                                    mainViewModel.selectTab(separateTab)
                                }
                            },
                            backdrop = backdrop,
                            size = 64.dp,
                            surfaceColor = circleSurfaceColor
                        ) {
                            Icon(
                                painter = painterResource(id = separateTab.iconResId),
                                contentDescription = separateTab.label,
                                modifier = Modifier.size(26.dp),
                                tint = circleTabColor
                            )
                        }
                    }
                }
            } else {
                ShortNavigationBar {
                    TabDestination.entries.forEach { tab ->
                        ShortNavigationBarItem(
                            selected = currentTab == tab,
                            onClick = {
                                if (currentTab != tab) {
                                    previousTab = currentTab
                                    mainViewModel.selectTab(tab)
                                }
                            },
                            icon = {
                                Icon(
                                    painter = painterResource(id = tab.iconResId),
                                    contentDescription = tab.label,
                                    modifier = Modifier.size(24.dp)
                                )
                            },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        val bottomPadding =
            if (isLiquidGlassActive) 0.dp else innerPadding.calculateBottomPadding()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .then(if (isLiquidGlassActive) Modifier.layerBackdrop(backdrop) else Modifier)
                .consumeWindowInsets(WindowInsets(0.dp, 0.dp, 0.dp, bottomPadding))
                .padding(bottom = bottomPadding)
        ) {
            AnimatedVisibility(
                visible = true,
                modifier = Modifier.fillMaxSize()
            ) {
                CompositionLocalProvider(
                    LocalSharedTransitionScope provides LocalSharedTransitionScope.current,
                    LocalAnimatedVisibilityScope provides this@AnimatedVisibility
                ) {
                    Crossfade(targetState = currentTab, label = "TabTransition") { tab ->
                        when (tab) {
                            TabDestination.HOME -> EmptyTabScreen(
                                title = "Home",
                                subtitle = "WeYoung template is ready.",
                                actionLabel = "Open Settings",
                                onActionClick = { GlobalNavigator.navigateTo(AppRoute.Settings) }
                            )
                            TabDestination.SEARCH -> EmptyTabScreen(title = "Search")
                            TabDestination.GALLERY -> EmptyTabScreen(title = "Gallery")
                            TabDestination.CHAT -> EmptyTabScreen(title = "Chat")
                            TabDestination.PROFILE -> EmptyTabScreen(
                                title = "Profile",
                                actionLabel = "Settings",
                                onActionClick = { GlobalNavigator.navigateTo(AppRoute.Settings) }
                            )
                        }
                    }
                }
            }
        }
    }
}
