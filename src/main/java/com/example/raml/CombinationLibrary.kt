package com.example.raml

/**
 * One ordered pair from the 16 x 16 geomantic figure-combination space.
 * The result uses the chart engine's parity/XOR operation. A pair alone is not
 * a complete divinatory judgement; house, question, witnesses and Judge matter.
 */
data class FigureCombination(
    val firstId: Int,
    val secondId: Int,
    val resultId: Int
) {
    val first: FigureInfo get() = FIGURES.getValue(firstId)
    val second: FigureInfo get() = FIGURES.getValue(secondId)
    val result: FigureInfo get() = FIGURES.getValue(resultId)

    fun explanation(): String =
        "${first.name} combined with ${second.name} produces ${result.name}. " +
        "This is the parity-derived result. Interpret it in the relevant house " +
        "and in relation to the full chart; this pair alone is not a complete judgement."
}

/** All 256 ordered pairs (16 first figures x 16 second figures). */
object CombinationLibrary {
    val all: List<FigureCombination> = (0..15).flatMap { first ->
        (0..15).map { second -> FigureCombination(first, second, first xor second) }
    }

    init {
        check(all.size == 256)
        check(all.all { it.firstId in 0..15 && it.secondId in 0..15 && it.resultId in 0..15 })
    }

    fun find(firstId: Int, secondId: Int): FigureCombination {
        require(firstId in 0..15) { "First figure id must be between 0 and 15." }
        require(secondId in 0..15) { "Second figure id must be between 0 and 15." }
        return all[firstId * 16 + secondId]
    }

    fun forFirst(firstId: Int): List<FigureCombination> {
        require(firstId in 0..15) { "Figure id must be between 0 and 15." }
        return all.filter { it.firstId == firstId }
    }
}
