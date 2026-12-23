package com.techfox.weyoung.ui.main

import androidx.navigation3.runtime.NavKey
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute : NavKey {
    @Serializable
    data object Main : AppRoute

    @Serializable
    data object Settings : AppRoute

    @Serializable
    data class Detail(val id: String = "") : AppRoute
}

class WeYoungNavigator(
    val backStack: MutableList<NavKey>
) {
    fun navigate(route: AppRoute) {
        if (route == AppRoute.Main) {
            if (backStack.size > 1) {
                backStack.subList(1, backStack.size).clear()
            } else if (backStack.isEmpty()) {
                backStack.add(AppRoute.Main)
            }
            return
        }
        backStack.add(route)
    }

    fun replace(route: AppRoute) {
        if (route == AppRoute.Main) {
            navigate(AppRoute.Main)
            return
        }
        if (backStack.size > 1) {
            backStack[backStack.lastIndex] = route
        } else {
            if (backStack.isEmpty()) {
                backStack.add(AppRoute.Main)
            }
            backStack.add(route)
        }
    }

    fun goBack(): Boolean {
        if (backStack.size <= 1) return false
        backStack.removeAt(backStack.lastIndex)
        return true
    }
}

sealed class NavigationEvent {
    data class NavigateTo(val route: AppRoute) : NavigationEvent()
    data class ReplaceWith(val route: AppRoute) : NavigationEvent()
    data object PopBackStack : NavigationEvent()
}

object GlobalNavigator {
    private val _navigationEvents = MutableSharedFlow<NavigationEvent>(
        extraBufferCapacity = 64
    )
    val navigationEvents: SharedFlow<NavigationEvent> = _navigationEvents.asSharedFlow()

    fun navigateTo(route: AppRoute) {
        _navigationEvents.tryEmit(NavigationEvent.NavigateTo(route))
    }

    fun replaceWith(route: AppRoute) {
        _navigationEvents.tryEmit(NavigationEvent.ReplaceWith(route))
    }

    fun popBackStack() {
        _navigationEvents.tryEmit(NavigationEvent.PopBackStack)
    }
}
