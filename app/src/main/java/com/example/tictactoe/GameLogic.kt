package com.example.tictactoe

// All 8 ways to win: 3 rows, 3 columns, 2 diagonals.
// Each line is 3 cell indexes on the board:
//  0 | 1 | 2
//  3 | 4 | 5
//  6 | 7 | 8
private val winningLines = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // rows
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // columns
    listOf(0, 4, 8), listOf(2, 4, 6)                   // diagonals
)

// Returns "X" or "O" if that player has 3 in a line, otherwise null.
fun findWinner(board: List<String>): String? {
    for (line in winningLines) {
        val first = board[line[0]]
        if (first != "" && first == board[line[1]] && first == board[line[2]]) {
            return first
        }
    }
    return null
}

// A draw: no empty cell is left and nobody has 3 in a line.
fun checkDraw(board: List<String>): Boolean {
    return "" !in board && findWinner(board) == null
}
