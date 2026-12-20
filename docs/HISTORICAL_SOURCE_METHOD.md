# Historical source method — Arabic and Persian track

## Scope

The source track for this project is restricted to Arabic and Persian geomantic material. Western Renaissance manuals and modern correspondence tables are not silently merged into the historical layer.

## Catalogued primary witnesses identified

1. **British Library, Or 11313, ff. 160v–169v** — an Arabic geomancy treatise catalogued under the name of Naṣīr al-Dīn al-Ṭūsī. The British Library itself qualifies the identification: it may be the *al-Risāla al-Wāfiya fī ʿilm al-raml* / *al-Risāla al-Sulṭāniyya*, or may be an Arabic version of another longer Persian work. The catalogue identifies sections on the four elements, geomantic figures and their judgements, and odd figures. Therefore the attribution must remain qualified until the manuscript text is collated.
2. **Wellcome Collection, MS Arabic 664** — anonymous Arabic treatise on ʿilm al-raml. The catalogue supplies an incipit and a colophon transcription, but not a modern critical edition. Extracted rules must be tied to individual folios.
3. **Library of Congress, Miṣdāq al-raml, BF1758.P47 L34 1886** — Persian printed treatise catalogued as geomancy and astrological geomancy. Page-level verification is required before using any planetary or zodiacal association.
4. **Qatar Digital Library / British Library, Or 5591** — Arabic/Persian manuscript collection copied in 867 AH / 1462–63 CE. It contains astrological and divinatory texts; it is contextual evidence until a specific geomancy passage is identified.
5. **University of Pennsylvania, Ms. Indic 18, Zubdat al-raml** — Persian/Arabic 19th-century manuscript catalogued as geomancy and astrology. The catalogue says the opening is missing, so missing introductory material must not be reconstructed as if extant.

## Data policy

- A library catalogue description establishes manuscript identity and broad contents, not the truth or exact wording of a doctrine.
- Every app correspondence must carry a source ID and exact folio/page reference, plus a transcription or a concise translation checked against the source.
- `UNVERIFIED` data must not be displayed as historical fact.
- Where sources disagree, preserve separate source traditions and show the disagreement; do not average them into one invented table.
- Actual astronomical positions, traditional astrological rulerships, and geomantic figure correspondences are separate data classes.
- If a source does not attest taste, colour, mineral, temperament, direction, zodiac or planetary rulership for a figure, leave that field unavailable.

## Current implementation status

`HistoricalSources.kt` records the catalogued witnesses and defines a source-auditable correspondence model for all 16 figures. All correspondence fields intentionally remain unverified pending folio-level transcription. This is preferable to fabricating a complete-looking correspondence chart.


## First folio-level house evidence added

The Wellcome catalogue entry for **MS Arabic 843**, text at ff. 39r–47v,
provides an Arabic incipit beginning on f. 39r. Its catalogue transcription
explicitly describes:
- House 1: the self/soul, life, beginnings in matters, and what has passed in
  time; it calls this one of the strongest and firmest angular houses.
- House 2: wealth and earnings.

These records are represented in `HistoricalHouseTopics.kt`, with the Arabic
transcription, cautious English rendering, source ID, folio and an explicit
`CATALOGUE_TRANSCRIPTION_NOT_COLLATED` status. They are not marked as verified
against manuscript images. No meanings for houses 3–12 are inferred from this
short excerpt.
