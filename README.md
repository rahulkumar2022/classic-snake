# Classic Snake Game for Android

A fully-featured, production-ready Classic Snake game built with modern Android development best practices using Kotlin and Jetpack Compose.

## 🎮 Features

### Core Gameplay

- **Classic Snake Mechanics**: Smooth snake movement on a grid-based board
- **Food System**: Randomly spawned food that makes the snake grow
- **Collision Detection**: Wall and self-collision with customizable wrap-around mode
- **Score Tracking**: Real-time score display with persistent high score
- **Multiple Difficulty Levels**: Easy, Normal, and Hard speed presets
- **Customizable Grid Sizes**: Small (15x15), Medium (20x20), and Large (25x25)

### Controls

- **Swipe Gestures**: Intuitive swipe-to-move controls
- **On-Screen Arrows**: Optional directional buttons for alternative control
- **Smart Input**: Prevents invalid 180° direction reversals
- **Input Queuing**: Smooth direction changes without missed inputs

### User Experience

- **Pause/Resume**: Full game state management
- **Game Over Flow**: Clear end-game screen with restart and share options
- **Settings Persistence**: All preferences saved using DataStore
- **Haptic Feedback**: Vibration on food consumption and game over (toggleable)
- **How to Play**: Comprehensive instructions for new players
- **Dark Mode Support**: Material Design 3 theming

### Technical Features

- **Fully Offline**: No network requirements or analytics
- **Lightweight**: Minimal dependencies and optimized performance
- **Production-Ready**: Clean architecture, testable code, and comprehensive error handling
- **Accessibility**: Content descriptions and high-contrast UI

## 🏗️ Architecture

### Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Dependency Injection**: Hilt
- **Persistence**: DataStore (Preferences)
- **Concurrency**: Coroutines + StateFlow
- **Navigation**: Jetpack Navigation Compose
- **Testing**: JUnit, MockK, Turbine

### Project Structure

```
app/src/main/java/com/synergeticsciences/classicsnake/
├── data/
│   ├── models/          # Data classes and enums
│   │   ├── Position.kt
│   │   ├── Direction.kt
│   │   ├── GameState.kt
│   │   ├── GameConfig.kt
│   │   └── SnakeGameData.kt
│   └── repository/      # Data persistence
│       └── PreferencesRepository.kt
├── game/
│   └── GameEngine.kt    # Pure Kotlin game logic
├── ui/
│   ├── navigation/      # Navigation setup
│   │   ├── Screen.kt
│   │   └── NavGraph.kt
│   ├── screens/         # Composable screens
│   │   ├── HomeScreen.kt
│   │   ├── GameScreen.kt
│   │   ├── SettingsScreen.kt
│   │   └── HowToPlayScreen.kt
│   ├── viewmodel/       # ViewModels
│   │   ├── GameViewModel.kt
│   │   └── SettingsViewModel.kt
│   └── theme/           # UI theming
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── utils/
│   └── SoundManager.kt  # Sound and haptic feedback
├── di/
│   └── AppModule.kt     # Hilt dependency injection
├── SnakeApplication.kt  # Application class
└── MainActivity.kt      # Entry point
```

## 🎯 GameEngine Design

The `GameEngine` is the heart of the game logic, designed as a pure Kotlin class with zero Android dependencies for maximum testability:

### Key Responsibilities

- **State Management**: Maintains snake position, direction, food location, and score
- **Movement Logic**: Calculates next position based on current direction
- **Collision Detection**: Checks for wall hits, self-collision, and food consumption
- **Food Spawning**: Randomly places food in empty cells
- **Deterministic Behavior**: All game logic is predictable and testable

### API

```kotlin
class GameEngine(config: GameConfig) {
    fun reset()                           // Reset to initial state
    fun start()                           // Start/resume game
    fun pause()                           // Pause game
    fun changeDirection(Direction): Boolean  // Change snake direction
    fun tick(): SnakeGameData            // Advance game by one frame
    fun getCurrentState(): SnakeGameData // Get current game snapshot
    fun isCollision(Position): Boolean   // Check collision at position
}
```

