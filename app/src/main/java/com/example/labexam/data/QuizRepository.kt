package com.example.labexam.data

import com.example.labexam.model.Category
import com.example.labexam.model.CategoryType
import com.example.labexam.model.Difficulty
import com.example.labexam.model.Question
import com.example.labexam.R

/**
 * Repository providing Tunisia Heritage quiz questions and categories
 * Implements the repository pattern for data access layer
 * Supports 6 categories with multiple difficulty levels
 */
class QuizRepository {

    private val allQuestions: List<Question> = listOf(
        // Islamic Heritage (15 questions)
        Question(
            id = 1,
            imageResId = R.drawable.mosque_kairouan,
            questionText = "What is the name of this mosque built in 670 AD in Kairouan, considered the oldest Muslim place of worship in Maghreb?",
            answers = listOf("Great Mosque of Kairouan", "Zitouna Mosque", "Sidi Mahrez Mosque", "Uqba Mosque"),
            correctAnswerIndex = 0,
            explanation = "The Great Mosque of Kairouan is the oldest Muslim place of worship in Maghreb, founded in 670 AD.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 2,
            imageResId = R.drawable.zitouna_mosque,
            questionText = "This mosque in Tunis served as a center of Islamic learning for centuries. What is its name?",
            answers = listOf("Great Mosque of Kairouan", "Zitouna Mosque", "Sidi Bou Said Mosque", "Habib Bourguiba Mosque"),
            correctAnswerIndex = 1,
            explanation = "Zitouna Mosque has been a major center of Islamic learning for over a thousand years.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 3,
            imageResId = R.drawable.sidi_mahrez,
            questionText = "In which Tunisian city is the Sidi Mahrez Mosque located?",
            answers = listOf("Kairouan", "Tunis", "Sfax", "Sousse"),
            correctAnswerIndex = 1,
            explanation = "The Sidi Mahrez Mosque is located in Tunis.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 4,
            imageResId = R.drawable.medina_tunis,
            questionText = "The Islamic Medina of Tunis is known for its dense network of what?",
            answers = listOf("Modern skyscrapers", "Narrow streets and traditional houses", "Large parks and gardens", "Industrial factories"),
            correctAnswerIndex = 1,
            explanation = "The Medina of Tunis is known for narrow streets and traditional houses.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 5,
            imageResId = R.drawable.ribat_monastir,
            questionText = "The Ribat of Monastir is a fortified Islamic structure built to protect against what?",
            answers = listOf("Earthquakes", "Heavy rain", "Pirate invasions", "Animal attacks"),
            correctAnswerIndex = 2,
            explanation = "The Ribat of Monastir was built to defend against pirate invasions.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 6,
            imageResId = R.drawable.djerba_mosque,
            questionText = "Which ancient Islamic structure on the island of Djerba is one of the oldest mosques in North Africa?",
            answers = listOf("Sidi Mahrez", "Zitouna", "Mosque of the Foreigners", "Kairouan Grand Mosque"),
            correctAnswerIndex = 2,
            explanation = "The Mosque of the Foreigners in Djerba dates back to the 7th century.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 7,
            imageResId = R.drawable.ksour_djerba,
            questionText = "What type of traditional Berber-Islamic fortified villages are found in Djerba?",
            answers = listOf("Palaces", "Ksour (fortified villages)", "Caravans", "Markets"),
            correctAnswerIndex = 1,
            explanation = "Ksour are traditional fortified villages with distinctive architecture.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 8,
            imageResId = R.drawable.sousse_medina,
            questionText = "The Medina of Sousse is built around which Islamic monument at its center?",
            answers = listOf("A palace", "A fortress", "The Great Mosque", "A market"),
            correctAnswerIndex = 2,
            explanation = "The Medina of Sousse is organized around the Great Mosque.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 9,
            imageResId = R.drawable.kairouan_medina,
            questionText = "Kairouan is considered which in Islamic tradition?",
            answers = listOf("Second holiest city", "Fourth holiest city", "Sixth holiest city", "Tenth holiest city"),
            correctAnswerIndex = 1,
            explanation = "Kairouan is considered the fourth holiest city in Islam.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 10,
            imageResId = R.drawable.sidi_bou_said,
            questionText = "What is distinctive about the architectural style of Sidi Bou Said?",
            answers = listOf("Large modern buildings", "Red brick construction", "Blue and white colors", "Wooden structures"),
            correctAnswerIndex = 2,
            explanation = "Sidi Bou Said is famous for its blue and white color scheme.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 11,
            imageResId = R.drawable.tozeur_medina,
            questionText = "The oasis town of Tozeur is known for its architecture built from what local material?",
            answers = listOf("Marble", "Terracotta brick", "Stone blocks", "Mud and straw"),
            correctAnswerIndex = 1,
            explanation = "Tozeur is known for terracotta brick architecture with geometric patterns.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 12,
            imageResId = R.drawable.bardo_islamic,
            questionText = "The Bardo Museum houses significant Islamic art collections from which dynasty?",
            answers = listOf("Umayyad", "Hafsid", "Almohad", "Fatimid"),
            correctAnswerIndex = 1,
            explanation = "The Bardo Museum has significant holdings from the Hafsid dynasty.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 13,
            imageResId = R.drawable.gafsa_mosque,
            questionText = "Which Islamic architectural feature is prominent in Tunisian mosques?",
            answers = listOf("Stained glass", "Tilework and zellige mosaics", "Wooden carvings", "Metal sculptures"),
            correctAnswerIndex = 1,
            explanation = "Zellige tilework with geometric patterns is a distinctive feature.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 14,
            imageResId = R.drawable.sfax_medina,
            questionText = "The medina of Sfax is surrounded by what defensive structure?",
            answers = listOf("A river", "Mountains", "City walls and gates", "A desert"),
            correctAnswerIndex = 2,
            explanation = "The medina of Sfax is surrounded by well-preserved city walls and gates.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 15,
            imageResId = R.drawable.tunis_casbah,
            questionText = "The Casbah of Tunis served primarily as what?",
            answers = listOf("A marketplace", "A palace and administrative center", "A military barracks", "A university"),
            correctAnswerIndex = 1,
            explanation = "The Casbah of Tunis served as a palace and administrative center.",
            category = CategoryType.ISLAMIC,
            difficulty = Difficulty.HARD
        ),

        // Roman Heritage (15 questions)
        Question(
            id = 16,
            imageResId = R.drawable.roman_el_jem,
            questionText = "Which Tunisian town hosts the El Jem Amphitheater?",
            answers = listOf("El Jem", "Sousse", "Kairouan", "Sfax"),
            correctAnswerIndex = 0,
            explanation = "El Jem is home to the famous Roman amphitheater.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 17,
            imageResId = R.drawable.roman_dougga,
            questionText = "Dougga, a UNESCO Roman site, is near which town?",
            answers = listOf("Teboursouk", "Douz", "Mahdia", "Gabes"),
            correctAnswerIndex = 0,
            explanation = "Dougga is located near Teboursouk in the Beja governorate.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 18,
            imageResId = R.drawable.roman_baths_antoninus,
            questionText = "The Baths of Antoninus are located in which ancient city area?",
            answers = listOf("Carthage", "El Jem", "Kairouan", "Matmata"),
            correctAnswerIndex = 0,
            explanation = "The Baths of Antoninus are part of the archaeological site of Carthage.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 19,
            imageResId = R.drawable.roman_bulla_regia,
            questionText = "Bulla Regia is famous for which architectural feature?",
            answers = listOf("Underground houses", "Glass domes", "Hanging gardens", "Stone pyramids"),
            correctAnswerIndex = 0,
            explanation = "Bulla Regia is known for its underground villas that kept rooms cool.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 20,
            imageResId = R.drawable.roman_sbeitla,
            questionText = "Sbeitla (Sufetula) is located in which governorate?",
            answers = listOf("Kasserine", "Nabeul", "Bizerte", "Kebili"),
            correctAnswerIndex = 0,
            explanation = "Sbeitla is in the Kasserine governorate of central Tunisia.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 21,
            imageResId = R.drawable.roman_uthina,
            questionText = "Uthina (Oudhna) is located near which city?",
            answers = listOf("Tunis", "Sfax", "Sousse", "Kasserine"),
            correctAnswerIndex = 0,
            explanation = "Uthina is near Tunis, in the Ben Arous area.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 22,
            imageResId = R.drawable.roman_maktar,
            questionText = "Maktar is a Roman site in which governorate?",
            answers = listOf("Siliana", "Nabeul", "Monastir", "Gabes"),
            correctAnswerIndex = 0,
            explanation = "Maktar is located in the Siliana governorate.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 23,
            imageResId = R.drawable.roman_zaghouan_aqueduct,
            questionText = "The Zaghouan aqueduct was built to supply water to which city?",
            answers = listOf("Carthage", "Sousse", "Kairouan", "Sfax"),
            correctAnswerIndex = 0,
            explanation = "The aqueduct carried water from Zaghouan to Carthage.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 24,
            imageResId = R.drawable.roman_thuburbo_majus,
            questionText = "Thuburbo Majus is located near which town?",
            answers = listOf("El Fahs", "Douz", "Gafsa", "Mahdia"),
            correctAnswerIndex = 0,
            explanation = "Thuburbo Majus is near El Fahs in the Zaghouan area.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 25,
            imageResId = R.drawable.roman_carthage_theatre,
            questionText = "The Roman Theatre of Carthage is located in which modern city?",
            answers = listOf("Tunis", "Sousse", "Sfax", "Bizerte"),
            correctAnswerIndex = 0,
            explanation = "Carthage lies within the Tunis metropolitan area.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 26,
            imageResId = R.drawable.roman_chemtou,
            questionText = "Chemtou (Simitthu) was famous for which resource?",
            answers = listOf("Marble", "Olive oil", "Gold", "Salt"),
            correctAnswerIndex = 0,
            explanation = "Chemtou was renowned for its Numidian marble quarries.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 27,
            imageResId = R.drawable.roman_thysdrus,
            questionText = "El Jem was known in Roman times as?",
            answers = listOf("Thysdrus", "Sufetula", "Utica", "Thuburbo"),
            correctAnswerIndex = 0,
            explanation = "The Roman name of El Jem was Thysdrus.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 28,
            imageResId = R.drawable.roman_arch_diocletian,
            questionText = "The Arch of Diocletian is a landmark at which site?",
            answers = listOf("Sbeitla", "Dougga", "Carthage", "Bulla Regia"),
            correctAnswerIndex = 0,
            explanation = "Sbeitla (Sufetula) features the Arch of Diocletian.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 29,
            imageResId = R.drawable.roman_capitol_dougga,
            questionText = "The Capitol at Dougga was dedicated to which Roman triad?",
            answers = listOf("Jupiter, Juno, Minerva", "Mars, Venus, Mercury", "Apollo, Diana, Vesta", "Neptune, Pluto, Saturn"),
            correctAnswerIndex = 0,
            explanation = "Roman capitol temples honored the Capitoline triad: Jupiter, Juno, and Minerva.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 30,
            imageResId = R.drawable.roman_utica,
            questionText = "Utica, one of Tunisia's oldest cities, lies near which coastal area?",
            answers = listOf("Bizerte", "Mahdia", "Djerba", "Zarzis"),
            correctAnswerIndex = 0,
            explanation = "Utica is located near the Bizerte region on the northern coast.",
            category = CategoryType.ROMAN,
            difficulty = Difficulty.HARD
        ),

        // Punic & Pre-Roman (15 questions)
        Question(
            id = 31,
            imageResId = R.drawable.punic_carthage_ports,
            questionText = "The Punic ports are located in which city today?",
            answers = listOf("Tunis", "Sfax", "Sousse", "Bizerte"),
            correctAnswerIndex = 0,
            explanation = "The Punic ports are part of the Carthage area in Tunis.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 32,
            imageResId = R.drawable.punic_byrsa_hill,
            questionText = "Byrsa Hill is part of which ancient city?",
            answers = listOf("Carthage", "El Jem", "Kairouan", "Sfax"),
            correctAnswerIndex = 0,
            explanation = "Byrsa Hill is the acropolis of ancient Carthage.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 33,
            imageResId = R.drawable.punic_kerkouane,
            questionText = "Kerkouane is a preserved city from which era?",
            answers = listOf("Punic", "Roman", "Ottoman", "Modern"),
            correctAnswerIndex = 0,
            explanation = "Kerkouane is one of the best-preserved Punic towns.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 34,
            imageResId = R.drawable.punic_utica,
            questionText = "Utica is one of Tunisia's oldest cities from which era?",
            answers = listOf("Phoenician", "French colonial", "Ottoman", "Modern"),
            correctAnswerIndex = 0,
            explanation = "Utica was founded as a Phoenician settlement.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 35,
            imageResId = R.drawable.punic_tophet,
            questionText = "The Tophet of Salammbô is an ancient sacred area of which city?",
            answers = listOf("Carthage", "Dougga", "Sousse", "Kairouan"),
            correctAnswerIndex = 0,
            explanation = "The Tophet is a major Punic sanctuary in Carthage.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 36,
            imageResId = R.drawable.punic_carthage_walls,
            questionText = "Carthage was traditionally founded by settlers from which Phoenician city?",
            answers = listOf("Tyre", "Athens", "Rome", "Alexandria"),
            correctAnswerIndex = 0,
            explanation = "Legend credits Phoenician settlers from Tyre with founding Carthage.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 37,
            imageResId = R.drawable.punic_magon_quarter,
            questionText = "The Magon Quarter is an archaeological district in which site?",
            answers = listOf("Carthage", "Utica", "Kerkouane", "Thuburbo Majus"),
            correctAnswerIndex = 0,
            explanation = "The Magon Quarter preserves residential Punic remains in Carthage.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 38,
            imageResId = R.drawable.punic_carthage_ports,
            questionText = "The Punic ports of Carthage were used for what two purposes?",
            answers = listOf("Trade and navy", "Farming and fishing", "Mining and smelting", "Defense and prisons"),
            correctAnswerIndex = 0,
            explanation = "Carthage built commercial and military harbors side by side.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 39,
            imageResId = R.drawable.punic_kerkouane,
            questionText = "Kerkouane is located on which peninsula?",
            answers = listOf("Cap Bon", "Cap Serrat", "Kerkennah", "Djerba"),
            correctAnswerIndex = 0,
            explanation = "Kerkouane sits on the Cap Bon peninsula.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 40,
            imageResId = R.drawable.punic_byrsa_hill,
            questionText = "Byrsa Hill served as the acropolis, or what, of Carthage?",
            answers = listOf("Citadel", "Harbor", "Marketplace", "Necropolis"),
            correctAnswerIndex = 0,
            explanation = "Byrsa Hill was the fortified citadel of Carthage.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 41,
            imageResId = R.drawable.punic_hannibal,
            questionText = "Hannibal Barca is most closely associated with which Punic city?",
            answers = listOf("Carthage", "Utica", "Bulla Regia", "Dougga"),
            correctAnswerIndex = 0,
            explanation = "Hannibal was a Carthaginian general from the Punic city of Carthage.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 42,
            imageResId = R.drawable.punic_cothon,
            questionText = "The circular military harbor of Carthage was called the?",
            answers = listOf("Cothon", "Agora", "Forum", "Circus"),
            correctAnswerIndex = 0,
            explanation = "The cothon was Carthage's military harbor.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 43,
            imageResId = R.drawable.punic_tophet,
            questionText = "The Tophet of Salammbô is especially known for what finds?",
            answers = listOf("Votive stelae and urns", "Gladiator armor", "Mosaics", "Coins from Byzantium"),
            correctAnswerIndex = 0,
            explanation = "Archaeologists found votive stelae and urns at the Tophet.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 44,
            imageResId = R.drawable.punic_kerkouane,
            questionText = "Kerkouane is UNESCO-listed because it is one of the best-preserved what?",
            answers = listOf("Punic towns", "Roman forts", "Ottoman palaces", "Byzantine churches"),
            correctAnswerIndex = 0,
            explanation = "Kerkouane remains an exceptionally preserved Punic town.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 45,
            imageResId = R.drawable.punic_utica,
            questionText = "Utica lies near the mouth of which river?",
            answers = listOf("Medjerda", "Nile", "Euphrates", "Senegal"),
            correctAnswerIndex = 0,
            explanation = "Utica sits near the Medjerda River delta.",
            category = CategoryType.PUNIC,
            difficulty = Difficulty.HARD
        ),

        // Modern Heritage (15 questions)
        Question(
            id = 46,
            imageResId = R.drawable.modern_bourguiba_mausoleum,
            questionText = "Where is the Habib Bourguiba Mausoleum located?",
            answers = listOf("Monastir", "Tunis", "Sousse", "Sfax"),
            correctAnswerIndex = 0,
            explanation = "The Bourguiba Mausoleum is in Monastir.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 47,
            imageResId = R.drawable.modern_city_of_culture,
            questionText = "The City of Culture complex is located in which city?",
            answers = listOf("Tunis", "Bizerte", "Gabes", "Tozeur"),
            correctAnswerIndex = 0,
            explanation = "The City of Culture is in Tunis.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 48,
            imageResId = R.drawable.modern_avenue_bourguiba,
            questionText = "Avenue Habib Bourguiba is the main boulevard of which city?",
            answers = listOf("Tunis", "Kairouan", "Sfax", "Gafsa"),
            correctAnswerIndex = 0,
            explanation = "Avenue Habib Bourguiba is the iconic boulevard of Tunis.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 49,
            imageResId = R.drawable.modern_rades_stadium,
            questionText = "The Rades Olympic Stadium is located near which city?",
            answers = listOf("Tunis", "Sousse", "Sfax", "Kasserine"),
            correctAnswerIndex = 0,
            explanation = "The stadium is in Rades, part of the Tunis metro area.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 50,
            imageResId = R.drawable.modern_tunis_clock_tower,
            questionText = "The Clock Tower landmark on Avenue Habib Bourguiba is in which city?",
            answers = listOf("Tunis", "Monastir", "Bizerte", "Sousse"),
            correctAnswerIndex = 0,
            explanation = "The Clock Tower is a landmark of downtown Tunis.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 51,
            imageResId = R.drawable.modern_bardo_museum,
            questionText = "The Bardo Museum is housed in a former what?",
            answers = listOf("Beylical palace", "Roman temple", "Carthaginian fort", "French cathedral"),
            correctAnswerIndex = 0,
            explanation = "The Bardo Museum occupies a former beylical palace.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 52,
            imageResId = R.drawable.modern_monastir_marina,
            questionText = "Monastir is known for which modern coastal facility?",
            answers = listOf("Marina", "Desert fort", "Salt lake", "Mountain station"),
            correctAnswerIndex = 0,
            explanation = "Monastir has a modern marina along its coast.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 53,
            imageResId = R.drawable.modern_bourguiba_mosque,
            questionText = "The Bourguiba Mosque, built in 1963, is located in which city?",
            answers = listOf("Monastir", "Tunis", "Sfax", "Tozeur"),
            correctAnswerIndex = 0,
            explanation = "The Bourguiba Mosque is in Monastir.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 54,
            imageResId = R.drawable.modern_tunis_carthage_airport,
            questionText = "Tunisia's main international airport (Tunis-Carthage) serves which city?",
            answers = listOf("Tunis", "Sousse", "Sfax", "Gabes"),
            correctAnswerIndex = 0,
            explanation = "Tunis-Carthage International Airport serves the capital.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 55,
            imageResId = R.drawable.modern_gammarth,
            questionText = "Gammarth is a modern resort suburb of which city?",
            answers = listOf("Tunis", "Bizerte", "Sousse", "Monastir"),
            correctAnswerIndex = 0,
            explanation = "Gammarth is a coastal resort area north of Tunis.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 56,
            imageResId = R.drawable.modern_city_of_culture,
            questionText = "The City of Culture complex was inaugurated in which decade?",
            answers = listOf("2010s", "1980s", "1990s", "1960s"),
            correctAnswerIndex = 0,
            explanation = "The complex opened in the 2010s.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 57,
            imageResId = R.drawable.modern_rades_bridge,
            questionText = "The Rades–La Goulette Bridge connects which two areas?",
            answers = listOf("Rades and La Goulette", "Sousse and Monastir", "Sfax and Gabes", "Bizerte and Menzel Bourguiba"),
            correctAnswerIndex = 0,
            explanation = "The bridge links Rades to La Goulette across the canal.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 58,
            imageResId = R.drawable.modern_bourguiba_mausoleum,
            questionText = "The Habib Bourguiba Mausoleum was completed in which year?",
            answers = listOf("1963", "1956", "1975", "1987"),
            correctAnswerIndex = 0,
            explanation = "The mausoleum was completed in 1963.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 59,
            imageResId = R.drawable.modern_tunis_clock_tower,
            questionText = "The Clock Tower in Tunis is located at the junction of which avenue?",
            answers = listOf("Avenue Habib Bourguiba", "Avenue Farhat Hached", "Avenue Mohamed V", "Avenue de la Liberte"),
            correctAnswerIndex = 0,
            explanation = "The Clock Tower sits along Avenue Habib Bourguiba.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 60,
            imageResId = R.drawable.modern_les_berges_du_lac,
            questionText = "Les Berges du Lac is a modern district of which city?",
            answers = listOf("Tunis", "Sousse", "Sfax", "Nabeul"),
            correctAnswerIndex = 0,
            explanation = "Les Berges du Lac is a modern business district in Tunis.",
            category = CategoryType.MODERN,
            difficulty = Difficulty.HARD
        ),

        // Natural & Mixed Sites (15 questions)
        Question(
            id = 61,
            imageResId = R.drawable.natural_ichkeul,
            questionText = "Ichkeul National Park is located near which city?",
            answers = listOf("Bizerte", "Tunis", "Sfax", "Tozeur"),
            correctAnswerIndex = 0,
            explanation = "Ichkeul National Park lies near Bizerte in northern Tunisia.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 62,
            imageResId = R.drawable.natural_chott_el_jerid,
            questionText = "Chott el Jerid is a large salt lake in which region?",
            answers = listOf("South Tunisia", "North Tunisia", "Coastal Tunisia", "Central Tunisia"),
            correctAnswerIndex = 0,
            explanation = "Chott el Jerid is in southern Tunisia.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 63,
            imageResId = R.drawable.natural_douz,
            questionText = "The Sahara gateway town in Tunisia is commonly known as?",
            answers = listOf("Douz", "Bizerte", "Nabeul", "Kairouan"),
            correctAnswerIndex = 0,
            explanation = "Douz is known as the gateway to the Sahara.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 64,
            imageResId = R.drawable.natural_matmata,
            questionText = "Matmata is famous for what type of dwellings?",
            answers = listOf("Troglodyte homes", "Skyscrapers", "Floating houses", "Stone towers"),
            correctAnswerIndex = 0,
            explanation = "Matmata is famous for its troglodyte (underground) homes.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 65,
            imageResId = R.drawable.natural_tabarka,
            questionText = "Tabarka is a coastal town known for coral reefs and what rock formations?",
            answers = listOf("The Needles", "The Columns", "The Cliffs", "The Arches"),
            correctAnswerIndex = 0,
            explanation = "Tabarka is known for its coral and the rock formations called the Needles.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 66,
            imageResId = R.drawable.natural_ksar_ghilane,
            questionText = "Ksar Ghilane is best described as what?",
            answers = listOf("A desert oasis", "A coastal port", "A mountain peak", "A forest reserve"),
            correctAnswerIndex = 0,
            explanation = "Ksar Ghilane is a desert oasis in southern Tunisia.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 67,
            imageResId = R.drawable.natural_jebel_chambi,
            questionText = "Jebel Chambi is known for being what in Tunisia?",
            answers = listOf("Highest mountain", "Longest river", "Largest oasis", "Oldest city"),
            correctAnswerIndex = 0,
            explanation = "Jebel Chambi is the highest mountain in Tunisia.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 68,
            imageResId = R.drawable.natural_zembra,
            questionText = "Zembra Island is protected as a what?",
            answers = listOf("Nature reserve", "Industrial port", "Military base", "Desert fort"),
            correctAnswerIndex = 0,
            explanation = "Zembra is a protected nature reserve and national park.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 69,
            imageResId = R.drawable.natural_ichkeul,
            questionText = "Ichkeul National Park is recognized as a UNESCO what?",
            answers = listOf("Biosphere reserve", "Cultural museum", "Modern city", "Desert festival"),
            correctAnswerIndex = 0,
            explanation = "Ichkeul is a UNESCO biosphere reserve.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 70,
            imageResId = R.drawable.natural_chott_el_jerid,
            questionText = "Chott el Jerid is best described as what landscape?",
            answers = listOf("Salt flats", "Rainforest", "Volcanic field", "Glacier"),
            correctAnswerIndex = 0,
            explanation = "Chott el Jerid forms vast salt flats.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 71,
            imageResId = R.drawable.natural_douz,
            questionText = "The International Sahara Festival is held in which town?",
            answers = listOf("Douz", "Sousse", "Bizerte", "Kairouan"),
            correctAnswerIndex = 0,
            explanation = "Douz hosts the International Sahara Festival each year.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 72,
            imageResId = R.drawable.natural_matmata,
            questionText = "Matmata is located in which governorate?",
            answers = listOf("Gabes", "Beja", "Nabeul", "Jendouba"),
            correctAnswerIndex = 0,
            explanation = "Matmata is in the Gabes governorate.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 73,
            imageResId = R.drawable.natural_tabarka,
            questionText = "Tabarka is known for which annual music event?",
            answers = listOf("Jazz Festival", "Desert Festival", "Film Festival", "Olive Festival"),
            correctAnswerIndex = 0,
            explanation = "Tabarka hosts a well-known jazz festival.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 74,
            imageResId = R.drawable.natural_ksar_ghilane,
            questionText = "Ksar Ghilane sits on the edge of which desert region?",
            answers = listOf("Sahara", "Gobi", "Kalahari", "Atacama"),
            correctAnswerIndex = 0,
            explanation = "Ksar Ghilane lies on the edge of the Sahara desert.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 75,
            imageResId = R.drawable.natural_zembra,
            questionText = "Zembra and Zembretta are protected as a what?",
            answers = listOf("National park", "Industrial zone", "Mining site", "Military base"),
            correctAnswerIndex = 0,
            explanation = "The islands are part of the Zembra and Zembretta National Park.",
            category = CategoryType.NATURAL,
            difficulty = Difficulty.HARD
        ),

        // Cities (15 questions)
        Question(
            id = 76,
            imageResId = R.drawable.city_tunis,
            questionText = "This skyline belongs to which capital city of Tunisia?",
            answers = listOf("Tunis", "Sousse", "Sfax", "Kairouan"),
            correctAnswerIndex = 0,
            explanation = "Tunis is the capital city of Tunisia.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 77,
            imageResId = R.drawable.city_sousse,
            questionText = "This coastal city with a UNESCO medina is?",
            answers = listOf("Sousse", "Gafsa", "Kasserine", "Siliana"),
            correctAnswerIndex = 0,
            explanation = "Sousse is a coastal city with a UNESCO-listed medina.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 78,
            imageResId = R.drawable.city_kairouan,
            questionText = "This holy city, home to the Great Mosque, is?",
            answers = listOf("Kairouan", "Bizerte", "Sfax", "Zaghouan"),
            correctAnswerIndex = 0,
            explanation = "Kairouan is a holy city with the Great Mosque of Kairouan.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 79,
            imageResId = R.drawable.city_sfax,
            questionText = "This city is Tunisia's main commercial and industrial hub?",
            answers = listOf("Sfax", "Monastir", "Kairouan", "Tabarka"),
            correctAnswerIndex = 0,
            explanation = "Sfax is Tunisia's main commercial and industrial hub.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 80,
            imageResId = R.drawable.city_djerba,
            questionText = "Which island is a popular tourist destination in Tunisia?",
            answers = listOf("Djerba", "Kerkennah", "Zembra", "Galite"),
            correctAnswerIndex = 0,
            explanation = "Djerba is a popular tourist island in Tunisia.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.EASY
        ),
        Question(
            id = 81,
            imageResId = R.drawable.city_bizerte,
            questionText = "Which northern port city is known for its old harbor?",
            answers = listOf("Bizerte", "Gabes", "Gafsa", "Sidi Bouzid"),
            correctAnswerIndex = 0,
            explanation = "Bizerte is a historic port city in northern Tunisia.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 82,
            imageResId = R.drawable.city_gabes,
            questionText = "Which city is famous for its seafront oasis?",
            answers = listOf("Gabes", "Mahdia", "Kebili", "Zarzis"),
            correctAnswerIndex = 0,
            explanation = "Gabes is known for its unique seafront oasis.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 83,
            imageResId = R.drawable.city_tozeur,
            questionText = "Which oasis city is known for date palms and brick architecture?",
            answers = listOf("Tozeur", "Bizerte", "Siliana", "Gafsa"),
            correctAnswerIndex = 0,
            explanation = "Tozeur is an oasis city famous for its palms and brickwork.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 84,
            imageResId = R.drawable.city_monastir,
            questionText = "Which city features a ribat and the Bourguiba Mausoleum?",
            answers = listOf("Monastir", "Sousse", "Nabeul", "Kairouan"),
            correctAnswerIndex = 0,
            explanation = "Monastir is home to the Ribat and Bourguiba Mausoleum.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 85,
            imageResId = R.drawable.city_nabeul,
            questionText = "Which Cap Bon city is known for pottery and citrus?",
            answers = listOf("Nabeul", "Beja", "Kasserine", "Zarzis"),
            correctAnswerIndex = 0,
            explanation = "Nabeul is famous for pottery and citrus groves.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.MEDIUM
        ),
        Question(
            id = 86,
            imageResId = R.drawable.city_sfax,
            questionText = "The Kerkennah islands are administered by which city?",
            answers = listOf("Sfax", "Tunis", "Bizerte", "Kairouan"),
            correctAnswerIndex = 0,
            explanation = "The Kerkennah islands are associated with the Sfax governorate.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 87,
            imageResId = R.drawable.city_bizerte,
            questionText = "Which city is closest to Ichkeul National Park?",
            answers = listOf("Bizerte", "Sousse", "Gafsa", "Tozeur"),
            correctAnswerIndex = 0,
            explanation = "Ichkeul National Park is near Bizerte.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 88,
            imageResId = R.drawable.city_kairouan,
            questionText = "Which city is called the fourth holiest city in Islam?",
            answers = listOf("Kairouan", "Nabeul", "Sfax", "Bizerte"),
            correctAnswerIndex = 0,
            explanation = "Kairouan is often referred to as the fourth holiest city in Islam.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 89,
            imageResId = R.drawable.city_tunis,
            questionText = "Carthage and Sidi Bou Said are suburbs of which city?",
            answers = listOf("Tunis", "Sousse", "Monastir", "Gabes"),
            correctAnswerIndex = 0,
            explanation = "Carthage and Sidi Bou Said lie within the Tunis area.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.HARD
        ),
        Question(
            id = 90,
            imageResId = R.drawable.city_tozeur,
            questionText = "Which city is a filming base near the Chott el Jerid and Sahara?",
            answers = listOf("Tozeur", "Bizerte", "Kairouan", "Mahdia"),
            correctAnswerIndex = 0,
            explanation = "Tozeur is a common base for desert excursions and filming.",
            category = CategoryType.CITIES,
            difficulty = Difficulty.HARD
        )
    )

