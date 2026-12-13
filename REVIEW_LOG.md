# REVIEW_LOG: what the agent got wrong

## 1. Gradle version too old for the Android Gradle Plugin
- **What went wrong:** The agent set the Gradle wrapper to 9.4.1 together with Android Gradle Plugin 9.5.3.
- **How we noticed:** `./gradlew assembleDebug` failed right away:
  "Minimum supported Gradle version is 9.6.0. Current version is 9.4.1."
- **How we fixed it:** Changed `distributionUrl` in `gradle/wrapper/gradle-wrapper.properties` to `gradle-9.6.0-bin.zip`.

## 2. compileSdk 36 was too low for the libraries
- **What went wrong:** The agent used `compileSdk = 36`, but the newest AndroidX libraries it picked
  (core-ktx 1.19.1, lifecycle 2.11.1, Compose BOM 2026.12.00) must be compiled against API 37.
- **How we noticed:** The build failed in `checkDebugAarMetadata` with 15 errors like
  "Dependency 'androidx.core:core:1.19.1' requires ... version 37 or later of the Android APIs."
- **How we fixed it:** Raised `compileSdk` and `targetSdk` to 37.

## 3. compileSdk 37 still was not enough (minor API level)
- **What went wrong:** After the first fix the agent set `compileSdk = 37`, which means API 37.0,
  but some Compose libraries (animation, foundation-layout 1.13.1) need API 37.1 or later.
- **How we noticed:** The same `checkDebugAarMetadata` task failed again:
  "requires ... version 37.1 or later ... :app is currently compiled against android-37.0."
- **How we fixed it:** Used the new AGP block `compileSdk { version = release(37) { minorApiLevel = 2 } }`.
  Lesson: read the whole error message before "fixing" a version number.
