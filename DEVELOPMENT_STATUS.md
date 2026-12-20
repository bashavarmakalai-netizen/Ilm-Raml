# Ilm-Raml Pro 2.0 development status

## Source features present

- Manual entry of the four Mother figures; no random casting control in the chart flow.
- Automatic derivation of Daughters, Nieces, Right Witness, Left Witness and Judge.
- Sixteen displayed chart positions, including the Reconciler.
- Sixteen figure definitions and a 256-entry ordered pair-combination library.
- Arabic/Persian source register and an explicit evidence-status model.
- Two provisional house descriptions from a catalogue transcription; houses 3–12 are not filled where the cited excerpt provides no support.
- Android HTTP client for a server-side AI interpretation endpoint.
- English, Tamil and Arabic interpretation request codes.
- App-private saved-reading history.
- FastAPI backend starter with input validation and server-side provider credentials.

## Verification status

- **Production Kotlin core compilation: PASSED.** `Engine.kt`, `Cast.kt`, `Interpretation.kt`, `CombinationLibrary.kt`, `HistoricalSources.kt`, and `HistoricalHouseTopics.kt` compiled together into `core.jar` with Kotlin 1.9.0 / Java 21.
- **Kotlin smoke-test compilation: PASSED (separate test module).** `CoreSmokeTest.kt` compiled against the production core JAR. The test runner passed checks for 16 figures, all 256 ordered combinations, manually supplied Mothers, 16 chart positions, and evidence guards for house topics.
- **Historical house initializer fix:** replaced a chained `listOf(...) + map { ... }` initializer with an explicit `buildList` initializer. The same 12 entries and evidence statuses are retained. The production core including both historical files now compiles in one invocation.
- **Backend Python syntax: PASSED** using Python AST parsing of `backend/main.py`.
- **Verification script updated:** `tools/verify-core.sh` now compiles the production core and smoke tests in separate invocations, then runs the tests. In this constrained environment the shell command was terminated before returning, but its generated core/test JARs were subsequently run directly and passed. Do not describe the full script invocation itself as passed.
- **Full Android Gradle build and APK generation: NOT RUN.** Gradle and Android SDK are not configured in this environment, and this project package does not contain a Gradle wrapper.


## Outstanding before release

- Complete Android Gradle build verification and produce a tested APK.
- Deploy and test the AI backend with a configured model and server-side secret.
- Add end-user authentication, rate limiting, monitoring and production deployment controls.
- Verify UI on physical devices, including Arabic RTL layout, accessibility and history behaviour.
- Review all traditional correspondences against identifiable Persian/Arabic source folios; do not invent unsupported correspondences.
- Configure release signing and produce a tested APK.

A source ZIP is not an installable APK. Geomancy is presented as historical/cultural symbolic study, not scientifically validated prediction or professional advice.


## Phase 12 — Android build readiness audit (2026-12-20)

- Added an explicit `kotlinx-coroutines-android` dependency because the Compose
  screen uses `rememberCoroutineScope`, `launch`, `Dispatchers.IO`, and `withContext`
  for the AI request. This avoids relying on an incidental transitive dependency.
- Updated the GitHub Actions Gradle setup action to v4 while retaining Gradle 8.7
  and Java 17. The workflow artifact path matches this single-module project's
  `build/outputs/apk/debug/` output directory.
- The Android API client now rejects the placeholder backend URL instead of
  attempting a request to `YOUR_BACKEND_HOST`.
- Corrected README status text: the Android AI client and local history exist,
  but the AI service is not deployed.
- Backend Python AST syntax check passed after edits.
- The two-stage Kotlin verification was attempted again; production core JAR
  compilation completed, but the smoke-test compilation exceeded this workspace's
  execution limit. No full test pass is claimed for Phase 12.
- Full Android Gradle build remains unrun: this workspace has no Gradle executable
  and no Android SDK/platform 34 installation. No APK has been generated.
