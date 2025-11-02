# Contributing to Classic Snake

Thank you for your interest in contributing! This document provides guidelines and instructions for contributing to the project.

## Development Setup

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Git
- Basic knowledge of Kotlin and Jetpack Compose

### Getting Started

1. **Fork the repository**

   - Click the Fork button on GitHub
   - Clone your fork locally

2. **Open in Android Studio**

   ```bash
   cd ClassicSnake
   ```

   - Open the project in Android Studio
   - Wait for Gradle sync

3. **Create a branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

## Code Style

### Kotlin Conventions

Follow the [official Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html):

- Use 4 spaces for indentation
- Use camelCase for variable names
- Use PascalCase for class names
- Use UPPER_SNAKE_CASE for constants

### Compose Best Practices

```kotlin
// ✅ Good
@Composable
fun GameBoard(
    gameData: SnakeGameData?,
    onDirectionChange: (Direction) -> Unit,
    modifier: Modifier = Modifier
) {
    // Implementation
}

// ❌ Bad
@Composable
fun gameBoard(data: SnakeGameData?, onChange: (Direction) -> Unit) {
    // Missing modifier parameter, inconsistent naming
}
```

### Documentation

- Add KDoc comments for public APIs
- Explain "why" not "what" in comments
- Keep comments up-to-date with code changes

```kotlin
/**
 * Advances the game by one tick.
 * This is the main game loop logic.
 *
 * @return The current game state after the tick
 */
fun tick(): SnakeGameData {
    // Implementation
}
```

## Testing

### Writing Tests

All new features should include tests:

```kotlin
@Test
fun `feature should behave as expected`() {
    // Arrange
    val input = createTestInput()

    // Act
    val result = performAction(input)

    // Assert
    assertEquals(expected, result)
}
```

### Running Tests

```bash
# Run all tests
./gradlew test

# Run specific test class
./gradlew test --tests GameEngineTest

# Run with coverage
./gradlew testDebugUnitTest jacocoTestReport
```

### Test Coverage

Aim for:

- 80%+ coverage for business logic (GameEngine, ViewModels)
- 60%+ coverage for UI components
- 100% coverage for critical paths (collision detection, scoring)

## Pull Request Process

### Before Submitting

1. **Ensure tests pass**

   ```bash
   ./gradlew test
   ```

2. **Check code compiles**

   ```bash
   ./gradlew build
   ```

3. **Verify no lint errors**

   - Check Android Studio's lint panel
   - Fix all errors, minimize warnings

4. **Update documentation**
   - Update README.md if adding features
   - Add/update KDoc comments
   - Update ARCHITECTURE.md for structural changes

### Submitting

1. **Commit your changes**

   ```bash
   git add .
   git commit -m "feat: add feature description"
   ```

   Use conventional commits:

   - `feat:` New feature
   - `fix:` Bug fix
   - `docs:` Documentation changes
   - `refactor:` Code refactoring
   - `test:` Test additions/changes
   - `chore:` Build/tooling changes

2. **Push to your fork**

   ```bash
   git push origin feature/your-feature-name
   ```

3. **Create Pull Request**
   - Go to the original repository
   - Click "New Pull Request"
   - Select your branch
   - Fill out the PR template

### PR Template

```markdown
## Description

Brief description of changes

## Type of Change

- [ ] Bug fix
- [ ] New feature
- [ ] Breaking change
- [ ] Documentation update

## Testing

- [ ] Unit tests added/updated
- [ ] Manual testing completed
- [ ] All tests pass

## Screenshots (if applicable)

Add screenshots for UI changes

## Checklist

- [ ] Code follows project style
- [ ] Self-review completed
- [ ] Comments added where needed
- [ ] Documentation updated
- [ ] No new warnings
```

## Areas for Contribution

### High Priority

- [ ] Progressive difficulty (speed increases with length)
- [ ] Sound effects with actual audio files
- [ ] Landscape mode optimization
- [ ] Additional grid sizes
- [ ] Color themes/skins

### Medium Priority

- [ ] Local leaderboard with Room
- [ ] Power-ups system
- [ ] Achievements
- [ ] Game statistics
- [ ] Multiple game modes

### Low Priority

- [ ] Animations and visual polish
- [ ] Particle effects
- [ ] Background music
- [ ] Widget support
- [ ] Wear OS version

## Code Review

### What We Look For

✅ **Good**

- Clean, readable code
- Appropriate abstraction level
- Follows existing patterns
- Includes tests
- Well-documented

❌ **Avoid**

- Large PRs (split into smaller ones)
- Mixing multiple concerns
- Breaking existing functionality
- Missing tests
- Undocumented public APIs

### Review Process

1. Automated checks run (CI/CD)
2. Code review by maintainer
3. Feedback/requested changes
4. Approval and merge

## Architecture Guidelines

### Adding New Features

1. **Domain Layer**: Start with GameEngine changes if needed
2. **Data Layer**: Add repository methods for persistence
3. **UI Layer**: Create/update ViewModels and Composables
4. **Tests**: Write comprehensive tests

### Modifying GameEngine

GameEngine must remain:

- Platform-independent (no Android imports)
- Deterministic (same input = same output)
- Fully testable
- Immutable state returns

```kotlin
// ✅ Good - pure Kotlin
fun tick(): SnakeGameData {
    // Pure game logic
}

// ❌ Bad - Android dependency
fun tick(context: Context): SnakeGameData {
    // Don't mix concerns
}
```

## Bug Reports

### Reporting Bugs

Use GitHub Issues with this template:

```markdown
**Describe the bug**
Clear description of the issue

**To Reproduce**

1. Go to '...'
2. Click on '...'
3. See error

**Expected behavior**
What should happen

**Screenshots**
If applicable

**Device Info**

- Device: [e.g. Pixel 6]
- Android Version: [e.g. 13]
- App Version: [e.g. 1.0]

**Additional context**
Any other relevant information
```

### Fixing Bugs

1. Create an issue (if not exists)
2. Reference issue in commit: `fix: resolve #123 - description`
3. Add regression test to prevent recurrence

## Feature Requests

### Suggesting Features

Use GitHub Issues with this template:

```markdown
**Feature Description**
Clear description of the feature

**Use Case**
Why is this useful?

**Proposed Solution**
How should it work?

**Alternatives Considered**
Other approaches

**Additional Context**
Mockups, examples, etc.
```

## Questions?

- Open a GitHub Discussion
- Check existing issues/PRs
- Review architecture documentation

## Code of Conduct

### Our Standards

- Be respectful and inclusive
- Accept constructive criticism
- Focus on what's best for the project
- Show empathy towards others

### Unacceptable Behavior

- Harassment or discrimination
- Trolling or insulting comments
- Publishing private information
- Other unprofessional conduct

---

Thank you for contributing to Classic Snake! 🐍
