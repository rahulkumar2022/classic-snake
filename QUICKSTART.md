# Quick Start Guide

Get Classic Snake running in 5 minutes!

## Prerequisites Check

- [ ] Android Studio installed (Hedgehog 2023.1.1+)
- [ ] JDK 17 installed
- [ ] Android device or emulator (API 21+)

## Step-by-Step Setup

### 1. Open the Project

```bash
# Open Android Studio
# Click "Open" or File > Open
# Navigate to: /Users/rahulgupta/Desktop/Android App/ClassicSnake
# Click "OK"
```

### 2. Sync Dependencies

Android Studio will automatically:

- Download Gradle dependencies
- Sync project files
- Index the codebase

**Wait for "Gradle Build Finished" in the bottom status bar.**

### 3. Build the Project

```bash
# Option A: Using Gradle wrapper
./gradlew build

# Option B: Using Android Studio
# Build > Make Project (Ctrl+F9 / Cmd+F9)
```

### 4. Run on Device

**Using Physical Device:**

1. Enable Developer Options on your Android device
2. Enable USB Debugging
3. Connect via USB
4. Click Run (green play button) or Shift+F10

**Using Emulator:**

1. Tools > Device Manager
2. Create Virtual Device (if none exists)
   - Select device: Pixel 6
   - Select system image: API 34
3. Click Run (green play button) or Shift+F10

### 5. Start Playing!

1. App launches on Home screen
2. Tap **PLAY** to start game
3. Swipe to control the snake
4. Eat food (red squares) to grow
5. Avoid walls and yourself!

## First-Time Setup Tips

### Configure Settings

Before playing, customize your experience:

1. Tap **SETTINGS** on home screen
2. Choose your grid size:
   - Small (15x15) - Easier
   - Medium (20x20) - Default
   - Large (25x25) - Challenging
3. Select game speed:
   - Easy - Slower, good for learning
   - Normal - Classic speed
   - Hard - Fast-paced action
4. Toggle wrap-around mode
5. Enable/disable on-screen controls

### Learn the Basics

Tap **HOW TO PLAY** for:

- Objective explanation
- Control methods
- Game rules
- Scoring system
- Pro tips

## Troubleshooting

### Gradle Sync Failed

```bash
# Clean and rebuild
./gradlew clean
./gradlew build

# Or in Android Studio
Build > Clean Project
Build > Rebuild Project
```

### App Won't Run

**Check device compatibility:**

- Minimum: Android 5.0 (API 21)
- Target: Android 14 (API 34)

**Check Android Studio:**

- Update to latest stable version
- Invalidate Caches: File > Invalidate Caches > Restart

### Hilt Errors

Ensure these are correct:

1. `SnakeApplication` in AndroidManifest.xml
2. `@HiltAndroidApp` on Application class
3. `@AndroidEntryPoint` on MainActivity

### Build Errors

```bash
# Check Java version
java -version  # Should be 17

# Update Gradle wrapper
./gradlew wrapper --gradle-version=8.2

# Clear Gradle cache
rm -rf ~/.gradle/caches/
./gradlew build --refresh-dependencies
```

## Running Tests

### Unit Tests

```bash
# All tests
./gradlew test

# Specific test
./gradlew test --tests GameEngineTest

# With results
./gradlew test --info
```

### See Test Results

After running tests:

```
app/build/reports/tests/testDebugUnitTest/index.html
```

Open this file in a browser for detailed results.

## Development Workflow

### Making Changes

1. **Edit Code**

   - Modify files in Android Studio
   - Code auto-formats on save

2. **Run Tests**

   ```bash
   ./gradlew test
   ```

3. **Build & Run**

   - Click Run button
   - Or: `./gradlew installDebug`

4. **Debug**
   - Set breakpoints in code
   - Click Debug button (Shift+F9)

### Hot Reload (Compose)

Compose supports live updates:

1. Run app in debug mode
2. Make UI changes
3. Press Ctrl+Shift+F9 (Cmd+Shift+F9)
4. Changes reflect immediately!

## Project Structure Overview

```
ClassicSnake/
├── app/src/main/java/.../classicsnake/
│   ├── data/          # Models and repositories
│   ├── game/          # GameEngine (core logic)
│   ├── ui/            # Screens and ViewModels
│   ├── utils/         # Utilities (sound, etc.)
│   └── di/            # Dependency injection
├── app/src/test/      # Unit tests
├── README.md          # Full documentation
├── ARCHITECTURE.md    # Architecture guide
└── CONTRIBUTING.md    # Contribution guide
```

## Next Steps

### Play the Game

1. Try all difficulty levels
2. Beat your high score
3. Experiment with wrap-around mode

### Explore the Code

1. Read `README.md` for full details
2. Check `ARCHITECTURE.md` for design patterns
3. Review `GameEngine.kt` for game logic

### Contribute

1. Read `CONTRIBUTING.md`
2. Pick an issue or feature
3. Submit a pull request!

## Common Questions

**Q: Can I change the grid size while playing?**  
A: No, restart the game for settings to apply.

**Q: Where is my high score saved?**  
A: Locally in DataStore (survives app restarts).

**Q: How do I share my score?**  
A: Tap "SHARE" on the game over screen.

**Q: Can I play offline?**  
A: Yes! No internet required ever.

**Q: How do I add new features?**  
A: See CONTRIBUTING.md for guidelines.

## Support

- **Issues**: Check GitHub issues
- **Docs**: README.md and ARCHITECTURE.md
- **Code**: Inline KDoc comments

## Performance Tips

### For Best Performance

1. **Use Release Build**

   ```bash
   ./gradlew assembleRelease
   ```

2. **Enable Hardware Acceleration**

   - Should be on by default
   - Check AndroidManifest.xml

3. **Close Background Apps**
   - For smooth gameplay on older devices

### Recommended Devices

- **Minimum**: Android 5.0+, 1GB RAM
- **Recommended**: Android 8.0+, 2GB RAM
- **Optimal**: Android 12+, 4GB+ RAM

## Have Fun!

Enjoy playing Classic Snake! 🐍

---

_For detailed information, see README.md_
