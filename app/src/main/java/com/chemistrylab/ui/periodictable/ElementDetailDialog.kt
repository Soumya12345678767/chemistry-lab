package com.chemistrylab.ui.periodictable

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chemistrylab.R
import com.chemistrylab.model.Element

@Composable
fun ElementDetailDialog(
    element: Element,
    onDismiss: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Black.copy(alpha = 0.5f),
        onClick = onDismiss
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .heightIn(min = 300.dp, max = 600.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = androidx.compose.foundation.layout.CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Header with element symbol and close button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            horizontalAlignment = Alignment.Start
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(80.dp)
                                    .background(colorResource(id = element.category.colorRes))
                                    .clip(RoundedCornerShape(12.dp))
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    verticalArrangement = Arrangement.Center,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = element.symbol,
                                        fontSize = 32.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = getTextColorForCategory(element.category)
                                    )
                                    Text(
                                        text = element.atomicNumber.toString(),
                                        fontSize = 12.sp,
                                        color = getTextColorForCategory(element.category).copy(alpha = 0.7f)
                                    )
                                }
                            }
                        }
                        androidx.compose.material3.IconButton(onClick = onDismiss) {
                            androidx.compose.material3.Icon(
                                imageVector = androidx.compose.material.icons.filled.Close,
                                contentDescription = stringResource(R.string.close)
                            )
                        }
                    }

                    Divider()

                    // Name and basic info
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = element.name,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = element.nameBn,
                            fontSize = 18.sp,
                            color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            InfoChip(label = stringResource(R.string.atomic_number), value = element.atomicNumber.toString())
                            InfoChip(label = stringResource(R.string.atomic_mass), value = "${element.atomicMass} u")
                            InfoChip(label = stringResource(R.string.category), value = stringResource(element.category.labelRes))
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            InfoChip(label = stringResource(R.string.period), value = element.period.toString())
                            InfoChip(label = stringResource(R.string.group), value = element.group.toString())
                            InfoChip(label = stringResource(R.string.block), value = element.block.toUpperCase())
                        }
                    }

                    Divider()

                    // Properties grid
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PropertyRow(label = stringResource(R.string.electron_configuration), value = element.electronConfiguration)
                        PropertyRow(label = stringResource(R.string.electronegativity), value = element.electronegativity?.let { it.toString() } ?: "—")
                        PropertyRow(label = stringResource(R.string.density), value = element.density?.let { "${it} g/cm³" } ?: "—")
                        PropertyRow(label = stringResource(R.string.melting_point), value = element.meltingPoint?.let { "${it} K (${(it - 273.15).toInt()}°C)" } ?: "—")
                        PropertyRow(label = stringResource(R.string.boiling_point), value = element.boilingPoint?.let { "${it} K (${(it - 273.15).toInt()}°C)" } ?: "—")
                        PropertyRow(label = stringResource(R.string.oxidation_states), value = element.oxidationStates.joinToString(", "))
                        PropertyRow(label = stringResource(R.string.phase_at_stp), value = element.phaseAtSTP)
                        PropertyRow(label = stringResource(R.string.discovered_by), value = "${element.discoveredBy} (${element.discoveryYear})")
                    }

                    Divider()

                    // Uses
                    Text(
                        text = stringResource(R.string.uses),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        element.uses.forEach { use ->
                            Text(
                                text = "• $use",
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoChip(label: String, value: String) {
    Card(
        modifier = Modifier
            .weight(1f)
            .padding(4.dp),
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

@Composable
fun PropertyRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 14.sp, color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = androidx.compose.ui.text.TextOverflow.Ellipsis)
    }
}

private fun getTextColorForCategory(category: com.chemistrylab.model.ElementCategory): Color {
    return when (category) {
        com.chemistrylab.model.ElementCategory.ALKALI_METAL,
        com.chemistrylab.model.ElementCategory.ALKALINE_EARTH,
        com.chemistrylab.model.ElementCategory.TRANSITION_METAL,
        com.chemistrylab.model.ElementCategory.POST_TRANSITION,
        com.chemistrylab.model.ElementCategory.NONMETAL,
        com.chemistrylab.model.ElementCategory.HALOGEN,
        com.chemistrylab.model.ElementCategory.LANTHANIDE,
        com.chemistrylab.model.ElementCategory.ACTINIDE -> Color.White
        com.chemistrylab.model.ElementCategory.METALLOID,
        com.chemistrylab.model.ElementCategory.NOBLE_GAS -> Color.Black
        else -> Color.Black
    }
}