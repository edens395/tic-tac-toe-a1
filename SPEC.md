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

## Technical decisions
- One Activity (`MainActivity`) with `setContent { }`. Compose and Material 3 only, no XML layouts.
- The game state (board, current player, winner) lives in a `ViewModel`, so it survives rotation.
  The UI reads the state and sends taps to the ViewModel (state goes down, events go up).
- The win/draw check is a plain Kotlin function, separate from the UI.

## Out of scope
Playing against the computer, online play, score history, sounds, animations.

## Done when
- `./gradlew assembleDebug` builds.
- All the requirements above work on an emulator, including rotation mid-game.
