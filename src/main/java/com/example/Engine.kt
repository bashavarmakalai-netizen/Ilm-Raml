package com.example.raml

import kotlin.random.Random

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
