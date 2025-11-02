package com.synergeticsciences.classicsnake.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.synergeticsciences.classicsnake.data.models.GameSpeed
import com.synergeticsciences.classicsnake.data.models.GridSize
import com.synergeticsciences.classicsnake.ui.viewmodel.SettingsViewModel

/**
 * Settings screen for game configuration.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Grid Size
            SettingsSection(title = "Grid Size") {
                GridSize.values().forEach { size ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = uiState.gridSize == size,
                            onClick = { viewModel.setGridSize(size) }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${size.displayName} (${size.width}x${size.height})",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
            
            Divider()
            
            // Game Speed
            SettingsSection(title = "Game Speed") {
                GameSpeed.values().forEach { speed ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = uiState.gameSpeed == speed,
                            onClick = { viewModel.setGameSpeed(speed) }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = speed.displayName,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
            
            Divider()
            
            // Gameplay Options
            SettingsSection(title = "Gameplay") {
                SwitchPreference(
                    title = "Wrap Around Mode",
                    description = "Snake wraps to opposite side instead of hitting walls",
                    checked = uiState.wrapAround,
                    onCheckedChange = { viewModel.setWrapAround(it) }
                )
            }
            
            Divider()
            
            // Controls
            SettingsSection(title = "Controls") {
                SwitchPreference(
                    title = "Show Arrow Buttons",
                    description = "Display on-screen directional buttons",
                    checked = uiState.showControls,
                    onCheckedChange = { viewModel.setShowControls(it) }
                )
            }
            
            Divider()
            
            // Audio & Haptics
            SettingsSection(title = "Audio & Haptics") {
                SwitchPreference(
                    title = "Sound Effects",
                    description = "Play sound effects during gameplay",
                    checked = uiState.soundEnabled,
                    onCheckedChange = { viewModel.setSoundEnabled(it) }
                )
                
                SwitchPreference(
                    title = "Vibration",
                    description = "Haptic feedback for game events",
                    checked = uiState.vibrationEnabled,
                    onCheckedChange = { viewModel.setVibrationEnabled(it) }
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Info card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Note",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Changes to grid size and speed will apply to new games.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        content()
    }
}

@Composable
fun SwitchPreference(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

