package com.example.tictactoe

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tictactoe.ui.OColor
import com.example.tictactoe.ui.TicTacToeTheme
import com.example.tictactoe.ui.XColor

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

// Only draws what it is given, so it is easy to preview.
// Portrait: title and status above the board. Landscape: side by side.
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
    val isGameOver = winner != null || isDraw
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    if (isLandscape) {
        Row(
            modifier = modifier.fillMaxSize().padding(24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Board(
                board = board,
                isGameOver = isGameOver,
                onCellClick = onCellClick,
                modifier = Modifier.weight(1f, fill = false)
            )
            Spacer(modifier = Modifier.width(32.dp))
            InfoPanel(currentPlayer, winner, isDraw, isGameOver, onPlayAgain)
        }
    } else {
        Column(
            modifier = modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            InfoPanel(currentPlayer, winner, isDraw, isGameOver, onPlayAgain = null)
            Spacer(modifier = Modifier.height(32.dp))
            Board(board = board, isGameOver = isGameOver, onCellClick = onCellClick)
            Spacer(modifier = Modifier.height(32.dp))
            // Keep the space even before the game ends, so the board does not jump
            Box(modifier = Modifier.height(56.dp)) {
                if (isGameOver) PlayAgainButton(onPlayAgain)
            }
        }
    }
}

// Title, status chip and (in landscape) the Play again button
@Composable
fun InfoPanel(
    currentPlayer: String,
    winner: String?,
    isDraw: Boolean,
    isGameOver: Boolean,
    onPlayAgain: (() -> Unit)?
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(16.dp))
        StatusChip(currentPlayer = currentPlayer, winner = winner, isDraw = isDraw)
        if (onPlayAgain != null && isGameOver) {
            Spacer(modifier = Modifier.height(24.dp))
            PlayAgainButton(onPlayAgain)
        }
    }
}

// A rounded label: "Turn: X", "X wins!" or "It's a draw!"
@Composable
fun StatusChip(currentPlayer: String, winner: String?, isDraw: Boolean) {
    val text = when {
        winner != null -> stringResource(R.string.winner, winner)
        isDraw -> stringResource(R.string.draw)
        else -> stringResource(R.string.turn, currentPlayer)
    }
    val color = when {
        winner != null -> playerColor(winner)
        isDraw -> MaterialTheme.colorScheme.onSurfaceVariant
        else -> playerColor(currentPlayer)
    }
    Surface(
        shape = RoundedCornerShape(50),
        color = color.copy(alpha = 0.15f)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = color
        )
    }
}

@Composable
fun PlayAgainButton(onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.height(56.dp)) {
        Text(text = stringResource(R.string.play_again), style = MaterialTheme.typography.titleMedium)
    }
}

// 3 rows of 3 cells on a rounded background
@Composable
fun Board(
    board: List<String>,
    isGameOver: Boolean,
    onCellClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .aspectRatio(1f)
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(24.dp))
            .padding(8.dp)
    ) {
        for (row in 0 until 3) {
            Row(modifier = Modifier.weight(1f)) {
                for (col in 0 until 3) {
                    val index = row * 3 + col
                    // What TalkBack reads, e.g. "Row 1, column 2: X"
                    val cellText = if (board[index] == "") stringResource(R.string.empty_cell) else board[index]
                    val description = stringResource(R.string.cell_description, row + 1, col + 1, cellText)
                    Cell(
                        value = board[index],
                        description = description,
                        // Only empty cells in a running game can be tapped
                        enabled = board[index] == "" && !isGameOver,
                        onClick = { onCellClick(index) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun Cell(
    value: String,
    description: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(6.dp)
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(16.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center
    ) {
        if (value != "") {
            Text(
                text = value,
                // The cell description already says X or O, so TalkBack skips this text
                modifier = Modifier.clearAndSetSemantics { },
                fontSize = 56.sp,
                fontWeight = FontWeight.Bold,
                color = playerColor(value)
            )
        }
    }
}

// X is indigo, O is coral red
fun playerColor(player: String): Color = if (player == "X") XColor else OColor

@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
fun GameContentPreview() {
    TicTacToeTheme {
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
