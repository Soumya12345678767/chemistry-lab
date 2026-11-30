package com.chemistrylab.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Element(
    val atomicNumber: Int,
    val symbol: String,
    val name: String,
    val nameBn: String,
    val atomicMass: Double,
    val category: ElementCategory,
    val period: Int,
    val group: Int,
    val block: String,
    val electronConfiguration: String,
    val electronConfigurationShort: String,
    val electronegativity: Double?,
    val density: Double?,
    val meltingPoint: Double?, // Kelvin
    val boilingPoint: Double?, // Kelvin
    val oxidationStates: List<Int>,
    val discoveredBy: String,
    val discoveryYear: Int,
    val phaseAtSTP: String,
    val uses: List<String>,
    val usesBn: List<String>,
    val description: String,
    val descriptionBn: String
) : Parcelable

enum class ElementCategory(val colorRes: Int, val labelRes: Int) {
    ALKALI_METAL(R.color.alkali_metal, R.string.cat_alkali_metal),
    ALKALINE_EARTH(R.color.alkaline_earth, R.string.cat_alkaline_earth),
    TRANSITION_METAL(R.color.transition_metal, R.string.cat_transition_metal),
    POST_TRANSITION(R.color.post_transition, R.string.cat_post_transition),
    METALLOID(R.color.metalloid, R.string.cat_metalloid),
    NONMETAL(R.color.nonmetal, R.string.cat_nonmetal),
    HALOGEN(R.color.halogen, R.string.cat_halogen),
    NOBLE_GAS(R.color.noble_gas, R.string.cat_noble_gas),
    LANTHANIDE(R.color.lanthanide, R.string.cat_lanthanide),
    ACTINIDE(R.color.actinide, R.string.cat_actinide),
    UNKNOWN(R.color.md_sys_color_surface_variant, R.string.cat_unknown)
}