package com.synergeticsciences.classicsnake.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * How to Play screen with game instructions.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HowToPlayScreen(
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("How to Play") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Objective
            InstructionCard(
                icon = Icons.Default.EmojiEvents,
                title = "Objective",
                description = "Control the snake to eat food and grow longer. Try to beat your high score without crashing!"
            )
            
            // Controls
            InstructionCard(
                icon = Icons.Default.TouchApp,
                title = "Controls",
                description = "Swipe up, down, left, or right to change the snake's direction. You can also use the on-screen arrow buttons (enable in Settings)."
            )
            
            // Rules
            InstructionCard(
                icon = Icons.Default.Rule,
                title = "Rules",
                description = """
                    • The snake moves continuously in the current direction
                    • Eat the red food to grow and gain points
                    • You cannot reverse direction (e.g., can't go left if moving right)
                    • Game ends if you hit a wall or collide with yourself
                    • In Wrap Around mode, the snake appears on the opposite side when crossing edges
                """.trimIndent()
            )
            
            // Scoring
            InstructionCard(
                icon = Icons.Default.Score,
                title = "Scoring",
                description = "You earn 10 points for each food eaten. Your high score is automatically saved and displayed on the home screen."
            )
            
            // Tips
            InstructionCard(
                icon = Icons.Default.Lightbulb,
                title = "Tips",
                description = """
                    • Plan your moves ahead to avoid trapping yourself
                    • Use the edges strategically to navigate tight spaces
                    • Start with Easy speed if you're new to the game
                    • Try different grid sizes to find your preference
                    • Practice makes perfect!
                """.trimIndent()
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onNavigateBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("GOT IT!")
            }
        }
    }
}

@Composable
fun InstructionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

