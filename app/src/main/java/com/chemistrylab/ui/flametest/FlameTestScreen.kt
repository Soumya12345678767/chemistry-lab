package com.chemistrylab.ui.flametest

import androidx.compose.animation.animateFloatAsState
import androidx.compose.animation.animateColorAsState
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
import com.chemistrylab.data.FlameTestRepository
import com.chemistrylab.model.FlameTestSalt

@Composable
fun FlameTestScreen() {
    val salts = FlameTestRepository.getAllSalts()
    var selectedSalt by remember { mutableStateOf<FlameTestSalt?>(null) }
    var isTesting by remember { mutableStateOf(false) }
    var flameIntensity by remember { mutableStateOf(0f) }

    val animatedIntensity by animateFloatAsState(
        targetValue = if (isTesting) 1f else 0f,
        animationSpec = androidx.compose.animation.tween(2000, delayMillis = 500)
    )

    val flameColor by animateColorAsState(
        targetValue = if (isTesting) Color(selectedSalt?.flameColor ?: "#FF0000") else Color.Transparent,
        animationSpec = androidx.compose.animation.tween(1000)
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
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = stringResource(R.string.flame_test_title),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.flame_colors_description),
                        fontSize = 14.sp,
                        color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Salt Selector
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.select_metal_salt),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(salts) { salt ->
                        SaltChip(
                            salt = salt,
                            isSelected = selectedSalt?.id == salt.id,
                            onClick = { selectedSalt = it; isTesting = false }
                        )
                    }
                }
            }

            // Flame View
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Burner and Flame
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    BunsenBurnerView(
                        isTesting = isTesting,
                        flameColor = flameColor,
                        flameIntensity = animatedIntensity
                    )
                }

                // Salt Info
                if (selectedSalt != null) {
                    SaltInfoCard(salt = selectedSalt!!)
                }

                // Test Button
                Button(
                    onClick = {
                        if (selectedSalt != null) {
                            isTesting = true
                        }
                    },
                    enabled = selectedSalt != null && !isTesting,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(56.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = androidx.compose.material3.MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(
                        text = if (isTesting) "Testing..." else stringResource(R.string.test_flame),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Reset Button
                if (isTesting) {
                    Button(
                        onClick = { isTesting = false },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .height(48.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(text = "Reset", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun SaltChip(
    salt: FlameTestSalt,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(80.dp)
            .height(100.dp)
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
            // Flame color preview
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(salt.flameColor))
                    .clip(CircleShape)
            )
            Text(
                text = salt.formula,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Text(
                text = salt.name,
                fontSize = 9.sp,
                maxLines = 1,
                overflow = androidx.compose.ui.text.TextOverflow.Ellipsis,
                textAlign = androidx.compose.ui.text.TextAlign.Center
            )
        }
    }
}

@Composable
fun BunsenBurnerView(
    isTesting: Boolean,
    flameColor: Color,
    flameIntensity: Float
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            // Flame
            if (isTesting && flameIntensity > 0) {
                FlameView(
                    color = flameColor,
                    intensity = flameIntensity
                )
            }

            // Burner base
            Box(
                modifier = Modifier
                    .width(80.dp)
                    .height(100.dp)
                    .background(Color(0xFF4A4A4A))
                    .clip(RoundedCornerShape(8.dp, 8.dp, 16.dp, 16.dp))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Gas inlet
                    Box(
                        modifier = Modifier
                            .width(16.dp)
                            .height(20.dp)
                            .background(Color(0xFF2A2A2A))
                            .clip(RoundedCornerShape(4.dp))
                            .padding(top = 16.dp)
                    )
                    // Air vent
                    Box(
                        modifier = Modifier
                            .width(60.dp)
                            .height(8.dp)
                            .background(Color(0xFF6A6A6A))
                            .clip(RoundedCornerShape(4.dp))
                    )
                    // Control knob
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(Color(0xFF8A8A8A))
                            .clip(CircleShape)
                    )
                }
            }

            // Base plate
            Box(
                modifier = Modifier
                    .width(120.dp)
                    .height(16.dp)
                    .background(Color(0xFF3A3A3A))
                    .clip(RoundedCornerShape(8.dp))
            )
        }
    }
}

@Composable
fun FlameView(color: Color, intensity: Float) {
    val height = 120.dp * intensity
    val width = 40.dp * intensity

    Box(
        modifier = Modifier
            .width(width)
            .height(height)
            .graphicsLayer {
                // Flicker effect
                // Note: In a real app, you'd use a proper animation for flicker
            }
    ) {
        // Inner flame (brightest)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height * 0.6f)
                .align(Alignment.BottomCenter)
                .background(color.copy(alpha = 0.9f))
                .clip(FlameShape())
        ) {
            // Core
            Box(
                modifier = Modifier
                    .width(width * 0.4f)
                    .fillMaxHeight()
                    .align(Alignment.BottomCenter)
                    .background(Color.White.copy(alpha = 0.8f))
                    .clip(FlameShape())
            )
        }

        // Outer flame
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color.copy(alpha = 0.4f))
                .clip(FlameShape())
        )
    }
}

class FlameShape : androidx.compose.ui.graphics.Shape {
    override fun createOutline(
        size: androidx.compose.ui.unit.LayoutSize,
        layoutDirection: androidx.compose.ui.layout.LayoutDirection,
        density: androidx.compose.ui.unit.Density
    ): androidx.compose.ui.graphics.Outline {
        val width = size.width.toPx()
        val height = size.height.toPx()
        val path = androidx.compose.ui.graphics.Path()

        path.moveTo(width / 2, height)
        path.cubicTo(
            width * 0.1, height * 0.7,
            width * 0.1, height * 0.3,
            width / 2, 0f
        )
        path.cubicTo(
            width * 0.9, height * 0.3,
            width * 0.9, height * 0.7,
            width / 2, height
        )
        path.close()

        return androidx.compose.ui.graphics.Outline.Generic(path)
    }
}

@Composable
fun SaltInfoCard(salt: FlameTestSalt) {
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
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(salt.flameColor))
                        .clip(CircleShape)
                )
                Column {
                    Text(text = salt.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(text = salt.formula, fontSize = 14.sp, color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Divider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoItem(
                    label = stringResource(R.string.metal_ion),
                    value = salt.metalIon
                )
                InfoItem(
                    label = stringResource(R.string.flame_color),
                    value = salt.flameColorName
                )
            }

            Divider()

            Text(text = salt.description, fontSize = 14.sp)
        }
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Column(
        modifier = Modifier.weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = label, fontSize = 10.sp, color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}