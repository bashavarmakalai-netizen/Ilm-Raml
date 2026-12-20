package com.example.raml

/**
 * Bibliographic evidence register for the Arabic/Persian source track.
 * Catalog descriptions are evidence that a manuscript contains a topic; they are
 * NOT substitutes for transcribing and checking the manuscript's actual wording.
 */
data class HistoricalSource(
    val id: String,
    val title: String,
    val language: String,
    val repository: String,
    val shelfmark: String,
    val dateOrRange: String,
    val evidenceNote: String,
    val url: String
)

object HistoricalSources {
    val sources: List<HistoricalSource> = listOf(
        HistoricalSource(
            id = "BL_OR_11313",
            title = "Treatise on geomantic divination (ʿilm al-raml), attributed in the catalogue to Naṣīr al-Dīn al-Ṭūsī",
            language = "Arabic",
            repository = "British Library, Oriental Manuscripts",
            shelfmark = "Or 11313, ff. 160v–169v",
            dateOrRange = "Manuscript dated by catalogue to the 16th century; attribution and identification are qualified by the catalogue",
            evidenceNote = "The catalogue describes sections on the four elements, geomantic figures and their judgements, odd figures, and diagrams. The catalogue says the identification with al-Ṭūsī's longer work is possible, not certain. Use the folios themselves before assigning any specific correspondence.",
            url = "https://searcharchives.bl.uk/catalog/040-004541304"
        ),
        HistoricalSource(
            id = "WELLCOME_MS_ARABIC_664",
            title = "Anonymous treatise on ʿilm al-raml",
            language = "Arabic",
            repository = "Wellcome Collection",
            shelfmark = "MS Arabic 664",
            dateOrRange = "Colophon records copying on 6 Shaʿbān 1284 AH (catalogue transcription)",
            evidenceNote = "Digitised manuscript with figure-related material; catalogue provides an Arabic incipit and colophon. The text must be transcribed folio by folio before extracting figure meanings or correspondences.",
            url = "https://wellcomecollection.org/works/agpcdkbz"
        ),
        HistoricalSource(
            id = "LOC_MISDAQ_AL_RAML",
            title = "Miṣdāq al-raml",
            language = "Persian",
            repository = "Library of Congress",
            shelfmark = "BF1758.P47 L34 1886",
            dateOrRange = "Printed in Kānpūr, 1886",
            evidenceNote = "A Persian printed treatise catalogued as geomancy and astrological geomancy. Its contents need direct page-level inspection before any rules are imported into the app.",
            url = "https://www.loc.gov/item/2004439314/"
        ),
        HistoricalSource(
            id = "QDL_OR_5591",
            title = "Collection of Arabic astrological and divinatory texts, with a Persian fragment",
            language = "Arabic and Persian",
            repository = "Qatar Digital Library / British Library Oriental Manuscripts",
            shelfmark = "Or 5591",
            dateOrRange = "Copied in 867 AH / 1462–1463 CE according to the catalogue",
            evidenceNote = "A dated manuscript collection containing multiple astrological and divinatory texts. It is a contextual source, not yet a verified source for any particular geomantic correspondence.",
            url = "https://www.qdl.qa/en/archive/81055/vdc_100099023112.0x000001"
        ),
        HistoricalSource(
            id = "WELLCOME_MS_ARABIC_843",
            title = "Unidentified Arabic texts on geomancy, including a treatise beginning on folio 39r",
            language = "Arabic",
            repository = "Wellcome Collection",
            shelfmark = "MS Arabic 843, geomancy text at ff. 39r–47v",
            dateOrRange = "Undated in the catalogue",
            evidenceNote = "The Wellcome catalogue provides an Arabic incipit and house descriptions for the first and second houses. The quoted text is a catalogue transcription and requires collation against the digitised folio image.",
            url = "https://wellcomecollection.org/works/srads3gp"
        ),
        HistoricalSource(
            id = "UPENN_ZUBDAT_AL_RAML",
            title = "Zubdat al-raml",
            language = "Persian and Arabic",
            repository = "University of Pennsylvania, Colenda Digital Repository",
            shelfmark = "Ms. Indic 18",
            dateOrRange = "19th century (catalogue estimate)",
            evidenceNote = "Catalogue describes geomancy and astrology, figures with numbers, and astrological-house material. The catalogue notes that the beginning is missing; do not infer missing sections.",
            url = "https://colenda.library.upenn.edu/catalog/81431-p3639k77v"
        )
    )

