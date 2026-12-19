package com.example.raml

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

// ---------- Engine ----------
data class Figure(val fire: Boolean, val air: Boolean, val water: Boolean, val earth: Boolean) {
    val id: Int get() = (if (fire) 8 else 0) or (if (air) 4 else 0) or
            (if (water) 2 else 0) or (if (earth) 1 else 0)
    val dots: List<Int> get() = listOf(fire, air, water, earth).map { if (it) 1 else 2 }
    operator fun plus(o: Figure) =
        Figure(fire xor o.fire, air xor o.air, water xor o.water, earth xor o.earth)
    companion object {
        fun random() = Figure(Random.nextBoolean(), Random.nextBoolean(),
            Random.nextBoolean(), Random.nextBoolean())
    }
}

data class Chart(
    val mothers: List<Figure>, val daughters: List<Figure>, val nieces: List<Figure>,
    val rightWitness: Figure, val leftWitness: Figure, val judge: Figure
) {
    val houses: List<Figure> get() = mothers + daughters + nieces
}

fun buildChart(): Chart {
    val m = List(4) { Figure.random() }
    val d = listOf(
        Figure(m[0].fire, m[1].fire, m[2].fire, m[3].fire),
        Figure(m[0].air, m[1].air, m[2].air, m[3].air),
        Figure(m[0].water, m[1].water, m[2].water, m[3].water),
        Figure(m[0].earth, m[1].earth, m[2].earth, m[3].earth)
    )
    val a = m + d
    val n = listOf(a[0] + a[1], a[2] + a[3], a[4] + a[5], a[6] + a[7])
    val rw = n[0] + n[1]
    val lw = n[2] + n[3]
    return Chart(m, d, n, rw, lw, rw + lw)
}

// ---------- Interpretation ----------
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
        "Uplift, hope and good news rising. Favourable for most
