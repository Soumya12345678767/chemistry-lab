package com.chemistrylab.data

import com.chemistrylab.model.FlameTestSalt

object FlameTestRepository {
    private val salts = listOf(
        FlameTestSalt(
            id = "li",
            name = "Lithium Chloride",
            nameBn = "লিথিয়াম ক্লোরাইড",
            formula = "LiCl",
            metalIon = "Li⁺",
            metalIonBn = "Li⁺",
            flameColor = "#CC0000",
            flameColorName = "Crimson Red",
            flameColorNameBn = "গাঢ় লাল",
            description = "Intense crimson red flame. Used in red fireworks and flares.",
            descriptionBn = "তীব্র গাঢ় লাল জ্বালা। লাল ফায়ারওয়ার্ক এবং ফ্লেয়ারে ব্যবহৃত।"
        ),
        FlameTestSalt(
            id = "na",
            name = "Sodium Chloride",
            nameBn = "সোডিয়াম ক্লোরাইড",
            formula = "NaCl",
            metalIon = "Na⁺",
            metalIonBn = "Na⁺",
            flameColor = "#FFFF00",
            flameColorName = "Intense Yellow",
            flameColorNameBn = "তীব্র হলদে",
            description = "Brilliant yellow flame. Masks other colors. Street lights (Na vapor).",
            descriptionBn = "চমকদার হলদে জ্বালা। অন্য রঙ ঢেকে দেয়। রাস্তার বাতি (Na ভাপ)।"
        ),
        FlameTestSalt(
            id = "k",
            name = "Potassium Chloride",
            nameBn = "পটাসিয়াম ক্লোরাইড",
            formula = "KCl",
            metalIon = "K⁺",
            metalIonBn = "K⁺",
            flameColor = "#8000FF",
            flameColorName = "Lilac / Pale Violet",
            flameColorNameBn = "লাইলাক / হালকা বেগুনি",
            description = "Pale lilac flame. View through cobalt glass to filter Na yellow.",
            descriptionBn = "হালকা লাইলাক জ্বালা। কোবাল্ট গ্লাস দিয়ে দেখলে Na-এর হলদে রঙ ফিল্টার হয়।"
        ),
        FlameTestSalt(
            id = "ca",
            name = "Calcium Chloride",
            nameBn = "ক্যালসিয়াম ক্লোরাইড",
            formula = "CaCl₂",
            metalIon = "Ca²⁺",
            metalIonBn = "Ca²⁺",
            flameColor = "#FF8000",
            flameColorName = "Brick Red / Orange-Red",
            flameColorNameBn = "ইটের লাল / কমলা-লাল",
            description = "Brick red to orange-red flame. Used in orange fireworks.",
            descriptionBn = "ইটের লাল থেকে কমলা-লাল জ্বালা। কমলা ফায়ারওয়ার্কে ব্যবহৃত।"
        ),
        FlameTestSalt(
            id = "sr",
            name = "Strontium Chloride",
            nameBn = "স্ট্রনশিয়াম ক্লোরাইড",
            formula = "SrCl₂",
            metalIon = "Sr²⁺",
            metalIonBn = "Sr²⁺",
            flameColor = "#FF0000",
            flameColorName = "Bright Red",
            flameColorNameBn = "উজ্জ্বল লাল",
            description = "Intense red flame. Red fireworks, flares, CRT displays.",
            descriptionBn = "তীব্র লাল জ্বালা। লাল ফায়ারওয়ার্ক, ফ্লেয়ার, CRT ডিসপ্লে।"
        ),
        FlameTestSalt(
            id = "ba",
            name = "Barium Chloride",
            nameBn = "বেরিয়াম ক্লোরাইড",
            formula = "BaCl₂",
            metalIon = "Ba²⁺",
            metalIonBn = "Ba²⁺",
            flameColor = "#98FF98",
            flameColorName = "Pale Green",
            flameColorNameBn = "হালকা সবুজ",
            description = "Pale green flame. Green fireworks, rat poison (historical).",
            descriptionBn = "হালকা সবুজ জ্বালা। সবুজ ফায়ারওয়ার্ক, ইন্দুর মারার বিষ (ঐতিহাসিক)।"
        ),
        FlameTestSalt(
            id = "cu",
            name = "Copper(II) Chloride",
            nameBn = "কপার(II) ক্লোরাইড",
            formula = "CuCl₂",
            metalIon = "Cu²⁺",
            metalIonBn = "Cu²⁺",
            flameColor = "#00FF7F",
            flameColorName = "Blue-Green / Turquoise",
            flameColorNameBn = "নীল-সবুজ / ফিরোজা",
            description = "Blue-green flame. Green fireworks, copper compound identification.",
            descriptionBn = "নীল-সবুজ জ্বালা। সবুজ ফায়ারওয়ার্ক, কপার যৌগ চিনতে।"
        ),
        FlameTestSalt(
            id = "fe",
            name = "Iron(III) Chloride",
            nameBn = "আয়রন(III) ক্লোরাইড",
            formula = "FeCl₃",
            metalIon = "Fe³⁺",
            metalIonBn = "Fe³⁺",
            flameColor = "#FFD700",
            flameColorName = "Gold / Yellow-Orange",
            flameColorNameBn = "সোনালি / হলদে-কমলা",
            description = "Gold-colored flame with orange sparks. Sparkler effects.",
            descriptionBn = "সোনালি রঙের জ্বালা কমলা চিঙ্ঘি সহ। স্পার্কলার ইফেক্ট।"
        )
    )

    fun getAllSalts(): List<FlameTestSalt> = salts

    fun getSaltById(id: String): FlameTestSalt? = salts.find { it.id == id }
}