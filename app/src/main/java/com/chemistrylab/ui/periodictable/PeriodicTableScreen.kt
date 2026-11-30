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
import androidx.compose.foundation.lazy.GridCells
import androidx.compose.foundation.lazy.LazyVerticalGrid
import androidx.compose.foundation.lazy.gridItems
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.ColorMatrixColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chemistrylab.R
import com.chemistrylab.data.ElementsRepository
import com.chemistrylab.model.Element
import com.chemistrylab.util.PeriodicTableLayout

@Composable
fun PeriodicTableScreen() {
    val elements = ElementsRepository.getAllElements()
    val mainTableElements = elements.filter { it.atomicNumber !in 57..71 && it.atomicNumber !in 89..103 }
    val lanthanides = elements.filter { it.atomicNumber in 57..71 }
    val actinides = elements.filter { it.atomicNumber in 89..103 }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = androidx.compose.material3.MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.periodic_table_title),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = androidx.compose.material3.MaterialTheme.colorScheme.onBackground
                )
            }

            // Main periodic table grid
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            ) {
                LazyVerticalGrid(
                    cells = GridCells.Fixed(PeriodicTableLayout.TOTAL_COLS),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    // Period 1: H (1,1) ... He (1,18)
                    // We need to add placeholders for empty cells
                    items(getGridItems(mainTableElements)) { item ->
                        if (item.isPlaceholder) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(Color.Transparent)
                            )
                        } else {
                            ElementCell(element = item.element!!)
                        }
                    }
                }
            }

            // Separator
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(androidx.compose.material3.MaterialTheme.colorScheme.outlineVariant)
                    .padding(horizontal = 16.dp)
            )

            // Lanthanides
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "La-Lu",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .width(40.dp)
                            .padding(start = 8.dp)
                    )
                    lanthanides.forEach { element ->
                        ElementCell(element = element, size = 36.dp)
                    }
                }
            }

            // Actinides
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Ac-Lr",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .width(40.dp)
                            .padding(start = 8.dp)
                    )
                    actinides.forEach { element ->
                        ElementCell(element = element, size = 36.dp)
                    }
                }
            }

            // Legend
            CategoryLegend()
        }
    }
}

private data class GridItem(
    val element: Element?,
    val isPlaceholder: Boolean = false
)

private fun getGridItems(elements: List<Element>): List<GridItem> {
    val items = mutableListOf<GridItem>()
    // Build a map for quick lookup
    val elementMap = elements.associateBy { it.period to it.group }

    for (period in 1..7) {
        for (group in 1..18) {
            if (period == 6 && group == 3) {
                // Lanthanide placeholder
                items.add(GridItem(null, true))
            } else if (period == 7 && group == 3) {
                // Actinide placeholder
                items.add(GridItem(null, true))
            } else {
                val element = elementMap[period to group]
                items.add(GridItem(element))
            }
        }
    }
    return items
}

@Composable
fun ElementCell(
    element: Element,
    size: androidx.compose.ui.unit.Dp = 40.dp,
    onClick: (Element) -> Unit = {}
) {
    val categoryColor = element.category.colorRes
    Card(
        modifier = Modifier
            .size(size)
            .fillMaxSize()
            .clip(RoundedCornerShape(4.dp))
            .padding(2.dp)
            .then(
                androidx.compose.ui.Modifier
                    .background(colorResource(id = categoryColor))
            ),
        onClick = { onClick(element) },
        elevation = androidx.compose.foundation.layout.CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = element.symbol,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = getTextColorForCategory(element.category)
            )
            Text(
                text = element.atomicNumber.toString(),
                fontSize = 8.sp,
                color = getTextColorForCategory(element.category).copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun CategoryLegend() {
    val categories = listOf(
        com.chemistrylab.model.ElementCategory.ALKALI_METAL,
        com.chemistrylab.model.ElementCategory.ALKALINE_EARTH,
        com.chemistrylab.model.ElementCategory.TRANSITION_METAL,
        com.chemistrylab.model.ElementCategory.POST_TRANSITION,
        com.chemistrylab.model.ElementCategory.METALLOID,
        com.chemistrylab.model.ElementCategory.NONMETAL,
        com.chemistrylab.model.ElementCategory.HALOGEN,
        com.chemistrylab.model.ElementCategory.NOBLE_GAS,
        com.chemistrylab.model.ElementCategory.LANTHANIDE,
        com.chemistrylab.model.ElementCategory.ACTINIDE
    )

    androidx.compose.foundation.layout.Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        androidx.compose.foundation.layout.Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            categories.chunked(5).forEach { chunk ->
                androidx.compose.foundation.layout.Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    chunk.forEach { cat ->
                        androidx.compose.foundation.layout.Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .background(colorResource(id = cat.colorRes))
                                    .clip(androidx.compose.foundation.shape.RoundedCornerShape(2.dp))
                            )
                            Text(
                                text = stringResource(id = cat.labelRes),
                                fontSize = 10.sp,
                                color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun getTextColorForCategory(category: com.chemistrylab.model.ElementCategory): Color {
    // Dark text for light backgrounds, white for dark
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