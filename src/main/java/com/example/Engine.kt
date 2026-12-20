package com.example.raml

data class Figure(val fire: Boolean, val air: Boolean, val water: Boolean, val earth: Boolean) {
    val id: Int get() = (if (fire) 8 else 0) or (if (air) 4 else 0) or
            (if (water) 2 else 0) or (if (earth) 1 else 0)
    val dots: List<Int> get() = listOf(fire, air, water, earth).map { if (it) 1 else 2 }
    operator fun plus(o: Figure) =
        Figure(fire xor o.fire, air xor o.air, water xor o.water, earth xor o.earth)
}

data class Chart(
    val mothers: List<Figure>, val daughters: List<Figure>, val nieces: List<Figure>,
    val rightWitness: Figure, val leftWitness: Figure, val judge: Figure
) {
    val houses: List<Figure> get() = mothers + daughters + nieces
    val reconciler: Figure get() = judge + mothers.first()
    val allSixteen: List<Figure> get() = houses + rightWitness + leftWitness + judge + reconciler

    init {
        require(mothers.size == 4) { "A chart requires exactly four manually drawn Mothers." }
        require(daughters.size == 4 && nieces.size == 4) { "A chart requires four Daughters and four Nieces." }
        require(allSixteen.size == 16) { "A complete chart must contain sixteen positions." }
    }
}
