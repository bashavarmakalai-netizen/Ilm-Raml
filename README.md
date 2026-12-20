# Ilm al-Raml Pro 2.0 — development build

Android Jetpack Compose project. The current build focuses on a manual Mother-casting workflow and deterministic chart derivation.

## Implemented in this development revision
- User manually draws four Mothers by entering four sand rows for each Mother.
- Odd row counts become one point; even row counts become two points.
- Daughters, Nieces, Right Witness, Left Witness and Judge are derived from the four Mothers.
- The chart view presents twelve houses and the four auxiliary positions (Right Witness, Left Witness, Judge and Reconciler).
- English, Tamil and Arabic labels for the core workflow.
- Core validation rejects incomplete Mother data.
- Unit tests cover parity, invalid input, all sixteen figure definitions, row-wise Daughter derivation, and the sixteen-position chart structure. A standalone Kotlin smoke check has also passed for the core engine.
- No random casting action is exposed or used by the manual chart flow.

## Important status notes
- The Android client includes a secure-backend API call for AI interpretation. A live service is **not yet deployed or connected**; no API secret should be placed in the Android app.
- On-device reading history is implemented. A complete reviewed 256-combination interpretation library, detailed traditional correspondences, and a finished light/dark theme remain future work.
- Traditional correspondences must be checked against identified Persian and Arabic source texts before being presented as historical facts. The current short figure descriptions are provisional educational summaries, not a sourced scholarly edition.
- Geomancy is presented as a traditional symbolic practice, not scientifically validated advice.

## Build
The GitHub Actions workflow provisions Gradle 8.7 and Java 17, runs unit tests, and creates a debug APK. The project currently does not include a Gradle wrapper.

```bash
gradle test assembleDebug --no-daemon -Pandroid.useAndroidX=true
```

APK output: `build/outputs/apk/debug/`.


## Historical source register

See [`docs/HISTORICAL_SOURCE_METHOD.md`](docs/HISTORICAL_SOURCE_METHOD.md) for the Arabic/Persian manuscript witnesses identified so far and the evidence policy. `HistoricalSources.kt` defines source-linked correspondence records; unverified fields intentionally remain empty until checked against manuscript folios or printed pages.


## Manuscript evidence pass — Wellcome MS Arabic 664

The source register now includes two Arabic passages transcribed by the Wellcome
Collection catalogue: the opening at f.1v.1 and the colophon at f.50r.9–10.
These are explicitly labelled catalogue transcriptions, not manuscript-image
collations and not doctrinal rules. The opening describes relations between
figures (including “the lover and the beloved” and “indications of movements”),
but the app does not yet generalise this into a complete interpretation system.
The colophon records the copyist Ṣafā bint Ḥannā Ḥubaysh and the date 6 Shaʿbān
1284 AH, as transcribed by Wellcome.

Primary catalogue record: https://wellcomecollection.org/works/agpcdkbz
The digitised item contains 62 images and is offered with a Public Domain Mark.
Before doctrinal publication, readings must be checked against the manuscript
images and translated by a qualified Arabic/Persian reader.


## Android AI connection and local reading history

The Android screen now calls `POST /v1/interpret` through `RamlApi` and sends
the user's question, selected language (`en`, `ta`, or `ar`) and the sixteen
figure IDs. The OpenAI credential remains on the backend. Set the deployed
HTTPS endpoint at build time using `-PRAML_API_BASE_URL=https://...`.

Readings can be saved to app-private SharedPreferences on the device and
cleared from the chart screen. The saved record currently stores the question
and sixteen figure IDs, not AI output or personal account data.

**Deployment caution:** the starter backend has no end-user authentication.
Before public release, put it behind authenticated access and rate limits,
configure HTTPS, and set provider quotas. Do not publish the sample backend as
an unrestricted public endpoint.
