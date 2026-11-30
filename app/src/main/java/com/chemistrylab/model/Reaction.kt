package com.chemistrylab.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Reaction(
    val id: String,
    val reactants: List<Reactant>,
    val products: List<Product>,
    val reactionType: ReactionType,
    val observation: String,
    val observationBn: String,
    val balancedEquation: String,
    val balancedEquationBn: String,
    val isReversible: Boolean,
    val heatChange: HeatChange
) : Parcelable

@Parcelize
data class Reactant(
    val chemicalId: String,
    val coefficient: Int,
    val state: Chemical.State
) : Parcelable

@Parcelize
data class Product(
    val chemicalId: String,
    val coefficient: Int,
    val state: Chemical.State
) : Parcelable

enum class ReactionType(val labelRes: Int, val labelBnRes: Int) {
    SYNTHESIS(R.string.rxn_synthesis, R.string.rxn_synthesis_bn),
    DECOMPOSITION(R.string.rxn_decomposition, R.string.rxn_decomposition_bn),
    SINGLE_DISPLACEMENT(R.string.rxn_single_displacement, R.string.rxn_single_displacement_bn),
    DOUBLE_DISPLACEMENT(R.string.rxn_double_displacement, R.string.rxn_double_displacement_bn),
    COMBUSTION(R.string.rxn_combustion, R.string.rxn_combustion_bn),
    ACID_BASE(R.string.rxn_acid_base, R.string.rxn_acid_base_bn),
    REDOX(R.string.rxn_redox, R.string.rxn_redox_bn),
    PRECIPITATION(R.string.rxn_precipitation, R.string.rxn_precipitation_bn),
    NONE(R.string.rxn_none, R.string.rxn_none_bn)
}

enum class HeatChange(val labelRes: Int, val labelBnRes: Int) {
    EXOTHERMIC(R.string.heat_exothermic, R.string.heat_exothermic_bn),
    ENDOTHERMIC(R.string.heat_endothermic, R.string.heat_endothermic_bn),
    NEUTRAL(R.string.heat_neutral, R.string.heat_neutral_bn)
}