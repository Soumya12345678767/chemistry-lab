package com.chemistrylab.ui.moleculeviewer

import androidx.compose.animation.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.dragRotation
import androidx.compose.foundation.gestures.dragZoom
import androidx.compose.foundation.gestures.transformable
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
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.drawCircle
import androidx.compose.ui.graphics.drawscope.drawLine
import androidx.compose.ui.graphics.drawscope.drawPath
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chemistrylab.R
import com.chemistrylab.data.MoleculesRepository
import com.chemistrylab.model.Molecule
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.sqrt

@Composable
fun MoleculeViewerScreen() {
    val molecules = MoleculesRepository.getAllMolecules()
    var selectedMolecule by remember { mutableStateOf<Molecule?>(molecules.first()) }
    var rotationX by remember { mutableStateOf(0.3f) }
    var rotationY by remember { mutableStateOf(-0.3f) }
    var scale by remember { mutableStateOf(1f) }
    var showSpaceFilling by remember { mutableStateOf(false) }

    val animatedRotationX by animateFloatAsState(targetValue = rotationX, animationSpec = androidx.compose.animation.spring(dampingRatio = 0.9f))
    val animatedRotationY by animateFloatAsState(targetValue = rotationY, animationSpec = androidx.compose.animation.spring(dampingRatio = 0.9f))
    val animatedScale by animateFloatAsState(targetValue = scale, animationSpec = androidx.compose.animation.spring(dampingRatio = 0.9f))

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
                        text = stringResource(R.string.molecule_viewer_title),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.rotate_instruction),
                        fontSize = 12.sp,
                        color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Molecule Selector
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.select_molecule),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(molecules) { molecule ->
                        MoleculeChip(
                            molecule = molecule,
                            isSelected = selectedMolecule?.id == molecule.id,
                            onClick = { selectedMolecule = it; rotationX = 0.3f; rotationY = -0.3f; scale = 1f }
                        )
                    }
                }
            }

            // 3D Viewer
            if (selectedMolecule != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // 3D Canvas
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .background(androidx.compose.material3.MaterialTheme.colorScheme.surface)
                            .clip(RoundedCornerShape(16.dp))
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onPress = { /* handle press */ },
                                    onTap = { /* handle tap */ }
                                )
                            }
                            .transformable(
                                state = rememberTransformableState { zoom, pan, rotation ->
                                    scale = (scale * zoom).coerceIn(0.3f, 3f)
                                }
                            ) {
                                // Rotation handled by drag
                            }
                            .fillMaxSize()
                    ) {
                        Molecule3DView(
                            molecule = selectedMolecule!!,
                            rotationX = animatedRotationX,
                            rotationY = animatedRotationY,
                            scale = animatedScale,
                            spaceFilling = showSpaceFilling
                        )
                    }

                    // Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { showSpaceFilling = !showSpaceFilling },
                            modifier = Modifier.weight(1f).height(48.dp),
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = if (showSpaceFilling) androidx.compose.material3.MaterialTheme.colorScheme.primary else androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Text(text = if (showSpaceFilling) stringResource(R.string.ball_and_stick) else stringResource(R.string.space_filling), fontSize = 14.sp)
                        }
                        Button(
                            onClick = { rotationX = 0.3f; rotationY = -0.3f; scale = 1f },
                            modifier = Modifier.weight(1f).height(48.dp),
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Text(text = "Reset View", fontSize = 14.sp)
                        }
                    }

                    // Molecule Info
                    MoleculeInfoCard(molecule = selectedMolecule!!)
                }
            }
        }
    }
}

@Composable
fun MoleculeChip(
    molecule: Molecule,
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
            // Mini preview
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(androidx.compose.material3.MaterialTheme.colorScheme.surface)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                MiniMoleculeView(molecule = molecule)
            }
            Text(
                text = molecule.formula,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Text(
                text = molecule.name,
                fontSize = 9.sp,
                maxLines = 1,
                overflow = androidx.compose.ui.text.TextOverflow.Ellipsis,
                textAlign = androidx.compose.ui.text.TextAlign.Center
            )
        }
    }
}

