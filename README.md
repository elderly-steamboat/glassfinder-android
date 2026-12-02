# glassfinder-android

Android version of GlassFinder (Kotlin, AGP 9.4, Gradle 9.8, compileSdk 36, minSdk 26).

## Build locally

Needs JDK 17 or later and the Android SDK.

```sh
export JAVA_HOME=/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home
export ANDROID_HOME=~/Library/Android/sdk
./gradlew testDebugUnitTest lintDebug assembleDebug
```

## Versions

- `versionName`: `config/version.properties`, bumped by a person in a PR.
- `versionCode`: from CI, `-PversionCode=$BUILD_NUMBER`; local builds use 1.

## CI (Jenkins)

| Job | File | Does |
|---|---|---|
| `glassfinder-android` (multibranch) | `Jenkinsfile` | Unit tests, lint, debug build on every PR |
| `glassfinder-android-nightly` | `Jenkinsfile.nightly` | Weekdays ~3 am: signed release APK + AAB, verify signature and versions, keep artifacts |

Release signing reads `ANDROID_KEYSTORE_PATH`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS` and `ANDROID_KEY_PASSWORD` from the environment (Jenkins credentials). Keystores are never committed.
