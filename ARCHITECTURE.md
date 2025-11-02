# Architecture Documentation

## Overview

Classic Snake follows Clean Architecture principles with MVVM pattern, ensuring separation of concerns, testability, and maintainability.

## Architecture Layers

```
┌─────────────────────────────────────────┐
│          UI Layer (Compose)              │
│  ┌────────────┐      ┌────────────┐    │
│  │  Screens   │◄────►│ViewModels  │    │
│  └────────────┘      └────────────┘    │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│         Domain Layer                     │
│  ┌────────────┐      ┌────────────┐    │
│  │GameEngine  │      │   Models   │    │
│  └────────────┘      └────────────┘    │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│          Data Layer                      │
│  ┌────────────┐      ┌────────────┐    │
│  │Repository  │      │ DataStore  │    │
│  └────────────┘      └────────────┘    │
└─────────────────────────────────────────┘
```

## Layer Details

### UI Layer

**Responsibility**: Display game state and handle user interactions

**Components**:

- **Screens**: Composable functions for each screen (Home, Game, Settings, HowToPlay)
- **ViewModels**: Manage UI state and business logic coordination
- **Navigation**: Jetpack Navigation for screen transitions

**Key Principles**:

- Single source of truth via StateFlow
- Unidirectional data flow
- No business logic in Composables
- ViewModel survives configuration changes

### Domain Layer

**Responsibility**: Pure business logic, platform-independent

**Components**:

- **GameEngine**: Core game loop and rules
- **Models**: Data classes (Position, Direction, GameState, etc.)

**Key Principles**:

- No Android dependencies
- Deterministic behavior
- Fully unit testable
- Immutable state objects

### Data Layer

**Responsibility**: Data persistence and retrieval

**Components**:

- **PreferencesRepository**: DataStore wrapper for settings and high score
- **SoundManager**: Audio and haptic feedback utility

**Key Principles**:

- Expose data as Flow
- Handle errors gracefully
- Single source of truth

## Data Flow

### Game Loop Flow

```
User Input (Swipe/Button)
    ↓
ViewModel.changeDirection()
    ↓
GameEngine.changeDirection()
    ↓
GameEngine.tick() [Coroutine Loop]
    ↓
SnakeGameData (Immutable State)
    ↓
StateFlow emission
    ↓
Compose recomposition
    ↓
UI Update (Canvas redraw)
```

### Settings Flow

```
User Toggle Switch
    ↓
ViewModel.setSetting()
    ↓
PreferencesRepository.setSetting()
    ↓
DataStore write
    ↓
Flow emission
    ↓
ViewModel StateFlow update
    ↓
Compose recomposition
    ↓
UI reflects new setting
```

## State Management

### GameViewModel State

```kotlin
data class GameUiState(
    val gameData: SnakeGameData?,        // Current game snapshot
    val highScore: Int,                   // Persistent high score
    val isNewHighScore: Boolean,          // Achievement flag
    val showControls: Boolean,            // UI preference
    val config: GameConfig                // Game configuration
)
```

**State Sources**:

- `gameData`: From GameEngine.getCurrentState()
- `highScore`: From PreferencesRepository.highScore
- `config`: Combined from multiple DataStore preferences

**State Updates**:

- Immutable updates via `.copy()`
- Emitted through MutableStateFlow
- Collected as StateFlow in UI

### SettingsViewModel State

```kotlin
data class SettingsUiState(
    val gameSpeed: GameSpeed,
    val gridSize: GridSize,
    val wrapAround: Boolean,
    val soundEnabled: Boolean,
    val vibrationEnabled: Boolean,
    val showControls: Boolean
)
```

**State Source**: Combined Flow from PreferencesRepository

## Dependency Injection

### Hilt Setup

**Modules**:

- `AppModule`: Provides singleton dependencies

**Scopes**:

- `@Singleton`: PreferencesRepository, SoundManager
- `@ViewModelScoped`: Automatically managed by Hilt

**Injection Points**:

```kotlin
@HiltAndroidApp
class SnakeApplication : Application()

@AndroidEntryPoint
class MainActivity : ComponentActivity()

@HiltViewModel
class GameViewModel @Inject constructor(...)
```

## Concurrency

### Coroutines Usage

**Game Loop**:

