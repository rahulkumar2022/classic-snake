package com.synergeticsciences.classicsnake.ui.screens

import android.content.Intent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.synergeticsciences.classicsnake.data.models.Direction
import com.synergeticsciences.classicsnake.data.models.GameState
import com.synergeticsciences.classicsnake.ui.viewmodel.GameViewModel
import kotlin.math.abs
import kotlin.math.min

/**
 * Main game screen with canvas rendering and controls.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    onNavigateBack: () -> Unit,
    viewModel: GameViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    
    var showPauseDialog by remember { mutableStateOf(false) }
    var showGameOverDialog by remember { mutableStateOf(false) }
    
    // Show game over dialog when game ends
    LaunchedEffect(uiState.gameData?.state) {
        if (uiState.gameData?.state == GameState.GAME_OVER) {
            showGameOverDialog = true
        }
    }
    
    // Start game on first composition
    LaunchedEffect(Unit) {
        if (uiState.gameData?.state == GameState.IDLE) {
            viewModel.startGame()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Text(
                                text = "Score: ${uiState.gameData?.score ?: 0}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "High: ${uiState.highScore}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        if (uiState.gameData?.state == GameState.RUNNING) {
                            viewModel.pauseGame()
                            showPauseDialog = true
                        } else if (uiState.gameData?.state == GameState.PAUSED) {
                            viewModel.resumeGame()
                        }
                    }) {
                        Icon(
                            if (uiState.gameData?.state == GameState.RUNNING) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = "Pause/Resume"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Game board
                GameBoard(
                    gameData = uiState.gameData,
                    onDirectionChange = { direction ->
                        viewModel.changeDirection(direction)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(8.dp)
                )
                
                // Control buttons
                if (uiState.showControls) {
                    Spacer(modifier = Modifier.height(16.dp))
                    ControlButtons(
                        onDirectionChange = { direction ->
                            viewModel.changeDirection(direction)
                        },
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }
            }
        }
    }
    
    // Pause dialog
    if (showPauseDialog) {
        AlertDialog(
            onDismissRequest = { },
            title = { 
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Pause,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Game Paused",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            text = { 
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Take a break!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    // Show current score
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Current Score:",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = "${uiState.gameData?.score ?: 0}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            },
            confirmButton = {
                // Empty - using custom buttons
            },
            dismissButton = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = {
                            showPauseDialog = false
                            viewModel.resumeGame()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("RESUME")
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    OutlinedButton(
                        onClick = {
                            showPauseDialog = false
                            onNavigateBack()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("BACK TO HOME")
                    }
                }
            }
        )
    }
    
    // Game over dialog
    if (showGameOverDialog) {
        val finalScore = uiState.gameData?.score ?: 0
        val highScore = uiState.highScore
        
        AlertDialog(
            onDismissRequest = { },
            title = { 
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (uiState.isNewHighScore) {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    Text(
                        text = if (uiState.isNewHighScore) "New High Score!" else "Game Over",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            text = { 
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Final Score Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Your Score",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "$finalScore",
                                style = MaterialTheme.typography.displayMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    // High Score Display
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "High Score: $highScore",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    
                    if (uiState.isNewHighScore) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "🎉 Congratulations! 🎉",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            },
            confirmButton = {
                // Empty - we'll use custom buttons below
            },
            dismissButton = {
                // Custom button layout
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Play Again Button (Primary Action)
                    Button(
                        onClick = {
                            showGameOverDialog = false
                            viewModel.resetGame()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("PLAY AGAIN")
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Secondary Actions Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Share Button
                        OutlinedButton(
                            onClick = {
                                val shareIntent = Intent().apply {
                                    action = Intent.ACTION_SEND
                                    putExtra(Intent.EXTRA_TEXT, viewModel.getShareMessage())
                                    type = "text/plain"
                                }
                                context.startActivity(Intent.createChooser(shareIntent, "Share your score"))
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("SHARE")
                        }
                        
                        // Home Button
                        OutlinedButton(
                            onClick = {
                                showGameOverDialog = false
                                onNavigateBack()
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("HOME")
                        }
                    }
                }
            }
        )
    }
}

@Composable
fun GameBoard(
    gameData: com.synergeticsciences.classicsnake.data.models.SnakeGameData?,
    onDirectionChange: (Direction) -> Unit,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    
    var dragStart by remember { mutableStateOf(Offset.Zero) }
    val swipeThreshold = 50f
    
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { offset ->
                        dragStart = offset
                    },
                    onDragEnd = {
                        // Gesture ended, reset
                        dragStart = Offset.Zero
                    }
                ) { change, dragAmount ->
                    val totalDrag = change.position - dragStart
                    
                    if (abs(totalDrag.x) > swipeThreshold || abs(totalDrag.y) > swipeThreshold) {
                        val direction = when {
                            abs(totalDrag.x) > abs(totalDrag.y) -> {
                                if (totalDrag.x > 0) Direction.RIGHT else Direction.LEFT
                            }
                            else -> {
                                if (totalDrag.y > 0) Direction.DOWN else Direction.UP
                            }
                        }
                        onDirectionChange(direction)
                        dragStart = change.position // Reset for next swipe
                    }
                }
            }
    ) {
        gameData?.let { data ->
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                val cellSize = min(size.width / data.gridWidth, size.height / data.gridHeight)
                val boardWidth = cellSize * data.gridWidth
                val boardHeight = cellSize * data.gridHeight
                val offsetX = (size.width - boardWidth) / 2
                val offsetY = (size.height - boardHeight) / 2
                
                // Draw grid background
                drawRect(
                    color = Color(0xFF1A1A1A),
                    topLeft = Offset(offsetX, offsetY),
                    size = Size(boardWidth, boardHeight)
                )
                
                // Draw grid lines
                for (i in 0..data.gridWidth) {
                    drawLine(
                        color = Color(0xFF2A2A2A),
                        start = Offset(offsetX + i * cellSize, offsetY),
                        end = Offset(offsetX + i * cellSize, offsetY + boardHeight),
                        strokeWidth = 1f
                    )
                }
                for (i in 0..data.gridHeight) {
                    drawLine(
                        color = Color(0xFF2A2A2A),
                        start = Offset(offsetX, offsetY + i * cellSize),
                        end = Offset(offsetX + boardWidth, offsetY + i * cellSize),
                        strokeWidth = 1f
                    )
                }
                
                // Draw food
                val foodX = offsetX + data.food.x * cellSize
                val foodY = offsetY + data.food.y * cellSize
                drawRoundRect(
                    color = Color.Red,
                    topLeft = Offset(foodX + cellSize * 0.1f, foodY + cellSize * 0.1f),
                    size = Size(cellSize * 0.8f, cellSize * 0.8f),
                    cornerRadius = CornerRadius(cellSize * 0.3f)
                )
                
                // Draw snake
                data.snake.forEachIndexed { index, position ->
                    val x = offsetX + position.x * cellSize
                    val y = offsetY + position.y * cellSize
                    val color = if (index == 0) Color(0xFF4CAF50) else Color(0xFF8BC34A)
                    
                    drawRoundRect(
                        color = color,
                        topLeft = Offset(x + cellSize * 0.05f, y + cellSize * 0.05f),
                        size = Size(cellSize * 0.9f, cellSize * 0.9f),
                        cornerRadius = CornerRadius(cellSize * 0.2f)
                    )
                }
            }
        }
    }
}

@Composable
fun ControlButtons(
    onDirectionChange: (Direction) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Up button
        IconButton(
            onClick = { onDirectionChange(Direction.UP) },
            modifier = Modifier.size(64.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxSize()
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Default.ArrowUpward,
                        contentDescription = "Up",
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(48.dp)
        ) {
            // Left button
            IconButton(
                onClick = { onDirectionChange(Direction.LEFT) },
                modifier = Modifier.size(64.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Left",
                            modifier = Modifier.size(32.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
            
            // Right button
            IconButton(
                onClick = { onDirectionChange(Direction.RIGHT) },
                modifier = Modifier.size(64.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.ArrowForward,
                            contentDescription = "Right",
                            modifier = Modifier.size(32.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }
        
        // Down button
        IconButton(
            onClick = { onDirectionChange(Direction.DOWN) },
            modifier = Modifier.size(64.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxSize()
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Default.ArrowDownward,
                        contentDescription = "Down",
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

