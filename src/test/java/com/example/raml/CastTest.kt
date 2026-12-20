package com.example.raml

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class CastTest {
    @Test fun oddAndEvenCountsBecomeOneAndTwoPoints() {
        assertEquals(Figure(true, false, true, false), figureFromCounts(listOf(1, 2, 3, 4)))
        assertEquals(listOf(1, 2, 1, 2), figureFromCounts(listOf(1, 2, 3, 4)).dots)
    }

    @Test fun allSixteenBinaryFiguresHaveExactlyOneDefinition() {
        assertEquals((0..15).toSet(), FIGURES.keys)
        assertEquals(16, FIGURES.size)
        assertTrue(FIGURES.values.all { it.name.isNotBlank() && it.meaning.isNotBlank() })
    }

    @Test fun chartHasSixteenPositionsAndPreservesMothers() {
        val mothers = listOf(
            Figure(true, false, false, true),
            Figure(false, true, false, true),
            Figure(true, true, false, false),
            Figure(false, false, true, true)
        )
        val chart = chartFromMothers(mothers)
        assertEquals(mothers, chart.mothers)
        assertEquals(4, chart.daughters.size)
        assertEquals(4, chart.nieces.size)
        assertEquals(16, chart.allSixteen.size)
        assertEquals(chart.rightWitness + chart.leftWitness, chart.judge)
        assertEquals(chart.judge + mothers.first(), chart.reconciler)
    }

    @Test fun daughtersAreBuiltByReadingEachMotherRowAcrossTheFourMothers() {
        val mothers = listOf(
            Figure(true, false, true, false),
            Figure(false, true, false, true),
            Figure(true, true, false, false),
            Figure(false, false, true, true)
        )
        val daughters = chartFromMothers(mothers).daughters
        assertEquals(Figure(true, false, true, false), daughters[0])
        assertEquals(Figure(false, true, true, false), daughters[1])
        assertEquals(Figure(true, false, false, true), daughters[2])
        assertEquals(Figure(false, true, false, true), daughters[3])
    }

    @Test fun combinationLibraryContainsAll256OrderedPairs() {
        assertEquals(256, CombinationLibrary.all.size)
        assertEquals(16, CombinationLibrary.forFirst(0).size)
        for (a in 0..15) for (b in 0..15) {
            val combination = CombinationLibrary.find(a, b)
            assertEquals(a, combination.firstId)
            assertEquals(b, combination.secondId)
            assertEquals(a xor b, combination.resultId)
        }
    }

    @Test fun combinationIsCommutativeAndSelfCombinationProducesVia() {
        for (a in 0..15) {
            for (b in 0..15) assertEquals(
                CombinationLibrary.find(a, b).resultId,
                CombinationLibrary.find(b, a).resultId
            )
            assertEquals(0, CombinationLibrary.find(a, a).resultId)
        }
    }

    @Test fun rejectsInvalidCombinationIds() {
        assertThrows(IllegalArgumentException::class.java) { CombinationLibrary.find(-1, 0) }
        assertThrows(IllegalArgumentException::class.java) { CombinationLibrary.find(0, 16) }
    }

    @Test fun historicalHouseTopicsAreSourceLinkedAndLimitedToTranscribedEvidence() {
        val first = HistoricalHouseTopics.forHouse(1)!!
        val second = HistoricalHouseTopics.forHouse(2)!!
        assertEquals("WELLCOME_MS_ARABIC_843", first.sourceId)
        assertEquals("f.39r", second.folio)
        assertTrue(requireNotNull(first.cautiousEnglish).contains("self"))
        assertTrue(requireNotNull(second.cautiousEnglish).contains("wealth"))
        assertEquals(12, HistoricalHouseTopics.entries.size)
        assertEquals(HouseEvidenceStatus.CATALOGUE_TRANSCRIPTION_NOT_COLLATED, first.evidenceStatus)
        assertEquals(HouseEvidenceStatus.NOT_PRESENT_IN_TRANSCRIBED_EXCERPT,
            HistoricalHouseTopics.forHouse(3).evidenceStatus)
        assertEquals(null, HistoricalHouseTopics.forHouse(3).arabicText)
        assertEquals("WELLCOME_MS_ARABIC_843", HistoricalSources.find(first.sourceId!!)?.id)
    }

    @Test fun rejectsIncompleteMotherData() {
        assertThrows(IllegalArgumentException::class.java) { figureFromCounts(listOf(1, 2, 3)) }
        assertThrows(IllegalArgumentException::class.java) { figureFromCounts(listOf(1, -1, 3, 4)) }
        assertThrows(IllegalArgumentException::class.java) { chartFromMothers(emptyList()) }
    }
}