```kotlin
viewModelScope.launch {
    while (gameEngine?.getState() == GameState.RUNNING) {
        val gameData = gameEngine?.tick()
        _uiState.update { it.copy(gameData = gameData) }
        delay(currentTickInterval)
    }
}
```

**Preferences**:

```kotlin
viewModelScope.launch {
    preferencesRepository.setGameSpeed(speed)
}
```

**Scopes**:

- `viewModelScope`: Tied to ViewModel lifecycle, cancels automatically
- `launch`: Fire-and-forget for side effects (save preferences)
- `combine`: Merge multiple Flows into one

## Testing Strategy

### Unit Tests (Pure Kotlin)

**Target**: GameEngine, Models
**Framework**: JUnit 4
**Coverage**:

- Movement logic
- Collision detection
- Food spawning
- Score calculation
- State transitions

### ViewModel Tests (Recommended)

**Target**: GameViewModel, SettingsViewModel
**Framework**: JUnit + Coroutines Test + Turbine
**Coverage**:

- State updates
- Game loop management
- Preference persistence

### UI Tests (Recommended)

**Target**: Composable screens
**Framework**: Espresso + Compose Testing
**Coverage**:

- Navigation flows
- User interactions
- State rendering

## Performance Considerations

### Canvas Rendering

**Optimization**:

- Single Canvas draw call per frame
- Pre-calculate cell size
- Minimal allocations in draw scope
- Use remember for static values

### State Updates

**Optimization**:

- Immutable data structures prevent unnecessary recomposition
- StateFlow conflates rapid updates
- Smart recomposition via Compose compiler

### Memory Management

**Optimization**:

- ViewModels survive configuration changes
- SoundPool for efficient audio
- Coroutines cancel on ViewModel clear

## Error Handling

### DataStore Failures

```kotlin
.catch { exception ->
    if (exception is IOException) {
        emit(emptyPreferences())  // Fallback to defaults
    } else {
        throw exception           // Propagate unexpected errors
    }
}
```

### Game Loop Errors

- GameEngine returns safe state on any error
- ViewModel checks state before operations
- UI handles null states gracefully

## Accessibility

### Compose Semantics

```kotlin
Icon(
    imageVector = Icons.Default.PlayArrow,
    contentDescription = "Play button"  // Screen reader support
)
```

### High Contrast

- Material 3 color system
- Clear visual distinctions (snake, food, background)
- Large touch targets (48dp minimum)

## Extension Points

### Adding New Game Modes

1. Extend `GameConfig` with mode parameter
2. Add mode logic to GameEngine
3. Create new ViewModel for mode-specific state
4. Add mode selection in Settings

### Custom Renderers

1. Create new Composable for rendering
2. Accept `SnakeGameData` parameter
3. Replace `GameBoard` in GameScreen
4. Maintain Canvas API for performance

### Multiplayer (Future)

1. Add `GameEngine` instance per player
2. Network layer via WebSocket/Socket.io
3. Shared state synchronization
4. Conflict resolution strategy

## Best Practices Applied

✅ **Single Responsibility**: Each class has one clear purpose  
✅ **Dependency Inversion**: Depend on abstractions (interfaces/abstract classes)  
✅ **Immutability**: Data classes are immutable, copied for updates  
✅ **Testability**: Pure logic separated from Android framework  
✅ **Reactive Programming**: Flow-based state management  
✅ **Modern Concurrency**: Coroutines over threads  
✅ **Type Safety**: Kotlin's null safety and sealed classes  
✅ **Composition over Inheritance**: Composable functions, not view hierarchies

## Migration Paths

### To Room Database

For persistent game history:

```kotlin
@Entity
data class GameSession(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val score: Int,
    val duration: Long,
    val timestamp: Long
)
```

### To Proto DataStore

For complex preferences:

```protobuf
message GamePreferences {
    int32 high_score = 1;
    GameSpeed speed = 2;
    GridSize grid_size = 3;
    bool wrap_around = 4;
}
```

### To Kotlin Multiplatform

GameEngine is already platform-agnostic:

1. Move GameEngine to `commonMain`
2. Share models across platforms
3. Platform-specific UI (Compose for Android, SwiftUI for iOS)

---

_This architecture is designed to scale from a simple game to a complex application while maintaining clean, testable, and maintainable code._
