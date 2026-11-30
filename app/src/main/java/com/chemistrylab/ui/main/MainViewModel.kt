package com.chemistrylab.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class Screen(
    val titleRes: Int,
    val iconRes: Int
) {
    PERIODIC_TABLE(R.string.nav_periodic_table, R.drawable.ic_periodic_table),
    TITRATION(R.string.nav_titration, R.drawable.ic_titration),
    REACTION_MIXER(R.string.nav_reaction_mixer, R.drawable.ic_reaction_mixer),
    FLAME_TEST(R.string.nav_flame_test, R.drawable.ic_flame_test),
    MOLECULE_VIEWER(R.string.nav_molecule_viewer, R.drawable.ic_molecule_viewer)
}

class MainViewModel : ViewModel() {
    private val _currentScreen = MutableStateFlow(Screen.PERIODIC_TABLE)
    val currentScreen = _currentScreen.asStateFlow()

    fun navigateTo(screen: Screen) {
        viewModelScope.launch {
            _currentScreen.value = screen
        }
    }
}