    fun find(id: String): HistoricalSource? = sources.firstOrNull { it.id == id }
}

/**
 * A correspondence is intentionally nullable until supported by a checked
 * passage in an Arabic or Persian primary source. No blank is silently guessed.
 */
data class FigureCorrespondences(
    val figureId: Int,
    val element: String? = null,
    val planet: String? = null,
    val zodiac: String? = null,
    val colour: String? = null,
    val taste: String? = null,
    val temperament: String? = null,
    val mineral: String? = null,
    val direction: String? = null,
    val sourceId: String? = null,
    val folioOrPage: String? = null,
    val sourceQuoteOrTranscription: String? = null,
    val verificationStatus: String = "UNVERIFIED"
) {
    init {
        require(figureId in 0..15) { "Figure id must be between 0 and 15." }
        require(verificationStatus in setOf("UNVERIFIED", "TRANSCRIBED", "VERIFIED"))
        if (verificationStatus == "VERIFIED") {
            require(!sourceId.isNullOrBlank()) { "Verified correspondences require a source id." }
            require(!folioOrPage.isNullOrBlank()) { "Verified correspondences require a folio or page reference." }
            require(!sourceQuoteOrTranscription.isNullOrBlank()) { "Verified correspondences require source text." }
        }
    }
}

object FigureCorrespondenceRegister {
    /** All 16 figures are represented; fields remain null until source-verified. */
    val figures: List<FigureCorrespondences> = (0..15).map { FigureCorrespondences(figureId = it) }

    fun forFigure(id: Int): FigureCorrespondences {
        require(id in 0..15) { "Figure id must be between 0 and 15." }
        return figures[id]
    }
}


/**
 * Folio-level evidence copied from an institution's catalogue transcription.
 * This is bibliographic evidence, not a verified geomantic doctrine. A later
 * manuscript-image collation must confirm the reading before doctrinal use.
 */
data class CatalogueTranscription(
    val sourceId: String,
    val folio: String,
    val originalText: String,
    val cautiousTranslation: String,
    val evidenceClass: String = "CATALOGUE_TRANSCRIPTION_NOT_COLLATED"
)

object CatalogueTranscriptions {
    val entries = listOf(
        CatalogueTranscription(
            sourceId = "WELLCOME_MS_ARABIC_664",
            folio = "f.1v.1",
            originalText = "ترحيل هذا الاشكال اذا كان الاول بالتانى فهو صفة العاشق والمعشوق الاول بالتالت فهو دليل الحركات",
            cautiousTranslation = "The catalogue transcribes an opening passage about the transfer/movement of these figures: if the first is with the second, it is the attribute of the lover and the beloved; the first with the third is an indication of movements.",
        ),
        CatalogueTranscription(
            sourceId = "WELLCOME_MS_ARABIC_664",
            folio = "f.50r.9-10",
            originalText = "والله اعلم بالصواب وقد ثم نَسخ هذا الكتاب بقلم كاتبه صفا ابنت حنا حبيش ٦ شعبان ١٢٨٤",
            cautiousTranslation = "The catalogue transcribes a closing formula ('God knows best what is correct') and a colophon stating that the book was copied by Ṣafā bint Ḥannā Ḥubaysh on 6 Shaʿbān 1284 AH.",
        )
    )

    fun forSource(sourceId: String): List<CatalogueTranscription> =
        entries.filter { it.sourceId == sourceId }
}