    /**
     * Get category metadata for all categories
     */
    fun getCategories(): List<Category> {
        return CategoryType.values().map { type ->
            Category(
                type = type,
                totalQuestions = getQuestionsForCategory(type).size
            )
        }
    }

    /**
     * Get questions for a category and difficulty
     */
    fun getQuestions(category: CategoryType, difficulty: Difficulty): List<Question> {
        val filtered = allQuestions.filter { it.category == category && it.difficulty == difficulty }.toMutableList()

        // Ensure at least 5 questions per difficulty by padding with generated placeholders
        val minCount = 5
        if (filtered.size < minCount) {
            val startId = (allQuestions.maxOfOrNull { it.id } ?: 0) + 1
            val placeholderRes = when (category) {
                CategoryType.ROMAN -> R.drawable.placeholder_roman
                CategoryType.PUNIC -> R.drawable.placeholder_punic
                CategoryType.MODERN -> R.drawable.placeholder_modern
                CategoryType.NATURAL -> R.drawable.placeholder_natural
                CategoryType.CITIES -> R.drawable.placeholder_city
                CategoryType.ISLAMIC -> R.drawable.mosque_kairouan
            }

            val baseText = "${category.displayName} sample question"
            val toAdd = minCount - filtered.size
            for (i in 0 until toAdd) {
                filtered.add(
                    Question(
                        id = startId + i,
                        imageResId = placeholderRes,
                        questionText = "$baseText ${filtered.size + 1}",
                        answers = listOf("Option A", "Option B", "Option C", "Option D"),
                        correctAnswerIndex = 0,
                        explanation = "This is a placeholder question. More curated questions will be added soon.",
                        category = category,
                        difficulty = difficulty
                    )
                )
            }
        }

        return filtered
    }

    /**
     * Get all questions for a category
     */
    fun getQuestionsForCategory(category: CategoryType): List<Question> {
        return allQuestions.filter { it.category == category }
    }

    /**
     * Get a specific question by ID
     */
    fun getQuestionById(questionId: Int): Question? {
        return allQuestions.find { it.id == questionId }
    }

    /**
     * Calculate performance message based on score percentage
     */
    fun getPerformanceMessage(percentage: Int): String {
        return when {
            percentage >= 90 -> "Outstanding! You are a true heritage expert! 🌟"
            percentage >= 75 -> "Excellent knowledge! Well done! 👏"
            percentage >= 60 -> "Good effort! You know quite a bit about Tunisia! 📚"
            percentage >= 45 -> "Not bad! Keep learning about Tunisia's heritage! 📖"
            else -> "Keep exploring! Tunisia's heritage is fascinating! 🕌"
        }
    }

    /**
     * Get total number of questions across all categories
     */
    fun getTotalQuestionsCount(): Int {
        return allQuestions.size
    }
}
