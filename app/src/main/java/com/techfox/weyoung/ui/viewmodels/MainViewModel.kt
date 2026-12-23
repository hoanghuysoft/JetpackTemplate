package com.techfox.weyoung.ui.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.techfox.weyoung.R

enum class TabDestination(val label: String, val iconResId: Int) {
    HOME("Home", R.drawable.home),
    SEARCH("Search", R.drawable.ai_search),
    GALLERY("Gallery", R.drawable.gallery),
    CHAT("Chat", R.drawable.chat),
    PROFILE("Profile", R.drawable.hugeprofile),
}

class MainViewModel : ViewModel() {
    private val _currentTab = MutableStateFlow(TabDestination.HOME)
    val currentTab: StateFlow<TabDestination> = _currentTab.asStateFlow()

    fun selectTab(tab: TabDestination) {
        _currentTab.value = tab
    }
}
