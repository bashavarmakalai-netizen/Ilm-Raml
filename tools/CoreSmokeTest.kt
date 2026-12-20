import com.example.raml.*

fun main() {
    check(FIGURES.size == 16)
    check(CombinationLibrary.all.size == 256)
    for (a in 0..15) for (b in 0..15) {
        check(CombinationLibrary.find(a, b).resultId == (a xor b))
    }
    val mothers = listOf(
        Figure(true, false, true, false),
        Figure(false, true, false, true),
        Figure(true, true, false, false),
        Figure(false, false, true, true)
    )
    val chart = chartFromMothers(mothers)
    check(chart.mothers == mothers)
    check(chart.allSixteen.size == 16)
    check(chart.judge == chart.rightWitness + chart.leftWitness)
    check(HistoricalHouseTopics.entries.size == 12)
    check(HistoricalHouseTopics.forHouse(1).hasSourceEvidence)
    check(!HistoricalHouseTopics.forHouse(3).hasSourceEvidence)
    check(HistoricalSources.sources.size >= 5)
    println("PASS: 16 figures, 256 combinations, manual-Mother derivation, 16 chart positions, and source-evidence guards")
}
