# SPEC: Tic Tac Toe (A1)

## What we are building
A Tic Tac Toe game for Android, written in Kotlin with Jetpack Compose and Material 3.
Two players share one device and take turns tapping the board.

## Requirements
- A 3x3 board of tappable cells.
- Player **X** always starts; then turns alternate between X and O.
- The screen always shows whose turn it is ("Turn: X" / "Turn: O").
- Tapping a cell that is already taken, or tapping after the game ended, does nothing.
- After every move the app checks the 8 winning lines (3 rows, 3 columns, 2 diagonals).
- When the game ends the screen shows the result: **X wins**, **O wins**, or **Draw**
  (all 9 cells full and no winner), and a **Play again** button.
- **Play again** clears the board and X starts again.
- Rotating the phone in the middle of a game does not reset the board, the turn or the result.
  (Android killing the app in the background may reset it; this is accepted.)

## Screen
- Title, a status label (whose turn, or the result), the board and the Play again button.
- Portrait: everything in one column. Landscape: the board on the left, the rest on the right,
  so all of it fits on the screen.
- Light and dark colors follow the phone setting. X is indigo, O is red.
- Each cell has a TalkBack description, e.g. "Row 1, column 2: X".

## Technical decisions
- One Activity (`MainActivity`) with `setContent { }`. Compose and Material 3 only, no XML layouts.
- The game state (board, current player, winner) lives in a `ViewModel`, so it survives rotation.
  The UI reads the state and sends taps to the ViewModel (state goes down, events go up).
- The win and draw checks are plain Kotlin functions (`GameLogic.kt`), separate from the UI.

## Out of scope
Playing against the computer, online play, score history, sounds, animations.

## Done when
- `./gradlew assembleDebug` builds.
- All the requirements above work on an emulator, including rotation mid-game.