### Immutable State

The engine returns `SnakeGameData` - an immutable snapshot of the game state:

```kotlin
data class SnakeGameData(
    val snake: List<Position>,
    val food: Position,
    val direction: Direction,
    val score: Int,
    val state: GameState,
    val gridWidth: Int,
    val gridHeight: Int
)
```

## 🎨 UI Components

### Home Screen

- Play button to start new game
- Settings navigation
- How to Play guide
- High score display

### Game Screen

- Canvas-based grid rendering
- Real-time score display
- Pause button in app bar
- Swipe gesture detection
- Optional on-screen arrow controls
- Pause dialog with Resume/Home options
- Game Over dialog with Play Again/Share/Home options

### Settings Screen

- Grid size selection (Small/Medium/Large)
- Speed preset selection (Easy/Normal/Hard)
- Wrap-around mode toggle
- On-screen controls toggle
- Sound effects toggle
- Vibration toggle

### How to Play Screen

- Game objective
- Control instructions
- Rules explanation
- Scoring system
- Tips and strategies

## 🔄 Game Loop

The game loop runs in a coroutine managed by `GameViewModel`:

1. **Initialization**: GameEngine created with user preferences
2. **Start**: User taps Play, state changes to RUNNING
3. **Tick Loop**: Coroutine repeatedly calls `tick()` at speed-based interval
4. **State Updates**: Each tick produces new `SnakeGameData` emitted via StateFlow
5. **UI Render**: Compose recomposes based on state changes
6. **Input Handling**: Direction changes queued and applied next tick
7. **Game Over**: Loop stops, high score updated if beaten

## 🧪 Testing

### Unit Tests

Comprehensive test coverage for game logic:

- **GameEngineTest**: Core gameplay mechanics
  - Movement and direction changes
  - Food consumption and growth
  - Collision detection (wall and self)
  - Wrap-around mode behavior
  - Score tracking
  - State transitions
- **PositionTest**: Position math and wrapping
- **DirectionTest**: Direction validation and opposite detection

### Running Tests

```bash
# Run all unit tests
./gradlew test

# Run specific test class
./gradlew test --tests GameEngineTest

# Run with coverage
./gradlew testDebugUnitTest jacocoTestReport
```

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Android SDK with API 34
- Minimum device: Android 5.0 (API 21)

### Setup

1. **Clone or open the project**

   ```bash
   cd "/Users/rahulgupta/Desktop/Android App/ClassicSnake"
   ```

2. **Sync Gradle dependencies**

   - Open in Android Studio
   - Wait for Gradle sync to complete
   - All dependencies will be downloaded automatically

3. **Build the project**

   ```bash
   ./gradlew build
   ```

4. **Run on device/emulator**

   ```bash
   ./gradlew installDebug
   ```

   Or use Android Studio's Run button (Shift+F10)

### First Run

On first launch, the app will:

- Initialize DataStore with default preferences
- Show the Home screen
- Display high score as 0

Navigate to Settings to customize:

- Grid size
- Game speed
- Wrap-around mode
- Controls visibility
- Sound and haptic feedback

## 🎮 How to Play

1. **Start**: Tap "PLAY" on the home screen
2. **Control**: Swipe in any direction or use on-screen arrows
3. **Objective**: Eat red food to grow and increase score
4. **Avoid**: Don't hit walls (unless wrap mode enabled) or yourself
5. **Pause**: Tap pause button in top bar
6. **Restart**: After game over, tap "PLAY AGAIN" or return home

## ⚙️ Configuration

### Game Settings

**Grid Size**

- Small: 15x15 cells
- Medium: 20x20 cells (default)
- Large: 25x25 cells

**Speed**

