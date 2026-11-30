package com.chemistrylab.ui.titration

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
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.ColorMatrixColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chemistrylab.R
import com.chemistrylab.util.TitrationCalculator
import com.chemistrylab.util.TitrationCalculator.calculateState
import com.chemistrylab.util.TitrationCalculator.addDrop
import com.chemistrylab.util.TitrationCalculator.addDrops
import com.chemistrylab.util.TitrationCalculator.EQUIVALENCE_VOLUME
import com.chemistrylab.util.TitrationCalculator.getIndicatorColor
import com.chemistrylab.util.TitrationCalculator.isPink
import com.chemistrylab.util.TitrationCalculator.generateCurvePoints

@Composable
fun TitrationScreen() {
    var naohVolume by remember { mutableStateOf(0.0) }
    val state = calculateState(naohVolume)
    val curvePoints = remember { generateCurvePoints() }

    val indicatorColor by animateColorAsState(
        targetValue = Color(getIndicatorColor(state.ph)),
        animationSpec = androidx.compose.animation.tween(500)
    )
    val solutionColor by animateColorAsState(
        targetValue = indicatorColor,
        animationSpec = androidx.compose.animation.tween(500)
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
                    text = stringResource(R.string.titration_title),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Main content area
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Apparatus visualization
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                ) {
                    ApparatusView(
                        naohVolume = naohVolume,
                        state = state,
                        solutionColor = solutionColor,
                        indicatorColor = indicatorColor
                    )
                }

                // Info panel
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = androidx.compose.material3.CardDefaults.cardColors(
                        containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceContainerHighest
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = stringResource(R.string.volume_naoh, naohVolume),
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = stringResource(R.string.current_ph, state.ph),
                                    fontSize = 16.sp,
                                    color = androidx.compose.material3.MaterialTheme.colorScheme.primary
                                )
                            }
                            Column(
                                horizontalAlignment = Alignment.End
                            ) {
                                Text(
                                    text = stringResource(R.string.drop_count, state.dropCount),
                                    fontSize = 14.sp
                                )
                                Text(
                                    text = stringResource(R.string.indicator),
                                    fontSize = 12.sp,
                                    color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        if (state.isAtEquivalence) {
                            Text(
                                text = stringResource(R.string.endpoint_reached),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = androidx.compose.material3.MaterialTheme.colorScheme.primary
                            )
                        } else if (state.isAfterEquivalence) {
                            Text(
                                text = stringResource(R.string.endpoint_volume, EQUIVALENCE_VOLUME),
                                fontSize = 14.sp,
                                color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Divider()
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(text = stringResource(R.string.concentration_hcl), fontSize = 12.sp)
                            Text(text = stringResource(R.string.concentration_naoh), fontSize = 12.sp)
                        }
                    }
                }

                // pH Curve
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = androidx.compose.material3.CardDefaults.cardColors(
                        containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceContainerHighest
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.ph_curve),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        PHChart(curvePoints = curvePoints, currentPoint = naohVolume to state.ph)
                    }
                }

                // Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { naohVolume = addDrop(naohVolume) },
                        modifier = Modifier.weight(1f).height(48.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(text = stringResource(R.string.add_drop), fontSize = 16.sp)
                    }
                    Button(
                        onClick = { naohVolume = addDrops(naohVolume, 5) },
                        modifier = Modifier.weight(1f).height(48.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Text(text = stringResource(R.string.add_drops), fontSize = 16.sp)
                    }
                    Button(
                        onClick = { naohVolume = 0.0 },
                        modifier = Modifier.weight(1f).height(48.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Text(text = stringResource(R.string.reset), fontSize = 16.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun ApparatusView(
    naohVolume: Double,
    state: TitrationCalculator.TitrationState,
    solutionColor: Color,
    indicatorColor: Color
) {
    val buretteHeight = 250.dp
    val buretteWidth = 30.dp
    val fillRatio = (naohVolume / 50.0).coerceIn(0f, 1f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Burette
        Box(
            modifier = Modifier
                .size(buretteWidth, buretteHeight)
                .align(Alignment.TopEnd)
                .background(Color(0xFFE8E8E8))
                .clip(RoundedCornerShape(4.dp))
        ) {
            // Burette fill
            Box(
                modifier = Modifier
                    .width(buretteWidth)
                    .height(buretteHeight * fillRatio)
                    .align(Alignment.BottomCenter)
                    .background(Color(0xFFB0E0E6))
                    .clip(RoundedCornerShape(0.dp, 0.dp, 4.dp, 4.dp))
            )
            // Burette markings
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 20.dp, bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                repeat(10) { i ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(Color.Gray)
                    )
                    if (i % 2 == 0) {
                        Text(
                            text = "${50 - i * 5}",
                            fontSize = 8.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(start = 36.dp)
                        )
                    }
                }
            }
            // Stopcock
            Box(
                modifier = Modifier
                    .size(36.dp, 20.dp)
                    .align(Alignment.BottomCenter)
                    .offset(y = 10.dp)
                    .background(Color.DarkGray)
                    .clip(RoundedCornerShape(4.dp))
            )
        }

        // Flask
        Box(
            modifier = Modifier
                .size(120.dp, 160.dp)
                .align(Alignment.BottomCenter)
        ) {
            // Flask body
            Box(
                modifier = Modifier
                    .size(120.dp, 100.dp)
                    .align(Alignment.BottomCenter)
                    .background(Color.Transparent)
                    .clip(FlaskShape())
            ) {
                // Solution
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(solutionColor)
                        .clip(FlaskShape())
                )
            }
            // Flask neck
            Box(
                modifier = Modifier
                    .width(24.dp)
                    .height(60.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = -60.dp)
                    .background(Color(0xFFE8E8E8))
                    .clip(RoundedCornerShape(0.dp, 0.dp, 4.dp, 4.dp))
            ) {
                // Indicator color at top
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .align(Alignment.TopCenter)
                        .background(indicatorColor)
                        .clip(RoundedCornerShape(0.dp, 0.dp, 4.dp, 4.dp))
                )
            }
        }

        // Drop animation (simplified)
        if (naohVolume > 0 && naohVolume < 50) {
            Box(
                modifier = Modifier
                    .size(8.dp, 8.dp)
                    .align(Alignment.TopCenter)
                    .offset(x = -60.dp, y = 20.dp)
                    .background(Color(0xFFB0E0E6))
                    .clip(androidx.compose.foundation.shape.CircleShape)
            )
        }
    }
}

