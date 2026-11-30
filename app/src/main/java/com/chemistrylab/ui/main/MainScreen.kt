package com.chemistrylab.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemistrylab.R
import com.chemistrylab.ui.periodictable.PeriodicTableScreen
import com.chemistrylab.ui.titration.TitrationScreen
import com.chemistrylab.ui.reactionmixer.ReactionMixerScreen
import com.chemistrylab.ui.flametest.FlameTestScreen
import com.chemistrylab.ui.moleculeviewer.MoleculeViewerScreen

@Composable
fun MainScreen(viewModel: MainViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        // Screen content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            when (currentScreen) {
                Screen.PERIODIC_TABLE -> PeriodicTableScreen()
                Screen.TITRATION -> TitrationScreen()
                Screen.REACTION_MIXER -> ReactionMixerScreen()
                Screen.FLAME_TEST -> FlameTestScreen()
                Screen.MOLECULE_VIEWER -> MoleculeViewerScreen()
            }
        }

        // Bottom Navigation Bar
        NavigationBar(
            modifier = Modifier.fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
        ) {
            Screen.values().forEach { screen ->
                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(id = screen.iconRes),
                            contentDescription = stringResource(id = screen.titleRes)
                        )
                    },
                    label = { Text(stringResource(id = screen.titleRes), fontSize = 12.sp) },
                    selected = currentScreen == screen,
                    onClick = { viewModel.navigateTo(screen) },
                    alwaysShowLabel = true
                )
            }
        }
    }
}