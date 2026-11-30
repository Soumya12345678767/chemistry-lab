package com.chemistrylab.data

import com.chemistrylab.model.Atom
import com.chemistrylab.model.Bond
import com.chemistrylab.model.BondType
import com.chemistrylab.model.Molecule
import com.chemistrylab.model.Position3D

object MoleculesRepository {
    private val molecules = listOf(
        // Water H2O
        Molecule(
            id = "water",
            name = "Water",
            nameBn = "জল",
            formula = "H₂O",
            molecularWeight = 18.015,
            bondType = BondType.COVALENT,
            geometry = "Bent (104.5°)",
            geometryBn = "বাঁকা (১০৪.৫°)",
            description = "Polar molecule, universal solvent, essential for life. Hydrogen bonding gives unique properties.",
            descriptionBn = "ধ্রুवीয় আণবিক, সর্বজনীন সমাধানকারী, জীবনের জন্য অপরিহার্য। হাইড্রোজেন বন্ধন অনন্য গুণ দেয়।",
            atoms = listOf(
                Atom("O", Position3D(0f, 0f, 0f), "#FF0D0D"),
                Atom("H", Position3D(0.96f, 0.58f, 0f), "#FFFFFF"),
                Atom("H", Position3D(-0.96f, 0.58f, 0f), "#FFFFFF")
            ),
            bonds = listOf(
                Bond(0, 1, 1),
                Bond(0, 2, 1)
            )
        ),
        // Carbon Dioxide CO2
        Molecule(
            id = "co2",
            name = "Carbon Dioxide",
            nameBn = "কার্বন ডাইঅক্সাইড",
            formula = "CO₂",
            molecularWeight = 44.01,
            bondType = BondType.COVALENT,
            geometry = "Linear (180°)",
            geometryBn = "রৈখিক (১৮০°)",
            description = "Linear molecule, greenhouse gas, product of respiration and combustion. Nonpolar overall.",
            descriptionBn = "রৈখিক আণবিক, গ্রিনহাউস গ্যাস, শ্বসন ও দহনের ফলাফল। সামগ্রিকভাবে অনvila।",
            atoms = listOf(
                Atom("C", Position3D(0f, 0f, 0f), "#333333"),
                Atom("O", Position3D(1.16f, 0f, 0f), "#FF0D0D"),
                Atom("O", Position3D(-1.16f, 0f, 0f), "#FF0D0D")
            ),
            bonds = listOf(
                Bond(0, 1, 2),
                Bond(0, 2, 2)
            )
        ),
        // Methane CH4
        Molecule(
            id = "methane",
            name = "Methane",
            nameBn = "মিথেন",
            formula = "CH₄",
            molecularWeight = 16.04,
            bondType = BondType.COVALENT,
            geometry = "Tetrahedral (109.5°)",
            geometryBn = "টেট্রাহেড্রাল (১০৯.৫°)",
            description = "Simplest alkane, main component of natural gas. Tetrahedral geometry.",
            descriptionBn = "সর্বশ্রেণীর অ্যালকেন, প্রাকৃতিক গ্যাসের প্রধান অংশ। টেট্রাহেড্রাল জ্যামিতি।",
            atoms = listOf(
                Atom("C", Position3D(0f, 0f, 0f), "#333333"),
                Atom("H", Position3D(0.63f, 0.63f, 0.63f), "#FFFFFF"),
                Atom("H", Position3D(-0.63f, -0.63f, 0.63f), "#FFFFFF"),
                Atom("H", Position3D(0.63f, -0.63f, -0.63f), "#FFFFFF"),
                Atom("H", Position3D(-0.63f, 0.63f, -0.63f), "#FFFFFF")
            ),
            bonds = listOf(
                Bond(0, 1, 1),
                Bond(0, 2, 1),
                Bond(0, 3, 1),
                Bond(0, 4, 1)
            )
        ),
        // Ammonia NH3
        Molecule(
            id = "ammonia",
            name = "Ammonia",
            nameBn = "আমোনিয়া",
            formula = "NH₃",
            molecularWeight = 17.03,
            bondType = BondType.COVALENT,
            geometry = "Trigonal Pyramidal (107°)",
            geometryBn = "ত্রিভুজাকার পিরামিডাল (১০৭°)",
            description = "Pungent gas, weak base, precursor to fertilizers. Lone pair on nitrogen.",
            descriptionBn = "তীব্র গন্ধযুক্ত গ্যাস, দুর্বল ক্ষার, সারের পূর্বursor। নাইট্রোজেনে একা ইলেকট্রন যুগল।",
            atoms = listOf(
                Atom("N", Position3D(0f, 0f, 0.38f), "#3050F8"),
                Atom("H", Position3D(0.94f, 0f, -0.38f), "#FFFFFF"),
                Atom("H", Position3D(-0.47f, 0.81f, -0.38f), "#FFFFFF"),
                Atom("H", Position3D(-0.47f, -0.81f, -0.38f), "#FFFFFF")
            ),
            bonds = listOf(
                Bond(0, 1, 1),
                Bond(0, 2, 1),
                Bond(0, 3, 1)
            )
        ),
        // Ethanol C2H5OH
        Molecule(
            id = "ethanol",
            name = "Ethanol",
            nameBn = "ইথানল",
            formula = "C₂H₅OH",
            molecularWeight = 46.07,
            bondType = BondType.COVALENT,
            geometry = "Tetrahedral around carbons",
            geometryBn = "কার্বনের চারদিকে টেট্রাহেড্রাল",
            description = "Alcohol in beverages, fuel, solvent. Hydrogen bonding with -OH group.",
            descriptionBn = "পানীয়ে অ্যালকোহল, জ্বালানি, সমাধানকারী। -OH গ্রুপের সাথে হাইড্রোজেন বন্ধন।",
            atoms = listOf(
                Atom("C", Position3D(-0.77f, 0f, 0f), "#333333"),
                Atom("C", Position3D(0.77f, 0f, 0f), "#333333"),
                Atom("H", Position3D(-1.4f, 0.63f, 0.63f), "#FFFFFF"),
                Atom("H", Position3D(-1.4f, -0.63f, -0.63f), "#FFFFFF"),
                Atom("H", Position3D(-1.4f, -0.63f, 0.63f), "#FFFFFF"),
                Atom("H", Position3D(1.4f, 0.63f, 0.63f), "#FFFFFF"),
                Atom("H", Position3D(1.4f, -0.63f, -0.63f), "#FFFFFF"),
                Atom("O", Position3D(1.4f, -0.63f, 0.63f), "#FF0D0D"),
                Atom("H", Position3D(2.0f, -0.63f, 0.63f), "#FFFFFF")
            ),
            bonds = listOf(
                Bond(0, 1, 1),
                Bond(0, 2, 1),
                Bond(0, 3, 1),
                Bond(0, 4, 1),
                Bond(1, 5, 1),
                Bond(1, 6, 1),
                Bond(1, 7, 1),
                Bond(7, 8, 1)
            )
        ),
        // Benzene C6H6
        Molecule(
            id = "benzene",
            name = "Benzene",
            nameBn = "বেনজিন",
            formula = "C₆H₆",
            molecularWeight = 78.11,
            bondType = BondType.COVALENT,
            geometry = "Planar Hexagonal (120°)",
            geometryBn = "সমতল ষATPকোণীয় (১২০°)",
            description = "Aromatic ring, delocalized π electrons. Foundation of organic chemistry. Carcinogenic.",
            descriptionBn = "অ্যরোম্যাটিক রিং, বিস্তারিত π ইলেকট্রন। জৈব রসায়নের ভিত্তি। ক্যান্সারজনক।",
            atoms = listOf(
                Atom("C", Position3D(1.4f, 0f, 0f), "#333333"),
                Atom("C", Position3D(0.7f, 1.21f, 0f), "#333333"),
                Atom("C", Position3D(-0.7f, 1.21f, 0f), "#333333"),
                Atom("C", Position3D(-1.4f, 0f, 0f), "#333333"),
                Atom("C", Position3D(-0.7f, -1.21f, 0f), "#333333"),
                Atom("C", Position3D(0.7f, -1.21f, 0f), "#333333"),
                Atom("H", Position3D(2.5f, 0f, 0f), "#FFFFFF"),
                Atom("H", Position3D(1.25f, 2.16f, 0f), "#FFFFFF"),
                Atom("H", Position3D(-1.25f, 2.16f, 0f), "#FFFFFF"),
                Atom("H", Position3D(-2.5f, 0f, 0f), "#FFFFFF"),
                Atom("H", Position3D(-1.25f, -2.16f, 0f), "#FFFFFF"),
                Atom("H", Position3D(1.25f, -2.16f, 0f), "#FFFFFF")
            ),
            bonds = listOf(
                Bond(0, 1, 1),
                Bond(1, 2, 2),
                Bond(2, 3, 1),
                Bond(3, 4, 2),
                Bond(4, 5, 1),
                Bond(5, 0, 2),
                Bond(0, 6, 1),
                Bond(1, 7, 1),
                Bond(2, 8, 1),
                Bond(3, 9, 1),
                Bond(4, 10, 1),
                Bond(5, 11, 1)
            )
        ),
        // Glucose C6H12O6
        Molecule(
            id = "glucose",
            name = "Glucose",
            nameBn = "গ্লুকোজ",
            formula = "C₆H₁₂O₆",
            molecularWeight = 180.16,
            bondType = BondType.COVALENT,
            geometry = "Cyclic (chair conformation)",
            geometryBn = "চক্রাকার (চেয়ার কনফর্মেশন)",
            description = "Primary energy source for cells. Monosaccharide. Exists as α and β anomers.",
            descriptionBn = "কোষের প্রাথমিক শক্তির উৎস। মনোস্যাকারাইড। α এবং β অ্যানোমার হিসেবে বিদ্যমান।",
            atoms = listOf(
                Atom("C", Position3D(0f, 1.2f, 0.5f), "#333333"),
                Atom("C", Position3D(1.0f, 0.6f, -0.2f), "#333333"),
                Atom("C", Position3D(1.0f, -0.6f, 0.5f), "#333333"),
                Atom("C", Position3D(0f, -1.2f, -0.2f), "#333333"),
                Atom("O", Position3D(-1.0f, -0.6f, 0.5f), "#FF0D0D"),
                Atom("C", Position3D(-1.0f, 0.6f, -0.2f), "#333333"),
                Atom("H", Position3D(0.5f, 1.8f, 1.0f), "#FFFFFF"),
                Atom("H", Position3D(1.5f, 1.1f, -0.7f), "#FFFFFF"),
                Atom("H", Position3D(1.5f, -1.1f, 1.0f), "#FFFFFF"),
                Atom("H", Position3D(0.5f, -1.8f, -0.7f), "#FFFFFF"),
                Atom("H", Position3D(-1.5f, -1.1f, 1.0f), "#FFFFFF"),
                Atom("H", Position3D(-1.5f, 1.1f, -0.7f), "#FFFFFF"),
                Atom("O", Position3D(0f, 1.8f, -0.5f), "#FF0D0D"),
                Atom("O", Position3D(1.8f, 0f, -0.2f), "#FF0D0D"),
                Atom("O", Position3D(1.8f, -1.2f, 1.0f), "#FF0D0D"),
                Atom("O", Position3D(0f, -1.8f, 0.8f), "#FF0D0D"),
                Atom("O", Position3D(-1.8f, 0f, 0.5f), "#FF0D0D"),
                Atom("O", Position3D(-1.8f, 1.2f, -0.7f), "#FF0D0D"),
                Atom("H", Position3D(-0.5f, 2.3f, -0.5f), "#FFFFFF"),
                Atom("H", Position3D(2.3f, 0.5f, -0.2f), "#FFFFFF"),
                Atom("H", Position3D(2.3f, -1.7f, 1.0f), "#FFFFFF"),
                Atom("H", Position3D(-0.5f, -2.3f, 0.8f), "#FFFFFF"),
                Atom("H", Position3D(-2.3f, 0.5f, 0.5f), "#FFFFFF"),
                Atom("H", Position3D(-2.3f, 1.7f, -0.7f), "#FFFFFF")
            ),
            bonds = listOf(
                Bond(0, 1, 1),
                Bond(1, 2, 1),
                Bond(2, 3, 1),
                Bond(3, 4, 1),
                Bond(4, 5, 1),
                Bond(5, 0, 1),
                Bond(0, 12, 1),
                Bond(1, 13, 1),
                Bond(2, 14, 1),
                Bond(3, 15, 1),
                Bond(4, 16, 1),
                Bond(5, 17, 1),
                Bond(12, 18, 1),
                Bond(13, 19, 1),
                Bond(14, 20, 1),
                Bond(15, 21, 1),
                Bond(16, 22, 1),
                Bond(17, 23, 1)
            )
        ),
        // Sodium Chloride (ionic lattice - show unit cell)
        Molecule(
            id = "nacl",
            name = "Sodium Chloride",
            nameBn = "সোডিয়াম ক্লোরাইড",
            formula = "NaCl",
            molecularWeight = 58.44,
            bondType = BondType.IONIC,
            geometry = "Face-centered Cubic",
            geometryBn = "ফেস-সেন্টার্ড কিউবিক",
            description = "Ionic crystal lattice. Each Na⁺ surrounded by 6 Cl⁻ and vice versa. Table salt.",
            descriptionBn = "আয়নিক ক্রিস্ট্যাল জালি। প্রতিটি Na⁺ ৬টি Cl⁻ দিয়ে ঘিরে আছে এবং বিপরীতও। টেবিল সল্ট।",
            atoms = listOf(
                Atom("Na", Position3D(0f, 0f, 0f), "#AB5CF2"),
                Atom("Cl", Position3D(1.5f, 0f, 0f), "#1FF01F"),
                Atom("Na", Position3D(0f, 1.5f, 0f), "#AB5CF2"),
                Atom("Cl", Position3D(0f, 0f, 1.5f), "#1FF01F"),
                Atom("Na", Position3D(1.5f, 1.5f, 0f), "#AB5CF2"),
                Atom("Cl", Position3D(1.5f, 0f, 1.5f), "#1FF01F"),
                Atom("Na", Position3D(0f, 1.5f, 1.5f), "#AB5CF2"),
                Atom("Cl", Position3D(1.5f, 1.5f, 1.5f), "#1FF01F")
            ),
            bonds = listOf(
                Bond(0, 1, 1), Bond(0, 2, 1), Bond(0, 3, 1),
                Bond(4, 1, 1), Bond(4, 2, 1), Bond(4, 5, 1), Bond(4, 6, 1), Bond(4, 7, 1),
                Bond(5, 1, 1), Bond(5, 3, 1), Bond(5, 7, 1),
                Bond(6, 2, 1), Bond(6, 3, 1), Bond(6, 7, 1)
            )
        ),
        // Diamond (carbon lattice)
        Molecule(
            id = "diamond",
            name = "Diamond",
            nameBn = "হীরা",
            formula = "C",
            molecularWeight = 12.01,
            bondType = BondType.COVALENT,
            geometry = "Tetrahedral Network",
            geometryBn = "টেট্রাহেড্রাল নেটওয়ার্ক",
            description = "Giant covalent structure. Each carbon bonded to 4 others. Hardest natural material.",
            descriptionBn = "বিশাল সহসংযোজন কাঠামো। প্রতিটি কার্বন ৪টির সাথে বদ্ধ। প্রাকৃতিকভাবে সর্বোচ্চ কঠোর পদার্থ।",
            atoms = listOf(
                Atom("C", Position3D(0f, 0f, 0f), "#333333"),
                Atom("C", Position3D(1.54f, 0f, 0f), "#333333"),
                Atom("C", Position3D(0.51f, 1.45f, 0f), "#333333"),
                Atom("C", Position3D(0.51f, 0.48f, 1.32f), "#333333"),
                Atom("C", Position3D(2.05f, 1.45f, 0f), "#333333"),
                Atom("C", Position3D(2.05f, 0.48f, 1.32f), "#333333"),
                Atom("C", Position3D(1.02f, 1.93f, 1.32f), "#333333"),
                Atom("C", Position3D(1.02f, 0.96f, 2.64f), "#333333")
            ),
            bonds = listOf(
                Bond(0, 1, 1), Bond(0, 2, 1), Bond(0, 3, 1),
                Bond(1, 4, 1), Bond(1, 5, 1),
                Bond(2, 4, 1), Bond(2, 6, 1),
                Bond(3, 5, 1), Bond(3, 7, 1)
            )
        ),
        // Ozone O3
        Molecule(
            id = "ozone",
            name = "Ozone",
            nameBn = "ওজোন",
            formula = "O₃",
            molecularWeight = 48.00,
            bondType = BondType.COVALENT,
            geometry = "Bent (116.8°)",
            geometryBn = "বাঁকা (১১৬.৮°)",
            description = "Allotrope of oxygen. Protects Earth from UV radiation. Unstable, blue gas.",
            descriptionBn = "অক্সিজেনের অ্যালোট্রপ। পৃথিবীকে UV রেডিয়েশন থেকে রক্ষা করে। অস্থির, নীল গ্যাস।",
            atoms = listOf(
                Atom("O", Position3D(0f, 0f, 0f), "#FF0D0D"),
                Atom("O", Position3D(1.28f, 0.48f, 0f), "#FF0D0D"),
                Atom("O", Position3D(-1.28f, 0.48f, 0f), "#FF0D0D")
            ),
            bonds = listOf(
                Bond(0, 1, 1),
                Bond(0, 2, 2)
            )
        )
    )

    fun getAllMolecules(): List<Molecule> = molecules

    fun getMoleculeById(id: String): Molecule? = molecules.find { it.id == id }
}