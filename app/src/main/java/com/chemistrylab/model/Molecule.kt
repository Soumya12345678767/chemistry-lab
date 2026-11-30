package com.chemistrylab.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Molecule(
    val id: String,
    val name: String,
    val nameBn: String,
    val formula: String,
    val molecularWeight: Double,
    val bondType: BondType,
    val geometry: String,
    val geometryBn: String,
    val description: String,
    val descriptionBn: String,
    val atoms: List<Atom>,
    val bonds: List<Bond>
) : Parcelable

@Parcelize
data class Atom(
    val elementSymbol: String,
    val position: Position3D,
    val color: String // Hex color
) : Parcelable

@Parcelize
data class Bond(
    val atomIndex1: Int,
    val atomIndex2: Int,
    val bondOrder: Int // 1, 2, 3
) : Parcelable

@Parcelize
data class Position3D(
    val x: Float,
    val y: Float,
    val z: Float
) : Parcelable

enum class BondType(val labelRes: Int, val labelBnRes: Int) {
    COVALENT(R.string.bond_covalent, R.string.bond_covalent_bn),
    IONIC(R.string.bond_ionic, R.string.bond_ionic_bn),
    METALLIC(R.string.bond_metallic, R.string.bond_metallic_bn),
    HYDROGEN(R.string.bond_hydrogen, R.string.bond_hydrogen_bn),
    VAN_DER_WAALS(R.string.bond_vdw, R.string.bond_vdw_bn)
}