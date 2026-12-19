package com.example.raml

fun figureFromCounts(c: List<Int>) =
    Figure(c[0] % 2 == 1, c[1] % 2 == 1, c[2] % 2 == 1, c[3] % 2 == 1)

fun chartFromMothers(m: List<Figure>): Chart {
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
