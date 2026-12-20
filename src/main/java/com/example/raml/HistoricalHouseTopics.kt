package com.example.raml

/**
 * Folio-level house evidence from Wellcome MS Arabic 843, f.39r.
 * The source is a catalogue transcription, not yet collated against the image.
 */
enum class HouseEvidenceStatus {
    CATALOGUE_TRANSCRIPTION_NOT_COLLATED,
    NOT_PRESENT_IN_TRANSCRIBED_EXCERPT
}

data class HistoricalHouseTopic(
    val houseNumber: Int,
    val arabicText: String?,
    val cautiousEnglish: String?,
    val sourceId: String?,
    val folio: String?,
    val evidenceStatus: HouseEvidenceStatus
) {
    init {
        require(houseNumber in 1..12)
        if (evidenceStatus == HouseEvidenceStatus.CATALOGUE_TRANSCRIPTION_NOT_COLLATED) {
            require(!arabicText.isNullOrBlank())
            require(!cautiousEnglish.isNullOrBlank())
            require(!sourceId.isNullOrBlank())
            require(!folio.isNullOrBlank())
        }
    }

    val hasSourceEvidence: Boolean
        get() = evidenceStatus == HouseEvidenceStatus.CATALOGUE_TRANSCRIPTION_NOT_COLLATED
}

object HistoricalHouseTopics {
    private const val SOURCE = "WELLCOME_MS_ARABIC_843"
    private const val FOLIO = "f.39r"

    /**
     * The catalogue transcribes the first two topics on f.39r in one continuous
     * line. The word after "ومنـه يعرف" is uncertain in the catalogue OCR and
     * is deliberately omitted from the translation rather than guessed.
     */
    val entries: List<HistoricalHouseTopic> = buildList {
        add(HistoricalHouseTopic(
            houseNumber = 1,
            arabicText = "اول بيت النفس والحياه والأبتدا في الأمور وما مضى الزمان وهو من اقوى الأوتاد وامكنها",
            cautiousEnglish = "The first house concerns the self/soul, life, beginnings in matters, and what has passed in time. It is described as one of the strongest and firmest angular houses.",
            sourceId = SOURCE,
            folio = FOLIO,
            evidenceStatus = HouseEvidenceStatus.CATALOGUE_TRANSCRIPTION_NOT_COLLATED
        ))
        add(HistoricalHouseTopic(
            houseNumber = 2,
            arabicText = "البيت الثاني بيت المال والكسب",
            cautiousEnglish = "The second house is the house of wealth and earnings.",
            sourceId = SOURCE,
            folio = FOLIO,
            evidenceStatus = HouseEvidenceStatus.CATALOGUE_TRANSCRIPTION_NOT_COLLATED
        ))
        for (number in 3..12) add(HistoricalHouseTopic(
            houseNumber = number,
            arabicText = null,
            cautiousEnglish = null,
            sourceId = null,
            folio = null,
            evidenceStatus = HouseEvidenceStatus.NOT_PRESENT_IN_TRANSCRIBED_EXCERPT
        ))
    }

    init {
        check(entries.size == 12)
        check(entries.map { it.houseNumber } == (1..12).toList())
    }

    fun forHouse(number: Int): HistoricalHouseTopic {
        require(number in 1..12) { "House number must be between 1 and 12." }
        return entries[number - 1]
    }
}
