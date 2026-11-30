package com.chemistrylab.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Chemical(
    val id: String,
    val name: String,
    val nameBn: String,
    val formula: String,
    val state: State,
    val color: String, // Hex color
    val description: String,
    val descriptionBn: String,
    val hazard: String,
    val hazardBn: String
) : Parcelable

enum class State(val labelRes: Int, val labelBnRes: Int) {
    SOLID(R.string.state_solid, R.string.state_solid_bn),
    LIQUID(R.string.state_liquid, R.string.state_liquid_bn),
    GAS(R.string.state_gas, R.string.state_gas_bn),
    AQUEOUS(R.string.state_aqueous, R.string.state_aqueous_bn)
}