package com.chemistrylab.ui.reactionmixer

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chemistrylab.R
import com.chemistrylab.data.ChemicalsRepository
import com.chemistrylab.data.ReactionsRepository
import com.chemistrylab.model.Chemical
import com.chemistrylab.model.Reaction

@Composable
fun ReactionMixerScreen() {
    val chemicals = ChemicalsRepository.getAllChemicals()
    var selectedChemical1 by remember { mutableStateOf<Chemical?>(null) }
    var selectedChemical2 by remember { mutableStateOf<Chemical?>(null) }
    var reaction by remember { mutableStateOf<Reaction?>(null) }
    var animationProgress by remember { mutableStateOf(0f) }
    var showResult by remember { mutableStateOf(false) }

    val animatedProgress by animateFloatAsState(
        targetValue = if (showResult) 1f else 0f,
        animationSpec = androidx.compose.animation.tween(1500)
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = androidx.compose.material3.MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.reaction_mixer_title),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Chemical Selection
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ChemicalSelector(
                    title = stringResource(if (selectedChemical1 == null) R.string.select_first_chemical else R.string.reactants),
                    chemical = selectedChemical1,
                    chemicals = chemicals,
                    onSelect = { selectedChemical1 = it; selectedChemical2 = null; reaction = null; showResult = false },
                    showClear = selectedChemical1 != null
                )

                if (selectedChemical1 != null) {
                    ChemicalSelector(
                        title = stringResource(R.string.select_second_chemical),
                        chemical = selectedChemical2,
                        chemicals = chemicals.filter { it.id != selectedChemical1!!.id },
                        onSelect = { selectedChemical2 = it; findReaction() },
                        showClear = selectedChemical2 != null
                    )
                }
            }

            // Mix Button
            if (selectedChemical1 != null && selectedChemical2 != null && reaction == null) {
                Button(
                    onClick = { findReaction() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(56.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = androidx.compose.material3.MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(text = stringResource(R.string.mix), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Reaction Animation & Result
            if (reaction != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Animated Reaction Vessel
                    ReactionAnimation(
                        reaction = reaction!!,
                        chemical1 = selectedChemical1!!,
                        chemical2 = selectedChemical2!!,
                        progress = animatedProgress
                    )

                    // Reaction Details
                    ReactionDetails(reaction = reaction!!)
                }
            } else if (selectedChemical1 != null && selectedChemical2 != null) {
                // No reaction found
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(200.dp),
                    colors = androidx.compose.material3.CardDefaults.cardColors(
                        containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceContainerHighest
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            androidx.compose.material3.Icon(
                                imageVector = androidx.compose.material.icons.filled.Science,
                                contentDescription = "",
                                tint = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(48.dp)
                            )
                            Text(
                                text = stringResource(R.string.no_reaction),
                                fontSize = 18.sp,
                                color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "These chemicals don't react under normal conditions",
                                fontSize = 14.sp,
                                color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }
        }
    }

    fun findReaction() {
        val found = ReactionsRepository.getReaction(selectedChemical1!!.id, selectedChemical2!!.id)
        reaction = found
        if (found != null) {
            showResult = true
        }
    }
}

@Composable
fun ChemicalSelector(
    title: String,
    chemical: Chemical?,
    chemicals: List<Chemical>,
    onSelect: (Chemical) -> Unit,
    showClear: Boolean
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            if (showClear) {
                androidx.compose.material3.TextButton(onClick = { onSelect(Chemical("", "", "", "", Chemical.State.SOLID, "", "", "", "")) }) {
                    Text(text = "Clear", fontSize = 12.sp)
                }
            }
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
        ) {
            items(chemicals) { chem ->
                ChemicalChip(
                    chemical = chem,
                    isSelected = chemical?.id == chem.id,
                    onClick = { onSelect(chem) }
                )
            }
        }

        if (chemical != null) {
            SelectedChemicalDisplay(chemical = chemical)
        }
    }
}

@Composable
fun ChemicalChip(
    chemical: Chemical,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .size(72.dp, 96.dp)
            .fillMaxHeight(),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = if (isSelected) androidx.compose.material3.MaterialTheme.colorScheme.primaryContainer else androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant
        ),
        onClick = onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(chemical.color))
                    .clip(CircleShape)
            )
            Text(
                text = chemical.formula,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Text(
                text = chemical.name,
                fontSize = 10.sp,
                maxLines = 1,
                overflow = androidx.compose.ui.text.TextOverflow.Ellipsis,
                textAlign = androidx.compose.ui.text.TextAlign.Center
            )
        }
    }
}