@Composable
fun MiniMoleculeView(molecule: Molecule) {
    // Simple 2D projection for preview
    androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
        val centerX = size.width / 2f
        val centerY = size.height / 2f
        val scale = min(size.width, size.height) * 0.35f

        // Draw bonds first
        molecule.bonds.forEach { bond ->
            val atom1 = molecule.atoms[bond.atomIndex1]
            val atom2 = molecule.atoms[bond.atomIndex2]
            val x1 = centerX + atom1.position.x * scale
            val y1 = centerY - atom1.position.y * scale
            val x2 = centerX + atom2.position.x * scale
            val y2 = centerY - atom2.position.y * scale

            val strokeWidth = when (bond.bondOrder) {
                1 -> 2f
                2 -> 4f
                3 -> 6f
                else -> 2f
            }
            drawLine(
                color = Color.Gray,
                start = androidx.compose.ui.geometry.Offset(x1, y1),
                end = androidx.compose.ui.geometry.Offset(x2, y2),
                strokeWidth = strokeWidth
            )
            // Double bond offset
            if (bond.bondOrder >= 2) {
                val dx = (x2 - x1) * 0.02f
                val dy = (y2 - y1) * 0.02f
                drawLine(
                    color = Color.Gray,
                    start = androidx.compose.ui.geometry.Offset(x1 - dy, y1 + dx),
                    end = androidx.compose.ui.geometry.Offset(x2 - dy, y2 + dx),
                    strokeWidth = 2f
                )
            }
            if (bond.bondOrder == 3) {
                val dx = (x2 - x1) * 0.02f
                val dy = (y2 - y1) * 0.02f
                drawLine(
                    color = Color.Gray,
                    start = androidx.compose.ui.geometry.Offset(x1 + dy, y1 - dx),
                    end = androidx.compose.ui.geometry.Offset(x2 + dy, y2 - dx),
                    strokeWidth = 2f
                )
            }
        }

        // Draw atoms
        molecule.atoms.forEach { atom ->
            val x = centerX + atom.position.x * scale
            val y = centerY - atom.position.y * scale
            val radius = 8f * scale / 50f
            drawCircle(
                color = Color(atom.color),
                center = androidx.compose.ui.geometry.Offset(x, y),
                radius = radius
            )
        }
    }
}

@Composable
fun Molecule3DView(
    molecule: Molecule,
    rotationX: Float,
    rotationY: Float,
    scale: Float,
    spaceFilling: Boolean
) {
    androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
        val centerX = size.width / 2f
        val centerY = size.height / 2f
        val baseScale = min(size.width, size.height) * 0.35f * scale

        // Sort atoms by depth (z) for proper rendering
        val sortedAtoms = molecule.atoms.sortedBy { project(it.position, rotationX, rotationY).z }

        // Project all atoms
        val projected = molecule.atoms.map { atom ->
            val pos = project(atom.position, rotationX, rotationY)
            val x = centerX + pos.x * baseScale
            val y = centerY - pos.y * baseScale
            val z = pos.z
            val radius = if (spaceFilling) {
                // Space-filling: radius based on atomic radius
                getAtomicRadius(atom.elementSymbol) * baseScale * 0.8f
            } else {
                // Ball-and-stick: fixed radius
                12f * scale
            }
            ProjectedAtom(atom, x, y, z, radius)
        }

        // Draw bonds (behind atoms for ball-and-stick)
        if (!spaceFilling) {
            molecule.bonds.forEach { bond ->
                val a1 = projected[bond.atomIndex1]
                val a2 = projected[bond.atomIndex2]
                val avgZ = (a1.z + a2.z) / 2

                val strokeWidth = when (bond.bondOrder) {
                    1 -> 3f * scale
                    2 -> 6f * scale
                    3 -> 9f * scale
                    else -> 3f * scale
                }

                // Gradient bond color
                drawLine(
                    color = Color.Gray.copy(alpha = 0.8f),
                    start = androidx.compose.ui.geometry.Offset(a1.x, a1.y),
                    end = androidx.compose.ui.geometry.Offset(a2.x, a2.y),
                    strokeWidth = strokeWidth
                )

                if (bond.bondOrder >= 2) {
                    val dx = (a2.x - a1.x) * 0.03f
                    val dy = (a2.y - a1.y) * 0.03f
                    drawLine(
                        color = Color.Gray.copy(alpha = 0.8f),
                        start = androidx.compose.ui.geometry.Offset(a1.x - dy, a1.y + dx),
                        end = androidx.compose.ui.geometry.Offset(a2.x - dy, a2.y + dx),
                        strokeWidth = 2f * scale
                    )
                }
                if (bond.bondOrder == 3) {
                    val dx = (a2.x - a1.x) * 0.03f
                    val dy = (a2.y - a1.y) * 0.03f
                    drawLine(
                        color = Color.Gray.copy(alpha = 0.8f),
                        start = androidx.compose.ui.geometry.Offset(a1.x + dy, a1.y - dx),
                        end = androidx.compose.ui.geometry.Offset(a2.x + dy, a2.y - dx),
                        strokeWidth = 2f * scale
                    )
                }
            }
        }

        // Draw atoms with depth shading
        projected.forEach { pAtom ->
            val depthFactor = (1f + pAtom.z * 0.5f).coerceIn(0.3f, 1.2f)
            val atomColor = Color(pAtom.atom.color).copy(alpha = 1f)

            // Shadow
            drawCircle(
                color = Color.Black.copy(alpha = 0.15f * depthFactor),
                center = androidx.compose.ui.geometry.Offset(pAtom.x + 2f, pAtom.y + 2f),
                radius = pAtom.radius
            )

            // Atom sphere
            if (spaceFilling) {
                // Space-filling: solid sphere with gradient
                drawCircle(
                    color = atomColor,
                    center = androidx.compose.ui.geometry.Offset(pAtom.x, pAtom.y),
                    radius = pAtom.radius
                )
                // Highlight
                drawCircle(
                    color = Color.White.copy(alpha = 0.3f),
                    center = androidx.compose.ui.geometry.Offset(pAtom.x - pAtom.radius * 0.3f, pAtom.y - pAtom.radius * 0.3f),
                    radius = pAtom.radius * 0.3f
                )
            } else {
                // Ball-and-stick: smaller balls with outline
                drawCircle(
                    color = atomColor,
                    center = androidx.compose.ui.geometry.Offset(pAtom.x, pAtom.y),
                    radius = pAtom.radius
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.4f),
                    center = androidx.compose.ui.geometry.Offset(pAtom.x - pAtom.radius * 0.3f, pAtom.y - pAtom.radius * 0.3f),
                    radius = pAtom.radius * 0.4f
                )
            }

            // Element symbol label (for ball-and-stick)
            if (!spaceFilling && pAtom.radius > 10f) {
                drawText(
                    text = pAtom.atom.elementSymbol,
                    offset = androidx.compose.ui.geometry.Offset(pAtom.x - 6f, pAtom.y + 4f),
                    paint = androidx.compose.ui.graphics.Paint().apply {
                        color = if (isLightColor(atomColor)) Color.Black else Color.White
                        textSize = 10f * scale
                        isFakeBoldText = true
                    }
                )
            }
        }
    }
}

