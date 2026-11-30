package com.chemistrylab.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class FlameTestSalt(
    val id: String,
    val name: String,
    val nameBn: String,
    val formula: String,
    val metalIon: String,
    val metalIonBn: String,
    val flameColor: String, // Hex color
    val flameColorName: String,
    val flameColorNameBn: String,
    val description: String,
    val descriptionBn: String
) : Parcelable