@Composable
fun SelectedChemicalDisplay(chemical: Chemical) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(chemical.color))
                    .clip(CircleShape)
            )
            Column {
                Text(text = chemical.name, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(text = "${chemical.formula} (${stringResource(chemical.state.labelRes)})", fontSize = 12.sp, color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun ReactionAnimation(
    reaction: Reaction,
    chemical1: Chemical,
    chemical2: Chemical,
    progress: Float
) {
    val mixedColor = mixColors(Color(chemical1.color), Color(chemical2.color), progress)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceContainerHighest
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Two beakers pouring into one
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    // Beaker 1
                    BeakerView(
                        chemical = chemical1,
                        pourProgress = progress,
                        isLeft = true
                    )
                    // Beaker 2
                    BeakerView(
                        chemical = chemical2,
                        pourProgress = progress,
                        isLeft = false
                    )
                }

                // Mixed result
                if (progress > 0.3f) {
                    Box(
                        modifier = Modifier
                            .size(80.dp, 100.dp)
                            .background(mixedColor)
                            .clip(RoundedCornerShape(8.dp, 8.dp, 16.dp, 16.dp))
                            .graphicsLayer { alpha = progress }
                    ) {
                        // Bubbles/effects
                        if (progress > 0.6f && reaction.heatChange == com.chemistrylab.model.HeatChange.EXOTHERMIC) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp)
                            ) {
                                androidx.compose.foundation.layout.Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Bottom
                                ) {
                                    repeat(5) { i ->
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .background(Color.White.copy(alpha = 0.7f))
                                                .clip(androidx.compose.foundation.shape.CircleShape)
                                                .graphicsLayer {
                                                    translationY = -progress * 60f * (1 + i * 0.2f)
                                                    alpha = 1f - progress * (0.8f + i * 0.05f)
                                                }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BeakerView(
    chemical: Chemical,
    pourProgress: Float,
    isLeft: Boolean
) {
    val tiltAngle = if (isLeft) -pourProgress * 30f else pourProgress * 30f
    val liquidHeight = (1f - pourProgress) * 0.8f

    Box(
        modifier = Modifier
            .size(60.dp, 80.dp)
            .graphicsLayer {
                rotationZ = tiltAngle
                transformOrigin = androidx.compose.ui.graphics.TransformOrigin.Center
            }
    ) {
        // Beaker outline
        Box(
            modifier = Modifier
                .size(60.dp, 80.dp)
                .background(Color.Transparent)
                .border(2.dp, Color(chemical.color), RoundedCornerShape(4.dp, 4.dp, 12.dp, 12.dp))
        ) {
            // Liquid
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp * liquidHeight)
                    .align(Alignment.BottomCenter)
                    .background(Color(chemical.color))
                    .clip(RoundedCornerShape(2.dp, 2.dp, 10.dp, 10.dp))
            )
        }
        // Label
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .padding(top = -20.dp)
        ) {
            Text(text = chemical.formula, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(chemical.color))
        }
    }
}

@Composable
fun ReactionDetails(reaction: Reaction) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceContainerHighest
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.balanced_equation),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = reaction.balancedEquation,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
            )

            Divider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DetailChip(
                    label = stringResource(R.string.reaction_type),
                    value = stringResource(reaction.reactionType.labelRes)
                )
                DetailChip(
                    label = stringResource(R.string.heat_change),
                    value = stringResource(reaction.heatChange.labelRes)
                )
            }

            Divider()

            Text(
                text = stringResource(R.string.observation),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Text(text = reaction.observation, fontSize = 14.sp)
        }
    }
}

@Composable
fun DetailChip(label: String, value: String) {
    Card(
        modifier = Modifier.weight(1f),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, fontSize = 10.sp, color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant)
            Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

private fun mixColors(color1: Color, color2: Color, ratio: Float): Color {
    val r = (color1.red + (color2.red - color1.red) * ratio)
    val g = (color1.green + (color2.green - color1.green) * ratio)
    val b = (color1.blue + (color2.blue - color1.blue) * ratio)
    return Color(r, g, b, 1f)
}