class FlaskShape : androidx.compose.ui.graphics.Shape {
    override fun createOutline(
        size: androidx.compose.ui.unit.LayoutSize,
        layoutDirection: androidx.compose.ui.layout.LayoutDirection,
        density: androidx.compose.ui.unit.Density
    ): androidx.compose.ui.graphics.Outline {
        val width = size.width.toPx()
        val height = size.height.toPx()
        val path = androidx.compose.ui.graphics.Path()
        val bottomRadius = width / 2
        val neckWidth = width * 0.2

        path.moveTo(bottomRadius, height)
        path.lineTo(bottomRadius, height * 0.3)
        path.cubicTo(
            bottomRadius, height * 0.15,
            width * 0.75, 0,
            width * 0.5, 0
        )
        path.cubicTo(
            width * 0.25, 0,
            0, height * 0.15,
            0, height * 0.3
        )
        path.lineTo(0, height)
        path.close()
        return androidx.compose.ui.graphics.Outline.Generic(path)
    }
}

@Composable
fun PHChart(
    curvePoints: List<Pair<Double, Double>>,
    currentPoint: Pair<Double, Double>
) {
    val width = 300.dp
    val height = 180.dp

    androidx.compose.foundation.Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .background(androidx.compose.material3.MaterialTheme.colorScheme.surface)
            .clip(RoundedCornerShape(8.dp))
    ) {
        val maxVolume = 50f
        val maxPH = 14f
        val padding = 40f
        val drawWidth = size.width - 2 * padding
        val drawHeight = size.height - 2 * padding

        // Draw axes
        val axisPaint = androidx.compose.ui.graphics.Paint().apply {
            color = androidx.compose.material3.MaterialTheme.colorScheme.outlineVariant
            strokeWidth = 1f
            style = androidx.compose.ui.graphics.Paint.Style.Stroke
        }
        val gridPaint = androidx.compose.ui.graphics.Paint().apply {
            color = androidx.compose.material3.MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
            strokeWidth = 0.5f
            style = androidx.compose.ui.graphics.Paint.Style.Stroke
            pathEffect = androidx.compose.ui.graphics.PathEffect.makeDashPathEffect(floatArrayOf(5f, 5f), 0f)
        }

        // Y-axis grid lines (pH)
        for (ph in 0..14 step 2) {
            val y = padding + (ph / maxPH) * drawHeight
            drawLine(gridPaint, start = androidx.compose.ui.geometry.Offset(padding, y), end = androidx.compose.ui.geometry.Offset(padding + drawWidth, y))
        }

        // X-axis grid lines (volume)
        for (vol in 0..maxVolume.toInt() step 5) {
            val x = padding + (vol / maxVolume) * drawWidth
            drawLine(gridPaint, start = androidx.compose.ui.geometry.Offset(x, padding), end = androidx.compose.ui.geometry.Offset(x, padding + drawHeight))
        }

        // Axes
        drawLine(axisPaint, start = androidx.compose.ui.geometry.Offset(padding, padding), end = androidx.compose.ui.geometry.Offset(padding, padding + drawHeight))
        drawLine(axisPaint, start = androidx.compose.ui.geometry.Offset(padding, padding + drawHeight), end = androidx.compose.ui.geometry.Offset(padding + drawWidth, padding + drawHeight))

        // Axis labels
        val textPaint = androidx.compose.ui.graphics.Paint().apply {
            color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
            textSize = 10f
        }
        for (ph in 0..14 step 2) {
            val y = padding + (ph / maxPH) * drawHeight
            drawText(text = "${14 - ph}", offset = androidx.compose.ui.geometry.Offset(4f, y + 4f), paint = textPaint)
        }
        for (vol in 0..maxVolume.toInt() step 10) {
            val x = padding + (vol / maxVolume) * drawWidth
            drawText(text = "$vol", offset = androidx.compose.ui.geometry.Offset(x - 8f, padding + drawHeight + 18f), paint = textPaint)
        }

        // Axis titles
        drawText(
            text = "pH",
            offset = androidx.compose.ui.geometry.Offset(4f, padding - 10f),
            paint = textPaint.apply { textSize = 12f }
        )
        drawText(
            text = "NaOH (mL)",
            offset = androidx.compose.ui.geometry.Offset(padding + drawWidth / 2 - 20f, padding + drawHeight + 35f),
            paint = textPaint.apply { textSize = 12f }
        )

        // Curve
        val curvePaint = androidx.compose.ui.graphics.Paint().apply {
            color = androidx.compose.material3.MaterialTheme.colorScheme.primary
            strokeWidth = 2f
            style = androidx.compose.ui.graphics.Paint.Style.Stroke
            isAntiAlias = true
        }
        val curvePath = androidx.compose.ui.graphics.Path()
        curvePoints.forEachIndexed { index, (vol, ph) ->
            val x = padding + (vol.toFloat() / maxVolume) * drawWidth
            val y = padding + (1f - ph.toFloat() / maxPH) * drawHeight
            if (index == 0) curvePath.moveTo(x, y) else curvePath.lineTo(x, y)
        }
        drawPath(curvePath, curvePaint)

        // Current point
        val currentX = padding + (currentPoint.first.toFloat() / maxVolume) * drawWidth
        val currentY = padding + (1f - currentPoint.second.toFloat() / maxPH) * drawHeight
        val pointPaint = androidx.compose.ui.graphics.Paint().apply {
            color = androidx.compose.material3.MaterialTheme.colorScheme.error
            style = androidx.compose.ui.graphics.Paint.Style.Fill
        }
        drawCircle(
            center = androidx.compose.ui.geometry.Offset(currentX, currentY),
            radius = 6f,
            paint = pointPaint
        )

        // Equivalence point line
        val eqX = padding + (EQUIVALENCE_VOLUME.toFloat() / maxVolume) * drawWidth
        val eqPaint = androidx.compose.ui.graphics.Paint().apply {
            color = androidx.compose.material3.MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
            strokeWidth = 1f
            style = androidx.compose.ui.graphics.Paint.Style.Stroke
            pathEffect = androidx.compose.ui.graphics.PathEffect.makeDashPathEffect(floatArrayOf(4f, 4f), 0f)
        }
        drawLine(eqPaint, start = androidx.compose.ui.geometry.Offset(eqX, padding), end = androidx.compose.ui.geometry.Offset(eqX, padding + drawHeight))
        drawText(
            text = "Eq. Point",
            offset = androidx.compose.ui.geometry.Offset(eqX - 20f, padding - 5f),
            paint = textPaint.apply { color = androidx.compose.material3.MaterialTheme.colorScheme.primary }
        )
    }
}