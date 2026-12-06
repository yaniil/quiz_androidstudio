package com.example.projet_quiz.data.country

import android.R.attr.x

object CountryPrepopulateData {

    val demoCountries: List<CountryFactEntity> = listOf(


// DIFFICULTÉ 1 — Facile
        CountryFactEntity(
            name = "France",
            capital = "Paris",
            population = 67_000_000,
            capitalPopulation = 2_100_000,
            areaKm2 = 643_801.0,
            capitalAreaKm2 = 105.4,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Espagne",
            capital = "Madrid",
            population = 48_000_000,
            capitalPopulation = 3_300_000,
            areaKm2 = 505_990.0,
            capitalAreaKm2 = 604.3,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Italie",
            capital = "Rome",
            population = 59_000_000,
            capitalPopulation = 2_800_000,
            areaKm2 = 301_340.0,
            capitalAreaKm2 = 1285.3,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Allemagne",
            capital = "Berlin",
            population = 83_000_000,
            capitalPopulation = 3_600_000,
            areaKm2 = 357_022.0,
            capitalAreaKm2 = 891.8,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Royaume-Uni",
            capital = "Londres",
            population = 67_000_000,
            capitalPopulation = 9_000_000,
            areaKm2 = 243_610.0,
            capitalAreaKm2 = 1572.0,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "États-Unis",
            capital = "Washington D.C.",
            population = 331_000_000,
            capitalPopulation = 700_000,
            areaKm2 = 9_834_000.0,
            capitalAreaKm2 = 177.0,
            continent = "Amérique du Nord",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Canada",
            capital = "Ottawa",
            population = 38_000_000,
            capitalPopulation = 1_000_000,
            areaKm2 = 9_984_670.0,
            capitalAreaKm2 = 2790.3,
            continent = "Amérique du Nord",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Mexique",
            capital = "Mexico",
            population = 129_000_000,
            capitalPopulation = 9_200_000,
            areaKm2 = 1_964_375.0,
            capitalAreaKm2 = 1485.0,
            continent = "Amérique du Nord",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Brésil",
            capital = "Brasilia",
            population = 214_000_000,
            capitalPopulation = 3_000_000,
            areaKm2 = 8_515_767.0,
            capitalAreaKm2 = 5802.0,
            continent = "Amérique du Sud",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Argentine",
            capital = "Buenos Aires",
            population = 46_000_000,
            capitalPopulation = 3_000_000,
            areaKm2 = 2_780_400.0,
            capitalAreaKm2 = 203.3,
            continent = "Amérique du Sud",
            difficulty = 1
        ),

        CountryFactEntity(
            name = "Chine",
            capital = "Pékin",
            population = 1_400_000_000,
            capitalPopulation = 21_000_000,
            areaKm2 = 9_596_961.0,
            capitalAreaKm2 = 16410.5,
            continent = "Asie",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Inde",
            capital = "New Delhi",
            population = 1_400_000_000,
            capitalPopulation = 16_000_000,
            areaKm2 = 3_287_263.0,
            capitalAreaKm2 = 42.7,
            continent = "Asie",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Japon",
            capital = "Tokyo",
            population = 125_000_000,
            capitalPopulation = 14_000_000,
            areaKm2 = 377_975.0,
            capitalAreaKm2 = 2194.1,
            continent = "Asie",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Russie",
            capital = "Moscou",
            population = 144_000_000,
            capitalPopulation = 12_000_000,
            areaKm2 = 17_098_246.0,
            capitalAreaKm2 = 2561.5,
            continent = "Europe / Asie",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Australie",
            capital = "Canberra",
            population = 26_000_000,
            capitalPopulation = 430_000,
            areaKm2 = 7_692_024.0,
            capitalAreaKm2 = 814.2,
            continent = "Océanie",
            difficulty = 1
        ),

        CountryFactEntity(
            name = "Turquie",
            capital = "Ankara",
            population = 85_000_000,
            capitalPopulation = 5_100_000,
            areaKm2 = 783_356.0,
            capitalAreaKm2 = 25632.0,
            continent = "Asie / Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Thaïlande",
            capital = "Bangkok",
            population = 70_000_000,
            capitalPopulation = 5_500_000,
            areaKm2 = 513_120.0,
            capitalAreaKm2 = 1568.7,
            continent = "Asie",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Égypte",
            capital = "Le Caire",
            population = 110_000_000,
            capitalPopulation = 20_000_000,
            areaKm2 = 1_010_408.0,
            capitalAreaKm2 = 606.0,
            continent = "Afrique",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Grèce",
            capital = "Athènes",
            population = 10_500_000,
            capitalPopulation = 650_000,
            areaKm2 = 131_957.0,
            capitalAreaKm2 = 38.96,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Pays-Bas",
            capital = "Amsterdam",
            population = 17_500_000,
            capitalPopulation = 900_000,
            areaKm2 = 41_850.0,
            capitalAreaKm2 = 219.3,
            continent = "Europe",
            difficulty = 1
        ),

        CountryFactEntity(
            name = "Portugal",
            capital = "Lisbonne",
            population = 10_300_000,
            capitalPopulation = 550_000,
            areaKm2 = 92_212.0,
            capitalAreaKm2 = 100.05,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Suisse",
            capital = "Berne",
            population = 8_700_000,
            capitalPopulation = 130_000,
            areaKm2 = 41_290.0,
            capitalAreaKm2 = 51.62,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Belgique",
            capital = "Bruxelles",
            population = 11_700_000,
            capitalPopulation = 1_200_000,
            areaKm2 = 30_689.0,
            capitalAreaKm2 = 33.09,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Maroc",
            capital = "Rabat",
            population = 37_000_000,
            capitalPopulation = 580_000,
            areaKm2 = 446_550.0,
            capitalAreaKm2 = 118.0,
            continent = "Afrique",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Afrique du Sud",
            capital = "Pretoria",
            population = 60_000_000,
            capitalPopulation = 750_000,
            areaKm2 = 1_221_037.0,
            capitalAreaKm2 = 687.5,
            continent = "Afrique",
            difficulty = 1
        ),

        CountryFactEntity(
            name = "Corée du Sud",
            capital = "Séoul",
            population = 51_000_000,
            capitalPopulation = 9_500_000,
            areaKm2 = 100_210.0,
            capitalAreaKm2 = 605.2,
            continent = "Asie",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Suède",
            capital = "Stockholm",
            population = 10_500_000,
            capitalPopulation = 980_000,
            areaKm2 = 450_295.0,
            capitalAreaKm2 = 188.0,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Norvège",
            capital = "Oslo",
            population = 5_400_000,
            capitalPopulation = 700_000,
            areaKm2 = 385_207.0,
            capitalAreaKm2 = 454.0,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Danemark",
            capital = "Copenhague",
            population = 5_900_000,
            capitalPopulation = 800_000,
            areaKm2 = 42_933.0,
            capitalAreaKm2 = 86.4,
            continent = "Europe",
            difficulty = 1
        ),
        CountryFactEntity(
            name = "Irlande",
            capital = "Dublin",
            population = 5_100_000,
            capitalPopulation = 550_000,
            areaKm2 = 70_273.0,
            capitalAreaKm2 = 117.8,
            continent = "Europe",
            difficulty = 1
        ),


// DIFFICULTÉ 2 — Moyen

        CountryFactEntity(
            name = "Autriche",
            capital = "Vienne",
            population = 9_000_000,
            capitalPopulation = 1_900_000,
            areaKm2 = 83_879.0,
            capitalAreaKm2 = 414.6,
            continent = "Europe",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Pologne",
            capital = "Varsovie",
            population = 38_000_000,
            capitalPopulation = 1_800_000,
            areaKm2 = 312_696.0,
            capitalAreaKm2 = 517.2,
            continent = "Europe",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Finlande",
            capital = "Helsinki",
            population = 5_500_000,
            capitalPopulation = 660_000,
            areaKm2 = 338_440.0,
            capitalAreaKm2 = 715.5,
            continent = "Europe",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Nouvelle-Zélande",
            capital = "Wellington",
            population = 5_100_000,
            capitalPopulation = 215_000,
            areaKm2 = 268_838.0,
            capitalAreaKm2 = 444.0,
            continent = "Océanie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Indonésie",
            capital = "Jakarta",
            population = 275_000_000,
            capitalPopulation = 10_500_000,
            areaKm2 = 1_904_569.0,
            capitalAreaKm2 = 664.0,
            continent = "Asie",
            difficulty = 2
        ),

        CountryFactEntity(
            name = "Vietnam",
            capital = "Hanoï",
            population = 98_000_000,
            capitalPopulation = 3_500_000,
            areaKm2 = 331_212.0,
            capitalAreaKm2 = 3358.6,
            continent = "Asie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Malaisie",
            capital = "Kuala Lumpur",
            population = 33_000_000,
            capitalPopulation = 1_800_000,
            areaKm2 = 330_803.0,
            capitalAreaKm2 = 243.6,
            continent = "Asie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Singapour",
            capital = "Singapour",
            population = 5_700_000,
            capitalPopulation = 5_700_000,
            areaKm2 = 728.0,
            capitalAreaKm2 = 728.0, // ville-État
            continent = "Asie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Émirats arabes unis",
            capital = "Abou Dabi",
            population = 10_000_000,
            capitalPopulation = 1_500_000,
            areaKm2 = 83_600.0,
            capitalAreaKm2 = 972.0,
            continent = "Asie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Arabie Saoudite",
            capital = "Riyad",
            population = 36_000_000,
            capitalPopulation = 7_700_000,
            areaKm2 = 2_149_690.0,
            capitalAreaKm2 = 1913.0,
            continent = "Asie",
            difficulty = 2
        ),

        CountryFactEntity(
            name = "Israël",
            capital = "Jérusalem",
            population = 9_500_000,
            capitalPopulation = 900_000,
            areaKm2 = 22_145.0,
            capitalAreaKm2 = 125.1,
            continent = "Asie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Tunisie",
            capital = "Tunis",
            population = 12_000_000,
            capitalPopulation = 700_000,
            areaKm2 = 163_610.0,
            capitalAreaKm2 = 212.6,
            continent = "Afrique",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Croatie",
            capital = "Zagreb",
            population = 4_000_000,
            capitalPopulation = 800_000,
            areaKm2 = 56_594.0,
            capitalAreaKm2 = 641.4,
            continent = "Europe",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Tchéquie",
            capital = "Prague",
            population = 10_700_000,
            capitalPopulation = 1_300_000,
            areaKm2 = 78_866.0,
            capitalAreaKm2 = 496.0,
            continent = "Europe",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Hongrie",
            capital = "Budapest",
            population = 9_600_000,
            capitalPopulation = 1_700_000,
            areaKm2 = 93_030.0,
            capitalAreaKm2 = 525.2,
            continent = "Europe",
            difficulty = 2
        ),

        CountryFactEntity(
            name = "Chili",
            capital = "Santiago",
            population = 19_500_000,
            capitalPopulation = 6_000_000,
            areaKm2 = 756_102.0,
            capitalAreaKm2 = 641.4,
            continent = "Amérique du Sud",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Colombie",
            capital = "Bogota",
            population = 52_000_000,
            capitalPopulation = 10_900_000,
            areaKm2 = 1_142_000.0,
            capitalAreaKm2 = 1587.0,
            continent = "Amérique du Sud",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Pérou",
            capital = "Lima",
            population = 34_000_000,
            capitalPopulation = 9_700_000,
            areaKm2 = 1_285_216.0,
            capitalAreaKm2 = 2672.0,
            continent = "Amérique du Sud",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Ukraine",
            capital = "Kyiv",
            population = 37_000_000,
            capitalPopulation = 2_900_000,
            areaKm2 = 603_628.0,
            capitalAreaKm2 = 839.0,
            continent = "Europe",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Nigeria",
            capital = "Abuja",
            population = 220_000_000,
            capitalPopulation = 3_000_000,
            areaKm2 = 923_768.0,
            capitalAreaKm2 = 1769.0,
            continent = "Afrique",
            difficulty = 2
        ),

        CountryFactEntity(
            name = "Kenya",
            capital = "Nairobi",
            population = 53_000_000,
            capitalPopulation = 4_500_000,
            areaKm2 = 580_367.0,
            capitalAreaKm2 = 696.0,
            continent = "Afrique",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Tanzanie",
            capital = "Dodoma",
            population = 63_000_000,
            capitalPopulation = 400_000,
            areaKm2 = 947_303.0,
            capitalAreaKm2 = 2576.0,
            continent = "Afrique",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Éthiopie",
            capital = "Addis-Abeba",
            population = 120_000_000,
            capitalPopulation = 3_600_000,
            areaKm2 = 1_104_300.0,
            capitalAreaKm2 = 527.0,
            continent = "Afrique",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Pakistan",
            capital = "Islamabad",
            population = 240_000_000,
            capitalPopulation = 1_200_000,
            areaKm2 = 881_913.0,
            capitalAreaKm2 = 906.5,
            continent = "Asie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Philippines",
            capital = "Manille",
            population = 113_000_000,
            capitalPopulation = 1_800_000,
            areaKm2 = 300_000.0,
            capitalAreaKm2 = 42.88,
            continent = "Asie",
            difficulty = 2
        ),

        CountryFactEntity(
            name = "Qatar",
            capital = "Doha",
            population = 2_700_000,
            capitalPopulation = 1_100_000,
            areaKm2 = 11_586.0,
            capitalAreaKm2 = 132.0,
            continent = "Asie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "République dominicaine",
            capital = "Saint-Domingue",
            population = 11_000_000,
            capitalPopulation = 3_000_000,
            areaKm2 = 48_671.0,
            capitalAreaKm2 = 104.4,
            continent = "Amérique du Nord",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Cuba",
            capital = "La Havane",
            population = 11_000_000,
            capitalPopulation = 2_100_000,
            areaKm2 = 109_884.0,
            capitalAreaKm2 = 728.3,
            continent = "Amérique du Nord",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Jordanie",
            capital = "Amman",
            population = 11_300_000,
            capitalPopulation = 4_200_000,
            areaKm2 = 89_342.0,
            capitalAreaKm2 = 1680.0,
            continent = "Asie",
            difficulty = 2
        ),
        CountryFactEntity(
            name = "Sri Lanka",
            capital = "Sri Jayawardenepura",
            population = 22_000_000,
            capitalPopulation = 115_000,
            areaKm2 = 65_610.0,
            capitalAreaKm2 = 17.0,
            continent = "Asie",
            difficulty = 2
        ),


// DIFFICULTÉ 3 — Difficile
        CountryFactEntity(
            name = "Mongolie",
            capital = "Oulan-Bator",
            population = 3_300_000,
            capitalPopulation = 1_600_000,
            areaKm2 = 1_564_116.0,
            capitalAreaKm2 = 4704.0,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Kazakhstan",
            capital = "Astana",
            population = 19_000_000,
            capitalPopulation = 1_300_000,
            areaKm2 = 2_724_900.0,
            capitalAreaKm2 = 810.2,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Angola",
            capital = "Luanda",
            population = 35_000_000,
            capitalPopulation = 8_000_000,
            areaKm2 = 1_246_700.0,
            capitalAreaKm2 = 113.0,
            continent = "Afrique",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Zambie",
            capital = "Lusaka",
            population = 20_000_000,
            capitalPopulation = 3_300_000,
            areaKm2 = 752_618.0,
            capitalAreaKm2 = 375.0,
            continent = "Afrique",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Zimbabwe",
            capital = "Harare",
            population = 15_000_000,
            capitalPopulation = 1_600_000,
            areaKm2 = 390_757.0,
            capitalAreaKm2 = 960.6,
            continent = "Afrique",
            difficulty = 3
        ),

        CountryFactEntity(
            name = "Namibie",
            capital = "Windhoek",
            population = 2_600_000,
            capitalPopulation = 430_000,
            areaKm2 = 825_615.0,
            capitalAreaKm2 = 657.0,
            continent = "Afrique",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Botswana",
            capital = "Gaborone",
            population = 2_400_000,
            capitalPopulation = 250_000,
            areaKm2 = 581_730.0,
            capitalAreaKm2 = 169.0,
            continent = "Afrique",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Madagascar",
            capital = "Antananarivo",
            population = 29_000_000,
            capitalPopulation = 1_300_000,
            areaKm2 = 587_041.0,
            capitalAreaKm2 = 88.0,
            continent = "Afrique",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Bolivie",
            capital = "La Paz",
            population = 12_000_000,
            capitalPopulation = 800_000,
            areaKm2 = 1_098_581.0,
            capitalAreaKm2 = 472.0,
            continent = "Amérique du Sud",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Paraguay",
            capital = "Asuncion",
            population = 7_400_000,
            capitalPopulation = 520_000,
            areaKm2 = 406_752.0,
            capitalAreaKm2 = 117.0,
            continent = "Amérique du Sud",
            difficulty = 3
        ),

        CountryFactEntity(
            name = "Uruguay",
            capital = "Montevideo",
            population = 3_500_000,
            capitalPopulation = 1_300_000,
            areaKm2 = 176_215.0,
            capitalAreaKm2 = 201.0,
            continent = "Amérique du Sud",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Nicaragua",
            capital = "Managua",
            population = 6_900_000,
            capitalPopulation = 1_000_000,
            areaKm2 = 130_373.0,
            capitalAreaKm2 = 267.0,
            continent = "Amérique du Nord",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Costa Rica",
            capital = "San José",
            population = 5_200_000,
            capitalPopulation = 340_000,
            areaKm2 = 51_100.0,
            capitalAreaKm2 = 44.6,
            continent = "Amérique du Nord",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Honduras",
            capital = "Tegucigalpa",
            population = 10_000_000,
            capitalPopulation = 1_200_000,
            areaKm2 = 112_492.0,
            capitalAreaKm2 = 201.0,
            continent = "Amérique du Nord",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Salvador",
            capital = "San Salvador",
            population = 6_500_000,
            capitalPopulation = 550_000,
            areaKm2 = 21_041.0,
            capitalAreaKm2 = 72.3,
            continent = "Amérique du Nord",
            difficulty = 3
        ),

        CountryFactEntity(
            name = "Papouasie-Nouvelle-Guinée",
            capital = "Port Moresby",
            population = 9_500_000,
            capitalPopulation = 400_000,
            areaKm2 = 462_840.0,
            capitalAreaKm2 = 240.0,
            continent = "Océanie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Oman",
            capital = "Mascate",
            population = 4_600_000,
            capitalPopulation = 1_500_000,
            areaKm2 = 309_500.0,
            capitalAreaKm2 = 3500.0,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Bahreïn",
            capital = "Manama",
            population = 1_800_000,
            capitalPopulation = 200_000,
            areaKm2 = 778.0,
            capitalAreaKm2 = 27.0,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Géorgie",
            capital = "Tbilissi",
            population = 3_700_000,
            capitalPopulation = 1_100_000,
            areaKm2 = 69_700.0,
            capitalAreaKm2 = 726.0,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Arménie",
            capital = "Erevan",
            population = 3_000_000,
            capitalPopulation = 1_100_000,
            areaKm2 = 29_743.0,
            capitalAreaKm2 = 223.0,
            continent = "Asie",
            difficulty = 3
        ),

        CountryFactEntity(
            name = "Azerbaïdjan",
            capital = "Bakou",
            population = 10_300_000,
            capitalPopulation = 2_300_000,
            areaKm2 = 86_600.0,
            capitalAreaKm2 = 2130.0,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Serbie",
            capital = "Belgrade",
            population = 6_600_000,
            capitalPopulation = 1_400_000,
            areaKm2 = 88_499.0,
            capitalAreaKm2 = 3222.0,
            continent = "Europe",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Bosnie-Herzégovine",
            capital = "Sarajevo",
            population = 3_200_000,
            capitalPopulation = 275_000,
            areaKm2 = 51_209.0,
            capitalAreaKm2 = 141.5,
            continent = "Europe",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Albanie",
            capital = "Tirana",
            population = 2_800_000,
            capitalPopulation = 450_000,
            areaKm2 = 28_748.0,
            capitalAreaKm2 = 41.8,
            continent = "Europe",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Macédoine du Nord",
            capital = "Skopje",
            population = 2_100_000,
            capitalPopulation = 540_000,
            areaKm2 = 25_713.0,
            capitalAreaKm2 = 571.0,
            continent = "Europe",
            difficulty = 3
        ),

        CountryFactEntity(
            name = "Laos",
            capital = "Vientiane",
            population = 7_400_000,
            capitalPopulation = 800_000,
            areaKm2 = 236_800.0,
            capitalAreaKm2 = 3920.0,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Cambodge",
            capital = "Phnom Penh",
            population = 16_500_000,
            capitalPopulation = 2_000_000,
            areaKm2 = 181_035.0,
            capitalAreaKm2 = 678.46,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Myanmar",
            capital = "Naypyidaw",
            population = 54_000_000,
            capitalPopulation = 1_000_000,
            areaKm2 = 676_578.0,
            capitalAreaKm2 = 7054.0,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Népal",
            capital = "Katmandou",
            population = 30_000_000,
            capitalPopulation = 1_400_000,
            areaKm2 = 147_516.0,
            capitalAreaKm2 = 49.45,
            continent = "Asie",
            difficulty = 3
        ),
        CountryFactEntity(
            name = "Islande",
            capital = "Reykjavik",
            population = 380_000,
            capitalPopulation = 135_000,
            areaKm2 = 103_000.0,
            capitalAreaKm2 = 244.0,
            continent = "Europe",
            difficulty = 3
        )
    )
}
