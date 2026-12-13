package com.example.tictactoe

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// Holds the game state. A ViewModel survives screen rotation,
// so the board is not reset when the phone is turned.
class GameViewModel : ViewModel() {

    // 9 cells, each one is "", "X" or "O"
    private val _board = mutableStateListOf("", "", "", "", "", "", "", "", "")
    val board: List<String> get() = _board

    var currentPlayer by mutableStateOf("X")
        private set

    var winner by mutableStateOf<String?>(null)
        private set

    var isDraw by mutableStateOf(false)
        private set

    val isGameOver: Boolean
        get() = winner != null || isDraw

    fun onCellClick(index: Int) {
        // Ignore taps on a taken cell or after the game ended
        if (_board[index] != "" || isGameOver) return

        _board[index] = currentPlayer
        winner = findWinner(_board)

        if (winner == null && "" !in _board) {
            isDraw = true
        }
        if (!isGameOver) {
            currentPlayer = if (currentPlayer == "X") "O" else "X"
        }
    }

    fun playAgain() {
        for (i in _board.indices) {
            _board[i] = ""
        }
        currentPlayer = "X"
        winner = null
        isDraw = false
    }
}
