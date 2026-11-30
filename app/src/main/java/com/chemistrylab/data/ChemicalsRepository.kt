package com.chemistrylab.data

import com.chemistrylab.model.Chemical
import com.chemistrylab.model.Chemical.State

object ChemicalsRepository {
    private val chemicals = listOf(
        Chemical(
            id = "hcl",
            name = "Hydrochloric Acid",
            nameBn = "হাইড্রোক্লোরিক অ্যাসিড",
            formula = "HCl",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Strong acid, corrosive, pungent smell",
            descriptionBn = "শক্তিশালী অম্ল, জাংগালে দেবা, তীব্র গন্ধ",
            hazard = "Corrosive",
            hazardBn = "জাংগালে দেবা"
        ),
        Chemical(
            id = "naoh",
            name = "Sodium Hydroxide",
            nameBn = "সোডিয়াম হাইড্রোক্সাইড",
            formula = "NaOH",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Strong base, caustic, slippery feel",
            descriptionBn = "শক্তিশালী ক্ষার, জুলন্ত, ছুলকা অনুভূতি",
            hazard = "Caustic",
            hazardBn = "জুলন্ত"
        ),
        Chemical(
            id = "h2so4",
            name = "Sulfuric Acid",
            nameBn = "সালফিউরিক অ্যাসিড",
            formula = "H₂SO₄",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Strong acid, dehydrating agent",
            descriptionBn = "শক্তিশালী অম্ল, ডিহাইড্রেটিং এজেন্ট",
            hazard = "Corrosive",
            hazardBn = "জাংগালে দেবা"
        ),
        Chemical(
            id = "koh",
            name = "Potassium Hydroxide",
            nameBn = "পটাসিয়াম হাইড্রোক্সাইড",
            formula = "KOH",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Strong base, used in soap making",
            descriptionBn = "শক্তিশালী ক্ষার, সাবান তৈরিতে ব্যবহৃত",
            hazard = "Caustic",
            hazardBn = "জুলন্ত"
        ),
        Chemical(
            id = "nacl",
            name = "Sodium Chloride",
            nameBn = "সোডিয়াম ক্লোরাইড",
            formula = "NaCl",
            state = State.SOLID,
            color = "#FFFFFF",
            description = "Table salt, neutral salt",
            descriptionBn = "টেবিল সল্ট, উদাসীন লবণ",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "caco3",
            name = "Calcium Carbonate",
            nameBn = "ক্যালসিয়াম কার্বোনেট",
            formula = "CaCO₃",
            state = State.SOLID,
            color = "#FFFFFF",
            description = "Limestone, chalk, antacid",
            descriptionBn = "চুনাপাথর, চক, এন্টাসিড",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "mg",
            name = "Magnesium",
            nameBn = "ম্যাগনেসিয়াম",
            formula = "Mg",
            state = State.SOLID,
            color = "#C0C0C0",
            description = "Light metal, burns brightly",
            descriptionBn = "হালকা ধাতু, উজ্জ্বলে জ্বলে",
            hazard = "Flammable",
            hazardBn = "জ্বলনশীল"
        ),
        Chemical(
            id = "zn",
            name = "Zinc",
            nameBn = "জিংক",
            formula = "Zn",
            state = State.SOLID,
            color = "#7D7D7D",
            description = "Bluish-white metal",
            descriptionBn = "নীলারঙের সাদা ধাতু",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "cu",
            name = "Copper",
            nameBn = "কপার",
            formula = "Cu",
            state = State.SOLID,
            color = "#B87333",
            description = "Reddish metal, good conductor",
            descriptionBn = "লালারঙের ধাতু, ভালো চালক",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "fe",
            name = "Iron",
            nameBn = "আয়রন",
            formula = "Fe",
            state = State.SOLID,
            color = "#E8E8E8",
            description = "Gray metal, rusts in air",
            descriptionBn = "ধূসর ধাতু, বাতাসে মরচে যায়",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "agno3",
            name = "Silver Nitrate",
            nameBn = "সিলভার নাইট্রেট",
            formula = "AgNO₃",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Forms white precipitate with chloride",
            descriptionBn = "ক্লোরাইডের সাথে সাদা অবক্ষেপণ তৈরি করে",
            hazard = "Corrosive",
            hazardBn = "জাংগালে দেবা"
        ),
        Chemical(
            id = "nabr",
            name = "Sodium Bromide",
            nameBn = "সোডিয়াম ব্রোমাইড",
            formula = "NaBr",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Source of bromide ions",
            descriptionBn = "ব্রোমাইড আয়নের উৎস",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "ki",
            name = "Potassium Iodide",
            nameBn = "পটাসিয়াম আয়োডাইড",
            formula = "KI",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Source of iodide ions",
            descriptionBn = "আয়োডাইড আয়নের উৎস",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "h2o2",
            name = "Hydrogen Peroxide",
            nameBn = "হাইড্রোজেন পারা঑ক্সাইড",
            formula = "H₂O₂",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Oxidizer, decomposes to water and oxygen",
            descriptionBn = "অক্সিডাইজার, জল ও অক্সিজেনে বিঘটিত হয়",
            hazard = "Oxidizer",
            hazardBn = "অক্সিডাইজার"
        ),
        Chemical(
            id = "mnO2",
            name = "Manganese Dioxide",
            nameBn = "ম্যাঙ্গানিজ ডাইঅক্সাইড",
            formula = "MnO₂",
            state = State.SOLID,
            color = "#2D2D2D",
            description = "Catalyst for H₂O₂ decomposition",
            descriptionBn = "H₂O₂ বিঘটনের ক্যাটালিস্ট",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "nh4cl",
            name = "Ammonium Chloride",
            nameBn = "আমোনিয়াম ক্লোরাইড",
            formula = "NH₄Cl",
            state = State.SOLID,
            color = "#FFFFFF",
            description = "White crystalline, sublimes on heating",
            descriptionBn = "সাদা ক্রিস্টলিন, তাপে উখ 루이স",
            hazard = "Low",
            hazardBn = "কম"
        ),
        Chemical(
            id = "na2co3",
            name = "Sodium Carbonate",
            nameBn = "সোডিয়াম কার্বোনেট",
            formula = "Na₂CO₃",
            state = State.SOLID,
            color = "#FFFFFF",
            description = "Washing soda, basic salt",
            descriptionBn = "ওয়াশিং সোডা, ক্ষারীয় লবণ",
            hazard = "Irritant",
            hazardBn = "উদ্দীপক"
        ),
        Chemical(
            id = "cacl2",
            name = "Calcium Chloride",
            nameBn = "ক্যালসিয়াম ক্লোরাইড",
            formula = "CaCl₂",
            state = State.SOLID,
            color = "#FFFFFF",
            description = "Hygroscopic, drying agent",
            descriptionBn = "হাইগ্রোস্কোপিক, শুষ্ক एজেন্ট",
            hazard = "Irritant",
            hazardBn = "উদ্দীপক"
        ),
        Chemical(
            id = "bacl2",
            name = "Barium Chloride",
            nameBn = "বেরিয়াম ক্লোরাইড",
            formula = "BaCl₂",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Toxic, sulfate test reagent",
            descriptionBn = "বিষাক্ত, সালফেট পরীক্ষার রিয়াজেন্ট",
            hazard = "Toxic",
            hazardBn = "বিষাক্ত"
        ),
        Chemical(
            id = "h2s",
            name = "Hydrogen Sulfide",
            nameBn = "হাইড্রোজেন সালফাইড",
            formula = "H₂S",
            state = State.GAS,
            color = "#FFFFFF",
            description = "Rotten egg smell, toxic gas",
            descriptionBn = "সড়া ডিমের গন্ধ, বিষাক্ত গ্যাস",
            hazard = "Toxic",
            hazardBn = "বিষাক্ত"
        ),
        Chemical(
            id = "so2",
            name = "Sulfur Dioxide",
            nameBn = "সালফার ডাইঅক্সাইড",
            formula = "SO₂",
            state = State.GAS,
            color = "#FFFFFF",
            description = "Choking gas, acid rain precursor",
            descriptionBn = "दम ঘুটানো গ্যাস, অম্ল বৃষ্টির পূর্বursor",
            hazard = "Toxic",
            hazardBn = "বিষাক্ত"
        ),
        Chemical(
            id = "ch4",
            name = "Methane",
            nameBn = "মিথেন",
            formula = "CH₄",
            state = State.GAS,
            color = "#FFFFFF",
            description = "Natural gas, flammable",
            descriptionBn = "প্রাকৃতিক গ্যাস, জ্বলনশীল",
            hazard = "Flammable",
            hazardBn = "জ্বলনশীল"
        ),
        Chemical(
            id = "c2h5oh",
            name = "Ethanol",
            nameBn = "ইথানল",
            formula = "C₂H₅OH",
            state = State.LIQUID,
            color = "#FFFFFF",
            description = "Alcohol, flammable, solvent",
            descriptionBn = "অ্যালকোহল, জ্বলনশীল, সমাধানকারী",
            hazard = "Flammable",
            hazardBn = "জ্বলনশীল"
        ),
        Chemical(
            id = "ch3cooh",
            name = "Acetic Acid",
            nameBn = "এসিটিক অ্যাসিড",
            formula = "CH₃COOH",
            state = State.AQUEOUS,
            color = "#FFFFFF",
            description = "Vinegar acid, weak acid",
            descriptionBn = "সিরকা অম্ল, দুর্বল অম্ল",
            hazard = "Corrosive",
            hazardBn = "জাংগালে দেবা"
        )
    )

    fun getAllChemicals(): List<Chemical> = chemicals

    fun getChemicalById(id: String): Chemical? = chemicals.find { it.id == id }
}