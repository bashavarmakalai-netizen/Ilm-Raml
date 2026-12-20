package com.example.raml

/** Convert four manually counted sand rows into a geomantic figure.
 * Odd counts produce one point; even counts produce two points.
 */
fun figureFromCounts(c: List<Int>): Figure {
    require(c.size == 4) { "Each Mother must contain exactly four rows." }
    require(c.all { it >= 0 }) { "Dot counts cannot be negative." }
    return Figure(c[0] % 2 == 1, c[1] % 2 == 1, c[2] % 2 == 1, c[3] % 2 == 1)
}

/** Derive Daughters, Nieces, Witnesses and Judge from four user-drawn Mothers. */
fun chartFromMothers(m: List<Figure>): Chart {
    require(m.size == 4) { "Exactly four manually drawn Mothers are required." }
    val d = listOf(
        Figure(m[0].fire, m[1].fire, m[2].fire, m[3].fire),
        Figure(m[0].air, m[1].air, m[2].air, m[3].air),
        Figure(m[0].water, m[1].water, m[2].water, m[3].water),
        Figure(m[0].earth, m[1].earth, m[2].earth, m[3].earth)
    )
    val firstEight = m + d
    val n = listOf(
        firstEight[0] + firstEight[1],
        firstEight[2] + firstEight[3],
        firstEight[4] + firstEight[5],
        firstEight[6] + firstEight[7]
    )
    val rightWitness = n[0] + n[1]
    val leftWitness = n[2] + n[3]
    val judge = rightWitness + leftWitness
    return Chart(m, d, n, rightWitness, leftWitness, judge)
}
