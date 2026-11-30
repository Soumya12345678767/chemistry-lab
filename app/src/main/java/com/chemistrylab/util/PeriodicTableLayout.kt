package com.chemistrylab.util

import com.chemistrylab.model.Element

/**
 * Helper to calculate positions for elements in the periodic table grid.
 * Standard 18-group, 7-period layout with lanthanides/actinides separated.
 */
object PeriodicTableLayout {

    data class Position(
        val row: Int,      // 0-8 (0=period 1, 8=actinides row)
        val col: Int,      // 0-17 (groups 1-18)
        val isPlaceholder: Boolean = false
    )

    private const val LANTHANIDE_START = 57
    private const val LANTHANIDE_END = 71
    private const val ACTINIDE_START = 89
    private const val ACTINIDE_END = 103

    fun getPosition(element: Element): Position {
        val period = element.period
        val group = element.group

        // Lanthanides (period 6, groups 3-16 shown separately)
        if (element.atomicNumber in LANTHANIDE_START..LANTHANIDE_END) {
            return Position(
                row = 8, // Separate row below main table
                col = (element.atomicNumber - LANTHANIDE_START) + 3, // Start at group 3
                isPlaceholder = false
            )
        }

        // Actinides (period 7, groups 3-16 shown separately)
        if (element.atomicNumber in ACTINIDE_START..ACTINIDE_END) {
            return Position(
                row = 9, // Separate row below lanthanides
                col = (element.atomicNumber - ACTINIDE_START) + 3, // Start at group 3
                isPlaceholder = false
            )
        }

        // Main table: periods 1-7 map to rows 0-6, groups 1-18 map to cols 0-17
        // Period 1: H(1,1) He(1,18)
        // Period 2-3: Li-Be (groups 1-2), B-Ne (groups 13-18)
        // Period 4-5: K-Ca (1-2), Sc-Zn (3-12), Ga-Kr (13-18)
        // Period 6: Cs-Ba (1-2), La-Lu (lanthanides separate), Hf-Hg (3-12), Tl-Rn (13-18)
        // Period 7: Fr-Ra (1-2), Ac-Lr (actinides separate), Rf-Cn (3-12), Nh-Og (13-18)

        val row = period - 1
        val col = group - 1

        return Position(row = row, col = col)
    }

    /** Returns the display row for the main table (0-7, where 7 is the lanthanide/actinide separator) */
    fun getDisplayRow(element: Element): Int {
        val pos = getPosition(element)
        return when {
            pos.row <= 6 -> pos.row // Periods 1-7
            pos.row == 8 -> 8 // Lanthanides
            pos.row == 9 -> 9 // Actinides
            else -> pos.row
        }
    }

    /** Check if a grid position should show a placeholder for lanthanide/actinide gap */
    fun isPlaceholder(period: Int, group: Int): Boolean {
        // Period 6, group 3: show La-Lu placeholder
        // Period 7, group 3: show Ac-Lr placeholder
        return (period == 6 || period == 7) && group == 3
    }

    /** Get the element that goes in a specific grid position */
    fun getElementAt(period: Int, group: Int, elements: List<Element>): Element? {
        return elements.find { it.period == period && it.group == group }
    }

    /** Total rows in display including separator and f-block rows */
    const val TOTAL_DISPLAY_ROWS = 10 // 0-6 main, 7 separator, 8 lanthanides, 9 actinides

    /** Columns in display (18 groups) */
    const val TOTAL_COLS = 18
}