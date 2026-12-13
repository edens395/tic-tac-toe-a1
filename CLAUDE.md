# CLAUDE.md: rules for the agent

Read `SPEC.md` first. It is the source of truth for what the app does.
The course brief is the reference: if this file and the brief disagree, the brief wins.

## Stack
- Kotlin, Jetpack Compose, Material 3. One Activity: `MainActivity` with `setContent { }`.
- Android Gradle Plugin with the Kotlin DSL (`build.gradle.kts`) and the version catalog `gradle/libs.versions.toml`.
- State: a `ViewModel` holds the game state, exposed to the UI as Compose state.
  The UI only reads state and calls ViewModel functions (state down, events up).

## Must
- Keep the code small and simple, at the level taught in class. Every line must be easy to explain.
- Keep the game logic (who won, is it a draw) in plain Kotlin, not inside composables.
- Use `@Composable` functions with clear names and a `@Preview` for the main screen.
- Put user-visible text in `strings.xml` (resources are fine, layouts are not).
- The build must pass: `./gradlew assembleDebug`.
- Keep `SPEC.md` and `README.md` in sync when behaviour changes.

## Must not
- No XML layouts, no `findViewById`, no Fragments, no View-based widgets.
- No extra libraries (no Hilt, no Navigation, no Room, no networking). Only what the template needs plus `lifecycle-viewmodel-compose`.
- No features outside the SPEC (no AI opponent, no scores, no animations).
- Do not reset the game on rotation. Do not hold game state in a plain `remember { }`.
- Never commit secrets: `google-services.json`, keystores, API keys, `local.properties`.
- Do not create git tags, push tags or change repo settings; the students do that.
