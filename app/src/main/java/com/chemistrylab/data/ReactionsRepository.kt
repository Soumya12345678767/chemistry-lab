package com.chemistrylab.data

import com.chemistrylab.model.Chemical
import com.chemistrylab.model.HeatChange
import com.chemistrylab.model.Reaction
import com.chemistrylab.model.ReactionType
import com.chemistrylab.model.Reactant
import com.chemistrylab.model.Product

object ReactionsRepository {
    private val reactions = listOf(
        Reaction(
            id = "hcl_naoh",
            reactants = listOf(
                Reactant("hcl", 1, Chemical.State.AQUEOUS),
                Reactant("naoh", 1, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("nacl", 1, Chemical.State.AQUEOUS),
                Product("h2o", 1, Chemical.State.LIQUID)
            ),
            reactionType = ReactionType.ACID_BASE,
            observation = "Colorless solution, temperature rises",
            observationBn = "বর্ণহীন দ্রবণ, তাপমাত্রা বৃদ্ধি পায়",
            balancedEquation = "HCl(aq) + NaOH(aq) → NaCl(aq) + H₂O(l)",
            balancedEquationBn = "HCl(aq) + NaOH(aq) → NaCl(aq) + H₂O(l)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "h2so4_naoh",
            reactants = listOf(
                Reactant("h2so4", 1, Chemical.State.AQUEOUS),
                Reactant("naoh", 2, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("na2so4", 1, Chemical.State.AQUEOUS),
                Product("h2o", 2, Chemical.State.LIQUID)
            ),
            reactionType = ReactionType.ACID_BASE,
            observation = "Colorless solution, strong exothermic",
            observationBn = "বর্ণহীন দ্রবণ, তীব্র এক্সোথার্মিক",
            balancedEquation = "H₂SO₄(aq) + 2NaOH(aq) → Na₂SO₄(aq) + 2H₂O(l)",
            balancedEquationBn = "H₂SO₄(aq) + 2NaOH(aq) → Na₂SO₄(aq) + 2H₂O(l)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "mg_hcl",
            reactants = listOf(
                Reactant("mg", 1, Chemical.State.SOLID),
                Reactant("hcl", 2, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("mgcl2", 1, Chemical.State.AQUEOUS),
                Product("h2", 1, Chemical.State.GAS)
            ),
            reactionType = ReactionType.SINGLE_DISPLACEMENT,
            observation = "Bubbles of hydrogen gas, magnesium dissolves",
            observationBn = "হাইড্রোজেন গ্যাসের বুদবুদ, ম্যাগনেসিয়াম দ্রবীভূত হয়",
            balancedEquation = "Mg(s) + 2HCl(aq) → MgCl₂(aq) + H₂(g)",
            balancedEquationBn = "Mg(s) + 2HCl(aq) → MgCl₂(aq) + H₂(g)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "zn_hcl",
            reactants = listOf(
                Reactant("zn", 1, Chemical.State.SOLID),
                Reactant("hcl", 2, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("zncl2", 1, Chemical.State.AQUEOUS),
                Product("h2", 1, Chemical.State.GAS)
            ),
            reactionType = ReactionType.SINGLE_DISPLACEMENT,
            observation = "Bubbles of hydrogen gas, slower than Mg",
            observationBn = "হাইড্রোজেন গ্যাসের বুদবুদ, Mg-এর চেয়ে ধীর",
            balancedEquation = "Zn(s) + 2HCl(aq) → ZnCl₂(aq) + H₂(g)",
            balancedEquationBn = "Zn(s) + 2HCl(aq) → ZnCl₂(aq) + H₂(g)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "cu_agno3",
            reactants = listOf(
                Reactant("cu", 1, Chemical.State.SOLID),
                Reactant("agno3", 2, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("cu_no3_2", 1, Chemical.State.AQUEOUS),
                Product("ag", 2, Chemical.State.SOLID)
            ),
            reactionType = ReactionType.SINGLE_DISPLACEMENT,
            observation = "Silver crystals form, solution turns blue",
            observationBn = "সিলভার ক্রিস্টাল গঠন হয়, দ্রবণ নীল হয়",
            balancedEquation = "Cu(s) + 2AgNO₃(aq) → Cu(NO₃)₂(aq) + 2Ag(s)",
            balancedEquationBn = "Cu(s) + 2AgNO₃(aq) → Cu(NO₃)₂(aq) + 2Ag(s)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "fe_cuso4",
            reactants = listOf(
                Reactant("fe", 1, Chemical.State.SOLID),
                Reactant("cu_so4", 1, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("fe_so4", 1, Chemical.State.AQUEOUS),
                Product("cu", 1, Chemical.State.SOLID)
            ),
            reactionType = ReactionType.SINGLE_DISPLACEMENT,
            observation = "Reddish copper deposits, solution turns green",
            observationBn = "লালারঙের কপার জমা হয়, দ্রবণ সবুজ হয়",
            balancedEquation = "Fe(s) + CuSO₄(aq) → FeSO₄(aq) + Cu(s)",
            balancedEquationBn = "Fe(s) + CuSO₄(aq) → FeSO₄(aq) + Cu(s)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "nacl_agno3",
            reactants = listOf(
                Reactant("nacl", 1, Chemical.State.AQUEOUS),
                Reactant("agno3", 1, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("agcl", 1, Chemical.State.SOLID),
                Product("nano3", 1, Chemical.State.AQUEOUS)
            ),
            reactionType = ReactionType.DOUBLE_DISPLACEMENT,
            observation = "White precipitate (AgCl) forms immediately",
            observationBn = "সাদা অবক্ষেপণ (AgCl) তৎক্ষণে গঠিত হয়",
            balancedEquation = "NaCl(aq) + AgNO₃(aq) → AgCl(s) + NaNO₃(aq)",
            balancedEquationBn = "NaCl(aq) + AgNO₃(aq) → AgCl(s) + NaNO₃(aq)",
            isReversible = false,
            heatChange = HeatChange.NEUTRAL
        ),
        Reaction(
            id = "nabr_agno3",
            reactants = listOf(
                Reactant("nabr", 1, Chemical.State.AQUEOUS),
                Reactant("agno3", 1, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("agbr", 1, Chemical.State.SOLID),
                Product("nano3", 1, Chemical.State.AQUEOUS)
            ),
            reactionType = ReactionType.DOUBLE_DISPLACEMENT,
            observation = "Pale yellow precipitate (AgBr) forms",
            observationBn = "হলদে পিতাল অবক্ষেপণ (AgBr) গঠিত হয়",
            balancedEquation = "NaBr(aq) + AgNO₃(aq) → AgBr(s) + NaNO₃(aq)",
            balancedEquationBn = "NaBr(aq) + AgNO₃(aq) → AgBr(s) + NaNO₃(aq)",
            isReversible = false,
            heatChange = HeatChange.NEUTRAL
        ),
        Reaction(
            id = "ki_agno3",
            reactants = listOf(
                Reactant("ki", 1, Chemical.State.AQUEOUS),
                Reactant("agno3", 1, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("agi", 1, Chemical.State.SOLID),
                Product("kno3", 1, Chemical.State.AQUEOUS)
            ),
            reactionType = ReactionType.DOUBLE_DISPLACEMENT,
            observation = "Yellow precipitate (AgI) forms",
            observationBn = "হলদে অবক্ষেপণ (AgI) গঠিত হয়",
            balancedEquation = "KI(aq) + AgNO₃(aq) → AgI(s) + KNO₃(aq)",
            balancedEquationBn = "KI(aq) + AgNO₃(aq) → AgI(s) + KNO₃(aq)",
            isReversible = false,
            heatChange = HeatChange.NEUTRAL
        ),
        Reaction(
            id = "na2co3_hcl",
            reactants = listOf(
                Reactant("na2co3", 1, Chemical.State.AQUEOUS),
                Reactant("hcl", 2, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("nacl", 2, Chemical.State.AQUEOUS),
                Product("h2o", 1, Chemical.State.LIQUID),
                Product("co2", 1, Chemical.State.GAS)
            ),
            reactionType = ReactionType.ACID_BASE,
            observation = "Vigorous bubbling (CO₂ gas), colorless solution",
            observationBn = "তীব্র বুদবুদ (CO₂ গ্যাস), বর্ণহীন দ্রবণ",
            balancedEquation = "Na₂CO₃(aq) + 2HCl(aq) → 2NaCl(aq) + H₂O(l) + CO₂(g)",
            balancedEquationBn = "Na₂CO₃(aq) + 2HCl(aq) → 2NaCl(aq) + H₂O(l) + CO₂(g)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "caco3_hcl",
            reactants = listOf(
                Reactant("caco3", 1, Chemical.State.SOLID),
                Reactant("hcl", 2, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("cacl2", 1, Chemical.State.AQUEOUS),
                Product("h2o", 1, Chemical.State.LIQUID),
                Product("co2", 1, Chemical.State.GAS)
            ),
            reactionType = ReactionType.ACID_BASE,
            observation = "Bubbling on solid surface (CO₂), solid dissolves",
            observationBn = "কঠোর পৃষ্ঠে বুদবুদ (CO₂), কঠোর দ্রবীভূত হয়",
            balancedEquation = "CaCO₃(s) + 2HCl(aq) → CaCl₂(aq) + H₂O(l) + CO₂(g)",
            balancedEquationBn = "CaCO₃(s) + 2HCl(aq) → CaCl₂(aq) + H₂O(l) + CO₂(g)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "h2o2_mno2",
            reactants = listOf(
                Reactant("h2o2", 2, Chemical.State.AQUEOUS),
                Reactant("mno2", 1, Chemical.State.SOLID)
            ),
            products = listOf(
                Product("h2o", 2, Chemical.State.LIQUID),
                Product("o2", 1, Chemical.State.GAS),
                Product("mno2", 1, Chemical.State.SOLID)
            ),
            reactionType = ReactionType.DECOMPOSITION,
            observation = "Rapid bubbling (O₂), MnO₂ unchanged (catalyst)",
            observationBn = "দ্রুত বুদবুদ (O₂), MnO₂ অপরিবর্তিত (ক্যাটালিস্ট)",
            balancedEquation = "2H₂O₂(aq) --MnO₂--> 2H₂O(l) + O₂(g)",
            balancedEquationBn = "2H₂O₂(aq) --MnO₂--> 2H₂O(l) + O₂(g)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "nh4cl_naoh",
            reactants = listOf(
                Reactant("nh4cl", 1, Chemical.State.AQUEOUS),
                Reactant("naoh", 1, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("nacl", 1, Chemical.State.AQUEOUS),
                Product("h2o", 1, Chemical.State.LIQUID),
                Product("nh3", 1, Chemical.State.GAS)
            ),
            reactionType = ReactionType.ACID_BASE,
            observation = "Ammonia gas smell (pungent), colorless",
            observationBn = "আমোনিয়া গ্যাসের গন্ধ (তীব্র), বর্ণহীন",
            balancedEquation = "NH₄Cl(aq) + NaOH(aq) → NaCl(aq) + H₂O(l) + NH₃(g)",
            balancedEquationBn = "NH₄Cl(aq) + NaOH(aq) → NaCl(aq) + H₂O(l) + NH₃(g)",
            isReversible = false,
            heatChange = HeatChange.ENDOTHERMIC
        ),
        Reaction(
            id = "bacl2_na2so4",
            reactants = listOf(
                Reactant("bacl2", 1, Chemical.State.AQUEOUS),
                Reactant("na2so4", 1, Chemical.State.AQUEOUS)
            ),
            products = listOf(
                Product("baso4", 1, Chemical.State.SOLID),
                Product("nacl", 2, Chemical.State.AQUEOUS)
            ),
            reactionType = ReactionType.PRECIPITATION,
            observation = "White precipitate (BaSO₄) - sulfate test",
            observationBn = "সাদা অবক্ষেপণ (BaSO₄) - সালফেট পরীক্ষা",
            balancedEquation = "BaCl₂(aq) + Na₂SO₄(aq) → BaSO₄(s) + 2NaCl(aq)",
            balancedEquationBn = "BaCl₂(aq) + Na₂SO₄(aq) → BaSO₄(s) + 2NaCl(aq)",
            isReversible = false,
            heatChange = HeatChange.NEUTRAL
        ),
        Reaction(
            id = "ch4_o2",
            reactants = listOf(
                Reactant("ch4", 1, Chemical.State.GAS),
                Reactant("o2", 2, Chemical.State.GAS)
            ),
            products = listOf(
                Product("co2", 1, Chemical.State.GAS),
                Product("h2o", 2, Chemical.State.GAS)
            ),
            reactionType = ReactionType.COMBUSTION,
            observation = "Blue flame, heat and light produced",
            observationBn = "নীল জ্বালা, তাপ ও আলো উৎপন্ন হয়",
            balancedEquation = "CH₄(g) + 2O₂(g) → CO₂(g) + 2H₂O(g)",
            balancedEquationBn = "CH₄(g) + 2O₂(g) → CO₂(g) + 2H₂O(g)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "c2h5oh_o2",
            reactants = listOf(
                Reactant("c2h5oh", 1, Chemical.State.LIQUID),
                Reactant("o2", 3, Chemical.State.GAS)
            ),
            products = listOf(
                Product("co2", 2, Chemical.State.GAS),
                Product("h2o", 3, Chemical.State.LIQUID)
            ),
            reactionType = ReactionType.COMBUSTION,
            observation = "Blue flame, burns cleanly",
            observationBn = "নীল জ্বালা, স্বচ্ছভাবে জ্বলে",
            balancedEquation = "C₂H₅OH(l) + 3O₂(g) → 2CO₂(g) + 3H₂O(l)",
            balancedEquationBn = "C₂H₅OH(l) + 3O₂(g) → 2CO₂(g) + 3H₂O(l)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        ),
        Reaction(
            id = "fe_s",
            reactants = listOf(
                Reactant("fe", 1, Chemical.State.SOLID),
                Reactant("s", 1, Chemical.State.SOLID)
            ),
            products = listOf(
                Product("fes", 1, Chemical.State.SOLID)
            ),
            reactionType = ReactionType.SYNTHESIS,
            observation = "Glows red, forms black FeS",
            observationBn = "লাল জ্বালা দিয়ে, কালো FeS গঠন হয়",
            balancedEquation = "Fe(s) + S(s) → FeS(s)",
            balancedEquationBn = "Fe(s) + S(s) → FeS(s)",
            isReversible = false,
            heatChange = HeatChange.EXOTHERMIC
        )
    )

    fun getAllReactions(): List<Reaction> = reactions

    fun getReaction(reactant1Id: String, reactant2Id: String): Reaction? {
        return reactions.find { reaction ->
            val reactantIds = reaction.reactants.map { it.chemicalId }.toSet()
            reactantIds.contains(reactant1Id) && reactantIds.contains(reactant2Id)
        }
    }

    fun getReactionsByType(type: ReactionType): List<Reaction> = reactions.filter { it.reactionType == type }
}