- Easy: 200ms per tick
- Normal: 150ms per tick (default)
- Hard: 100ms per tick

**Gameplay Options**

- Wrap Around: Snake wraps to opposite edge instead of wall collision
- Show Controls: Display on-screen arrow buttons

**Audio & Haptics**

- Sound Effects: Enable/disable sound (currently haptic-only)
- Vibration: Enable/disable haptic feedback

### Persistence

All settings and high score are persisted using DataStore and survive:

- App restarts
- Device reboots
- App updates

Data location: `/data/data/com.synergeticsciences.classicsnake/files/datastore/game_preferences.preferences_pb`

## 🔧 Customization

### Adding Difficulty Levels

Edit `GameSpeed` enum in `GameConfig.kt`:

```kotlin
enum class GameSpeed(val tickIntervalMs: Long, val displayName: String) {
    EASY(200L, "Easy"),
    NORMAL(150L, "Normal"),
    HARD(100L, "Hard"),
    EXTREME(50L, "Extreme")  // Add new level
}
```

### Changing Score Values

Modify `GameConfig` default:

```kotlin
data class GameConfig(
    // ...
    val pointsPerFood: Int = 20,  // Change from 10 to 20
)
```

### Custom Grid Sizes

Add to `GridSize` enum:

```kotlin
enum class GridSize(val width: Int, val height: Int, val displayName: String) {
    SMALL(15, 15, "Small"),
    MEDIUM(20, 20, "Medium"),
    LARGE(25, 25, "Large"),
    HUGE(30, 30, "Huge")  // Add new size
}
```

### Adding Sound Files

1. Add sound files to `res/raw/`
2. Load in `SoundManager.init()`:
   ```kotlin
   private val eatSoundId = soundPool.load(context, R.raw.eat_sound, 1)
   ```
3. Play in appropriate methods:
   ```kotlin
   fun playEatSound() {
       if (soundEnabled) {
           soundPool.play(eatSoundId, 1f, 1f, 1, 0, 1f)
       }
   }
   ```

## 📱 Supported Devices

- **Phones**: Portrait and landscape orientations
- **Tablets**: Optimized for larger screens
- **Foldables**: Adapts to different screen sizes
- **API Levels**: 21 (Android 5.0) to 34 (Android 14)

## 🐛 Troubleshooting

### Gradle Sync Issues

```bash
# Clean and rebuild
./gradlew clean build

# Invalidate caches in Android Studio
File > Invalidate Caches > Invalidate and Restart
```

### Hilt Errors

- Ensure `SnakeApplication` is registered in `AndroidManifest.xml`
- Check `@HiltAndroidApp` annotation on Application class
- Verify `@AndroidEntryPoint` on MainActivity

### Canvas Not Rendering

- Check Compose version compatibility
- Verify hardware acceleration is enabled
- Test on different device/emulator

## 🚧 Future Enhancements

Potential features for future versions:

- [ ] Progressive difficulty (speed increases with score)
- [ ] Multiple snake skins/themes
- [ ] Obstacle-based levels
- [ ] Local leaderboard (top 10 scores with Room)
- [ ] Power-ups (slow-down, invincibility, etc.)
- [ ] Achievements system
- [ ] Color customization
- [ ] Sound effects with actual audio files
- [ ] Landscape-optimized layout
- [ ] Widget for quick play

## 📄 License

This is a learning/portfolio project. Feel free to use as a reference or starting point for your own projects.

## 🙏 Acknowledgments

- Material Design 3 for UI components
- Android Jetpack for modern Android development
- Kotlin Coroutines for elegant concurrency

## 📞 Support

For issues or questions:

1. Check existing GitHub issues
2. Review the How to Play screen in the app
3. Examine unit tests for usage examples
4. Read inline KDoc documentation in source files

---

**Built with ❤️ using Kotlin and Jetpack Compose**

_Version 1.0 - November 2025_
