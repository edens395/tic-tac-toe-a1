package com.example.tictactoe

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

// Connects the ViewModel to the UI: state goes down, events go up
@Composable
fun GameScreen(modifier: Modifier = Modifier, gameViewModel: GameViewModel = viewModel()) {
    GameContent(
        board = gameViewModel.board,
        currentPlayer = gameViewModel.currentPlayer,
        winner = gameViewModel.winner,
        isDraw = gameViewModel.isDraw,
        onCellClick = { index -> gameViewModel.onCellClick(index) },
        onPlayAgain = { gameViewModel.playAgain() },
        modifier = modifier
    )
}

// Only draws what it is given, so it is easy to preview
@Composable
fun GameContent(
    board: List<String>,
    currentPlayer: String,
    winner: String?,
    isDraw: Boolean,
    onCellClick: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val status = when {
            winner != null -> stringResource(R.string.winner, winner)
            isDraw -> stringResource(R.string.draw)
            else -> stringResource(R.string.turn, currentPlayer)
        }
        Text(text = status, style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Board(board = board, onCellClick = onCellClick)

        Spacer(modifier = Modifier.height(24.dp))

        if (winner != null || isDraw) {
            Button(onClick = onPlayAgain) {
                Text(text = stringResource(R.string.play_again))
            }
        }
    }
}

// 3 rows of 3 cells
@Composable
fun Board(board: List<String>, onCellClick: (Int) -> Unit) {
    Column {
        for (row in 0 until 3) {
            Row {
                for (col in 0 until 3) {
                    val index = row * 3 + col
                    Cell(value = board[index], onClick = { onCellClick(index) })
                }
            }
        }
    }
}

@Composable
fun Cell(value: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(96.dp)
            .border(2.dp, MaterialTheme.colorScheme.primary)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(text = value, style = MaterialTheme.typography.displayMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun GameContentPreview() {
    MaterialTheme {
        GameContent(
            board = listOf("X", "O", "", "", "X", "", "", "", "O"),
            currentPlayer = "O",
            winner = null,
            isDraw = false,
            onCellClick = {},
            onPlayAgain = {}
        )
    }
}
