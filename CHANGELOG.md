# Changelog

All notable changes to the Classic Snake project will be documented in this file.

## [1.0.1] - 2025-11-01

### Fixed

- **Game Over Dialog Score Display**: Score is now correctly captured and displayed in the game over popup
- **Dialog Button Layout**: Completely redesigned button placement for better UX
- **Dialog Aesthetics**: Improved visual design with better spacing, icons, and Material Design 3 components

### Improved - Game Over Dialog

- ✨ Added trophy icon for new high scores
- 📊 Score displayed in a prominent card with better typography
- ⭐ High score comparison shown with star icon
- 🎉 Celebratory message for new high scores
- 🎨 Better button hierarchy:
  - Primary action: "PLAY AGAIN" (filled button, full width)
  - Secondary actions: "SHARE" and "HOME" (outlined buttons, side-by-side)
- 🖼️ All buttons now have icons for better visual clarity
- 📱 Improved spacing and alignment for better mobile UX

### Improved - Pause Dialog

- ⏸️ Added pause icon in title
- 📊 Current score displayed in a card
- 🎨 Consistent button styling with game over dialog
- 🎯 Clear visual hierarchy (Resume = primary, Home = secondary)

### Technical

- Migrated from KAPT to KSP for faster builds and better compatibility
- Fixed adaptive icon resources for API 21+ support
- Fixed Flow combine type inference issues in ViewModels

## [1.0.0] - 2025-11-01

### Added

- Initial release of Classic Snake game
- MVVM architecture with Jetpack Compose
- Hilt dependency injection
- DataStore for persistence
- Swipe gestures and on-screen controls
- Multiple difficulty levels and grid sizes
- Comprehensive test suite
- Full documentation (README, ARCHITECTURE, CONTRIBUTING, QUICKSTART)

### Features

- Classic snake gameplay mechanics
- Persistent high score tracking
- Customizable settings (speed, grid size, wrap-around mode)
- Pause/Resume functionality
- Score sharing
- Haptic feedback
- Dark mode support
- Fully offline gameplay
