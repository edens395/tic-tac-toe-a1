# Tic Tac Toe (A1)

Assignment 1, Mobile Application Development (681180), Colman College.
A two-player Tic Tac Toe game for one Android device, built with Kotlin, Jetpack Compose and Material 3.

## Screen recording
Demo video (1-3 minutes): [Watch on Google Drive](https://drive.google.com/file/d/17VjGfdkYCeFp3yUPyBVfHRVwrYhq1Kt9/view?usp=drive_link)

## How to run
1. Clone the repo and open the folder in Android Studio.
2. Let Gradle sync (it downloads the Android SDK pieces it needs).
3. Pick an emulator or a phone (Android 7.0 / API 24 or newer) and press **Run**.

Requirements: a recent Android Studio and JDK 17 or newer.

From the command line:
```
./gradlew assembleDebug
```
The APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

## How to play
- X starts, then X and O take turns tapping empty cells.
- The top of the screen shows whose turn it is.
- Three in a row, column or diagonal wins. A full board with no winner is a draw.
- When the game ends, press **Play again** to start over.
- You can rotate the phone at any time; the game keeps its state.

## Project files
- `SPEC.md`: what the app does.
- `CLAUDE.md`: the rules we gave the coding agent.
- `REVIEW_LOG.md`: mistakes the agent made and how we fixed them.

## Code structure
- `MainActivity.kt`: sets up Compose with `setContent`.
- `GameViewModel.kt`: holds the board, current player and result; survives rotation.
- `GameLogic.kt`: `findWinner()` checks the 8 winning lines, `checkDraw()` checks for a full board with no winner.
- `GameScreen.kt`: the composables (title, status chip, 3x3 board, Play again button). In landscape the board and the info sit side by side.
- `ui/Theme.kt`: our Material 3 colors (light and dark) and the X / O colors.
