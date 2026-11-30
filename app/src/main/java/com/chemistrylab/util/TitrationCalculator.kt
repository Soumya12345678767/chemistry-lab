package com.chemistrylab.util

/**
 * Calculates pH during titration of strong acid (HCl) with strong base (NaOH).
 *
 * Reaction: HCl + NaOH → NaCl + H₂O
 *
 * Initial: 25.0 mL of 0.1 M HCl
 * Titrant: 0.1 M NaOH
 *
 * Equivalence point: 25.0 mL NaOH added
 * At equivalence: pH = 7.0 (neutral salt solution)
 */
object TitrationCalculator {

    // Constants
    private const val INITIAL_HCL_VOLUME = 25.0 // mL
    private const val INITIAL_HCL_CONC = 0.1 // M
    private const val NAOH_CONC = 0.1 // M
    private const val DROP_VOLUME = 0.05 // mL per drop (standard burette drop)
    private const val KW = 1e-14 // Water autoionization at 25°C

    data class TitrationState(
        val naohVolume: Double,     // mL of NaOH added
        val ph: Double,             // Current pH
        val hPlusConc: Double,      // [H⁺] concentration
        val ohConc: Double,         // [OH⁻] concentration
        val isBeforeEquivalence: Boolean,
        val isAtEquivalence: Boolean,
        val isAfterEquivalence: Boolean,
        val dropCount: Int
    )

    /** Calculate the titration state after adding a given volume of NaOH */
    fun calculateState(naohVolumeMl: Double): TitrationState {
        val totalVolume = INITIAL_HCL_VOLUME + naohVolumeMl
        val initialMolesHCl = INITIAL_HCL_VOLUME * INITIAL_HCL_CONC / 1000.0 // mol
        val molesNaOHAdded = naohVolumeMl * NAOH_CONC / 1000.0 // mol

        val (hPlus, oh, isBefore, isAt, isAfter) = when {
            molesNaOHAdded < initialMolesHCl -> {
                // Before equivalence: excess H⁺
                val excessH = initialMolesHCl - molesNaOHAdded
                val hConc = excessH / (totalVolume / 1000.0)
                val ohConc = KW / hConc
                hConc to ohConc to true to false to false
            }
            kotlin.math.abs(molesNaOHAdded - initialMolesHCl) < 1e-10 -> {
                // At equivalence point
                1e-7 to 1e-7 to false to true to false
            }
            else -> {
                // After equivalence: excess OH⁻
                val excessOH = molesNaOHAdded - initialMolesHCl
                val ohConc = excessOH / (totalVolume / 1000.0)
                val hConc = KW / ohConc
                hConc to ohConc to false to false to true
            }
        }

        val ph = -kotlin.math.log10(hPlus)
        val dropCount = (naohVolumeMl / DROP_VOLUME).roundToInt()

        return TitrationState(
            naohVolume = naohVolumeMl,
            ph = ph,
            hPlusConc = hPlus,
            ohConc = oh,
            isBeforeEquivalence = isBefore,
            isAtEquivalence = isAt,
            isAfterEquivalence = isAfter,
            dropCount = dropCount
        )
    }

    /** Add one drop (0.05 mL) to current volume */
    fun addDrop(currentVolume: Double): Double = currentVolume + DROP_VOLUME

    /** Add multiple drops */
    fun addDrops(currentVolume: Double, count: Int): Double = currentVolume + DROP_VOLUME * count

    /** Get the equivalence point volume */
    const val EQUIVALENCE_VOLUME = INITIAL_HCL_VOLUME // 25.0 mL

    /** Check if indicator (phenolphthalein) should be pink (pH > 8.2) */
    fun isPink(ph: Double): Boolean = ph > 8.2

    /** Get color for given pH (for phenolphthalein) */
    fun getIndicatorColor(ph: Double): Int {
        return if (ph < 8.2) 0xFFFFFFFF.toInt() // Colorless
        else if (ph < 9.0) 0xFFFFB6C1.toInt()   // Very pale pink
        else if (ph < 10.0) 0xFFFF69B4.toInt()  // Pink
        else 0xFFFF1493.toInt()                  // Deep pink
    }

    /** Generate pH curve data points for graphing */
    fun generateCurvePoints(): List<Pair<Double, Double>> {
        val points = mutableListOf<Pair<Double, Double>>()
        // Before equivalence - more points near equivalence
        var v = 0.0
        while (v < EQUIVALENCE_VOLUME) {
            val state = calculateState(v)
            points.add(state.naohVolume to state.ph)
            if (v < 20.0) v += 1.0
            else if (v < 24.0) v += 0.5
            else v += 0.1
        }
        // At equivalence
        points.add(EQUIVALENCE_VOLUME to 7.0)
        // After equivalence
        v = EQUIVALENCE_VOLUME + 0.1
        while (v <= 50.0) {
            val state = calculateState(v)
            points.add(state.naohVolume to state.ph)
            if (v < 26.0) v += 0.1
            else if (v < 30.0) v += 0.5
            else v += 1.0
        }
        return points
    }
}