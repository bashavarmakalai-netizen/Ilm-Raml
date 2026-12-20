# Build and release status

## Local verification status

The Phase 11 report records that production core compilation and the smoke-test
harness passed when compiled in two stages and executed directly. The one-shot
shell script has previously exceeded the environment time limit. Re-run
`tools/verify-core.sh` in a normal development environment for a single-command
confirmation. Backend Python syntax should be rechecked after edits.

## Full Android build

The complete Android build requires Android SDK platform 34, Gradle 8.7, and the Java 17 toolchain. The app explicitly declares its Android coroutines dependency for the Compose AI request.
This environment does not currently have the Android SDK or Gradle installed,
so a complete APK build has not been claimed or verified here.

On a machine with Android Studio / Android SDK installed:

```bash
gradle test assembleDebug --no-daemon -Pandroid.useAndroidX=true
```

The debug APK should be generated at `build/outputs/apk/debug/`.

## Configure the AI backend URL

Set a real HTTPS backend URL in `~/.gradle/gradle.properties` (do not commit
production endpoints or credentials if they are private):

```properties
RAML_API_BASE_URL=https://your-real-backend.example
```

The Android app intentionally contains no OpenAI API key. Set `OPENAI_API_KEY`
and `AI_MODEL` only in the backend hosting provider's secret/environment store.
The backend is not ready for public production until authentication, abuse
controls, request quotas, monitoring and HTTPS hosting are configured.

## Release checklist

- [ ] Build and install the debug APK on a physical Android device.
- [ ] Verify manual four-Mother input and chart derivation on-device.
- [ ] Deploy backend with secrets held server-side.
- [ ] Add production user authentication and rate limiting before public exposure.
- [ ] Test Android-to-backend requests over HTTPS.
- [ ] Verify Tamil, Arabic and English output and right-to-left rendering.
- [ ] Verify history persistence and clearing on-device.
- [ ] Run release build, signing and security review.
