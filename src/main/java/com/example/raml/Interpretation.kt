package com.example.raml

data class FigureInfo(val name: String, val nature: String, val meaning: String)

private fun key(p: String): Int = p.fold(0) { acc, c -> acc * 2 + if (c == '1') 1 else 0 }

val FIGURES: Map<Int, FigureInfo> = mapOf(
    key("1111") to FigureInfo("Via (The Road)", "neutral",
        "Movement, change and journeys. Good for travel and new directions, poor for stability."),
    key("1112") to FigureInfo("Cauda Draconis (Tail of the Dragon)", "mixed",
        "Endings and release. Favourable for finishing and letting go, unfavourable for new starts."),
    key("1121") to FigureInfo("Puer (The Boy)", "mixed",
        "Bold, impulsive, forceful. Good for action, poor for patience and delicate matters."),
    key("1122") to FigureInfo("Fortuna Minor (Lesser Fortune)", "good",
        "Quick, short-lived help. Success comes by acting fast."),
    key("1211") to FigureInfo("Puella (The Girl)", "good",
        "Gentle and pleasant. Good for harmony and relationships; beware vanity or passivity."),
    key("1212") to FigureInfo("Amissio (Loss)", "bad",
        "Things slip away: money, opportunity or people. Helpful only for releasing something harmful."),
    key("1221") to FigureInfo("Carcer (The Prison)", "bad",
        "Restriction and delay. Good for security, bad for freedom and progress."),
    key("1222") to FigureInfo("Laetitia (Joy)", "good",
        "Uplift, hope and good news rising. Favourable for most questions."),
    key("2111") to FigureInfo("Caput Draconis (Head of the Dragon)", "neutral",
        "A threshold and new beginnings. Good for starting, poor for finishing."),
    key("2112") to FigureInfo("Coniunctio (Union)", "mixed",
        "Meetings, reunions and recovery of something lost. Depends on the company it keeps."),
    key("2121") to FigureInfo("Acquisitio (Gain)", "good",
        "Profit, success and fulfilment, especially for money and goals."),
    key("2122") to FigureInfo("Rubeus (Red)", "bad",
        "Passion, anger and excess. Take care with temper and risk."),
    key("2211") to FigureInfo("Fortuna Major (Greater Fortune)", "good",
        "Lasting success, protection and steady rise. Very favourable."),
    key("2212") to FigureInfo("Albus (White)", "good",
        "Peace, clarity and wisdom. Favourable for beginnings, study and health."),
    key("2221") to FigureInfo("Tristitia (Sorrow)", "bad",
        "Heaviness and slow decline. Useful only for foundations and digging in."),
    key("2222") to FigureInfo("Populus (The People)", "neutral",
        "A gathering, a passive state. Strengthens whatever it touches.")
)

val HOUSES = listOf(
    "Self and life", "Wealth and possessions", "Siblings and short trips",
    "Home, parents and land", "Children and pleasure", "Health and work",
    "Marriage and partners", "Death and inheritance", "Long journeys and faith",
    "Career and status", "Friends and hopes", "Hidden enemies and trouble"
)

fun verdict(judge: Figure): String =
    when (FIGURES.getValue(judge.id).nature) {
        "good" -> "The Judge is favourable: the answer leans toward yes."
        "bad" -> "The Judge is unfavourable: the answer leans toward no, or caution."
        else -> "The Judge is mixed or neutral: the outcome depends on the other figures."
    }