data class ProjectedAtom(
    val atom: com.chemistrylab.model.Atom,
    val x: Float,
    val y: Float,
    val z: Float,
    val radius: Float
)

data class ProjectedPos(val x: Float, val y: Float, val z: Float)

fun project(pos: com.chemistrylab.model.Position3D, rotX: Float, rotY: Float): ProjectedPos {
    // Rotate around Y axis
    var x = pos.x * cos(rotY) - pos.z * sin(rotY)
    var z = pos.x * sin(rotY) + pos.z * cos(rotY)
    val y = pos.y

    // Rotate around X axis
    val y2 = y * cos(rotX) - z * sin(rotX)
    z = y * sin(rotX) + z * cos(rotX)

    return ProjectedPos(x, y2, z)
}

private fun getAtomicRadius(symbol: String): Float {
    return when (symbol) {
        "H" -> 0.31f
        "He" -> 0.28f
        "Li" -> 1.28f
        "Be" -> 0.96f
        "B" -> 0.84f
        "C" -> 0.76f
        "N" -> 0.71f
        "O" -> 0.66f
        "F" -> 0.57f
        "Ne" -> 0.58f
        "Na" -> 1.66f
        "Mg" -> 1.41f
        "Al" -> 1.21f
        "Si" -> 1.11f
        "P" -> 1.07f
        "S" -> 1.05f
        "Cl" -> 0.99f
        "Ar" -> 0.96f
        "K" -> 2.03f
        "Ca" -> 1.76f
        "Fe" -> 1.26f
        "Cu" -> 1.28f
        "Zn" -> 1.34f
        "Br" -> 1.14f
        "Ag" -> 1.44f
        "I" -> 1.33f
        "Xe" -> 1.30f
        "Au" -> 1.44f
        "Hg" -> 1.49f
        "Pb" -> 1.75f
        "U" -> 1.56f
        else -> 1.0f
    }
}

private fun isLightColor(color: Color): Boolean {
    val luminance = 0.299 * color.red + 0.587 * color.green + 0.114 * color.blue
    return luminance > 0.5f
}

@Composable
fun MoleculeInfoCard(molecule: Molecule) {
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
                Text(
                    text = molecule.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = molecule.nameBn,
                    fontSize = 16.sp,
                    color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(text = "${stringResource(R.string.molecular_formula)} ${molecule.formula}", fontSize = 14.sp)
            Text(text = "${stringResource(R.string.molecular_weight)} ${molecule.molecularWeight} g/mol", fontSize = 14.sp)
            Text(text = "${stringResource(R.string.bond_type)} ${stringResource(molecule.bondType.labelRes)}", fontSize = 14.sp)
            Text(text = "${stringResource(R.string.geometry)} ${molecule.geometry}", fontSize = 14.sp)

            Divider()

            Text(text = molecule.description, fontSize = 14.sp)
        }
    }
}