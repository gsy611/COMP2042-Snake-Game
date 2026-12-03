# Advanced Snake Game

GitHub Repository:https://github.com/gsy611/COMP2042-Snake-Game.git

A JavaFX desktop Snake game developed for COMP2042. The project extends the classic game with special coins, obstacles, difficulty settings and a persistent high score. The coursework focus is software maintenance: **bug fixing, refactoring, testing and documentation**.

## Contents

1. [Key Changes](#1-key-changes)
2. [Features](#2-features)
3. [Documentation](#3-documentation)
4. [Project Structure](#4-project-structure)
5. [Requirements](#5-requirements)
6. [How to Run](#6-how-to-run)
7. [Controls](#7-controls)
8. [Testing](#8-testing)
9. [High Score Storage](#9-high-score-storage)

---

## 1. Key Changes

### 1.1 Bug fixes

| Area | Problem in the original code | Fix |
|---|---|---|
| Rainbow coin | Shared random value `1` with the gold coin, so it **never spawned** | Gets its own value (`ran == 2`) |
| Obstacle placement | X coordinate was `nextInt(x) + 1`, so obstacles could fall **outside the grid** and never appear in column 0 | Coordinates now use `nextInt(x)` |
| Obstacle placement | New obstacles could land on **existing obstacles** | Occupied cells are excluded |
| Obstacle generation | Random retry loop could **run forever** on a nearly full grid; the 50-obstacle limit was off by one | Picks from a list of free cells; total capped at 50 (`>= 50`); `newObstacles` returns the number actually added |
| Coin generation | Random retry loop could **hang** when no cell was free | Picks from free cells; `Coin.hasAvailablePosition(...)` is checked first, and the game ends as won when the board is full |
| Silver coin | Win target reduced by `amount - 1`, so the **win condition was wrong** | Reduced by exactly the number of obstacles added |
| Reset | Win target was **not reset** between games | `resetScore()` restores `maxScore` |
| Reset | New snake and coin were created **before obstacles were cleared**, so they could spawn on old obstacles | Obstacles are cleared first |
| Controls | Pressing **DOWN while moving UP** reversed the snake (faulty direction check) | Each direction rejects only its opposite |
| Pause / game over | Pause and end-of-game handling stopped the loop inconsistently | Added a `paused` flag and a single `stopAnimation()` |

### 1.2 Refactoring

| Change | Details |
|---|---|
| **Polymorphism for coins** | The `instanceof` chain in `GameController` was replaced by `Coin.applyEffect(...)`, overridden in `SilverCoin`, `BlueCoin` and `RainbowCoin`. It returns a speed bonus, so adding a coin type no longer touches the controller. |
| **Centralised coin images** | Each coin used to load and expose its own image. The image path is now passed to a `protected Coin(...)` constructor, and `getImage()` and `getPoints()` live in one place. |
| **Encapsulation** | The `public static` direction fields in `GameController` are now `private`. `Obstacle.getObstacles()` and `Snake.getBody()` return copies, so callers cannot modify internal state. |
| **Simpler `GameController`** | Long methods were split into small ones (`handleDirectionKey`, `pauseGame`, `changeScreenSize`, `powerCoin`, `createCoin`, `newCoin`, `reset`). Unused code was removed. |
| **Shared helpers** | The duplicated "is this cell free?" check became `Coin.isPositionAvailable(...)`. `GameView.turnDir` now takes the previous and current direction explicitly. |
| **Build alignment** | JavaFX is pinned to **21.0.2** to match Java 21 (it was 25.0.1). |

### 1.3 New feature: persistent high score

- New class `HighScoreManager` saves the best score to `~/.advanced-snake/highscore.txt`.
- The record is loaded when the game starts and shown in a new "High Score" label.
- It updates immediately when beaten, and survives restarts (`TAB`) and new sessions.
- A missing or corrupt file is treated as 0, and I/O errors do not crash the game.

### 1.4 Testing

23 JUnit 5 tests were added (none existed before):

| Test class | Tests | Covers |
|---|---|---|
| `GameTest` | 6 | Initial score, adding and resetting points, win condition, difficulty settings, cell size |
| `ObstacleTest` | 9 | Obstacle count and 50-obstacle limit, no overlapping or duplicate obstacles, reset, coin placement (inside grid, not on snake or obstacles) |
| `HighScoreManagerTest` | 8 | Missing or invalid file returns 0, saving, update only when higher, persistence across manager instances, negative score rejected |

### 1.5 Documentation

- Javadoc comments on every class, constructor, method and key field.
- A UML class diagram generated from the final code (see [Documentation](#3-documentation)).

---

## 2. Features

**Gameplay:** steer with the arrow keys, collect coins, avoid obstacles and walls, pause and resume, restart, full-screen mode, game-over and game-won screens.

**Difficulty:** the game model supports Easy (borders wrap), Normal and Hard (faster); the main menu currently starts a Normal game.

**Coins**

| Coin | Effect |
|---|---|
| Normal (red) | 5 points |
| Gold | 15 points |
| Rainbow | Speeds up the game until the next coin is eaten |
| Blue | Snake passes through borders until the next coin is eaten |
| Silver | Adds new obstacles (maximum 50 on the board) |

---

## 3.Implemented but Not Working Properly

All implemented features have been tested under the available testing conditions. During development, several issues were identified and fixed, including problems with coin generation, obstacle placement, collision handling, game state management, and score calculation.No major known issues remain in the final submission. However, minor unexpected behaviour may still occur in situations that have not been fully tested.

## 4. Features Not Implemented

All planned features and extensions selected for the final submission have been implemented.The difficulty is just increased simply by adding obstacles and raising the speed.

## 5.New Java Classes

| Class | Location | Purpose |
|---|---|---|
| `HighScoreManager` | `src/main/java/com/comp2042/HighScoreManager.java` | Manages persistent high score storage by saving and loading the player's highest score across game sessions. |

### 6.Modified Java Classes

The following existing Java classes were modified to fix bugs, improve code structure, and implement new functionality.

| Class | Location | Changes |
|---|---|---|
| `BlueCoin` | `src/main/java/com/comp2042/BlueCoin.java` | Updated the implementation of the BlueCoin special effect. |
| `Coin` | `src/main/java/com/comp2042/Coin.java` | Centralised shared coin properties and image management, and introduced common methods to support polymorphism. |
| `Game` | `src/main/java/com/comp2042/Game.java` | Improved game logic, score calculation, and game reset handling. |
| `GameController` | `src/main/java/com/comp2042/GameController.java` | Refactored game control logic, simplified methods, and used polymorphism to handle different coin effects. |
| `GameView` | `src/main/java/com/comp2042/GameView.java` | Improved snake direction handling and game animation management. |
| `GoldCoin` | `src/main/java/com/comp2042/GoldCoin.java` | Updated the implementation of GoldCoin behaviour. |
| `Main` | `src/main/java/com/comp2042/Main.java` | Updated the JavaFX application entry point. |
| `MainMenuController` | `src/main/java/com/comp2042/MainMenuController.java` | Updated main menu control and related functionality. |
| `Obstacle` | `src/main/java/com/comp2042/Obstacle.java` | Improved obstacle generation, coordinate calculation, and position validation to prevent overlapping and infinite generation loops. |
| `RainbowCoin` | `src/main/java/com/comp2042/RainbowCoin.java` | Fixed RainbowCoin generation and improved its special effect implementation. |
| `SilverCoin` | `src/main/java/com/comp2042/SilverCoin.java` | Corrected SilverCoin score calculation and improved obstacle-related behaviour. |
| `Snake` | `src/main/java/com/comp2042/Snake.java` | Improved direction state management, movement logic, and encapsulation. |
| `ViewManager` | `src/main/java/com/comp2042/ViewManager.java` | Updated view management and JavaFX layout handling. |

## 7.Unexpected Problems

**Java and JavaFX Version Compatibility**

During development, a Java class file version compatibility issue occurred because the project was configured with incompatible Java and JavaFX versions. This was resolved by aligning the JavaFX dependency with the required Java version.

**Obstacle Generation**

The original random retry approach could potentially run indefinitely when the board had insufficient free cells. This was addressed by improving position validation and limiting obstacle generation to the available board capacity.

**Coin Generation**

The original coin generation logic could enter an infinite retry loop when valid positions were difficult to find. This was resolved by improving position availability checks and preventing invalid generation attempts.

## 8. Documentation

### Javadoc

Every class and member in `src/main/java/com/comp2042/` is documented. To browse the generated HTML, open `JavaDoc/index.html` in a browser.

### Class diagram

Generated from the compiled classes, so the members match the final code. It shows inheritance, composition, aggregation, association and dependencies.

![Class diagram](class-diagram/snake-class-diagram.png)

Vector version: `class-diagram/snake-class-diagram.svg`. Source: `class-diagram/snake-class-diagram.puml` (PlantUML).

---

## 9. Project Structure

```text
COMP2042-Snake-Game/
├── class-diagram/              # UML class diagram (png, svg, puml)
├── Javadoc/               # Generated Javadoc (open index.html)
├── src/
│   ├── main/
│   │   ├── java/com/comp2042/
│   │   │   ├── Main.java
│   │   │   ├── MainMenuController.java
│   │   │   ├── ViewManager.java
│   │   │   ├── Game.java
│   │   │   ├── GameController.java
│   │   │   ├── GameView.java
│   │   │   ├── Snake.java
│   │   │   ├── Coin.java
│   │   │   ├── GoldCoin.java
│   │   │   ├── RainbowCoin.java
│   │   │   ├── BlueCoin.java
│   │   │   ├── SilverCoin.java
│   │   │   ├── Obstacle.java
│   │   │   └── HighScoreManager.java
│   │   └── resources/resources/views/
│   └── test/java/com/comp2042/
│       ├── GameTest.java
│       ├── ObstacleTest.java
│       └── HighScoreManagerTest.java
├── pom.xml
├── mvnw / mvnw.cmd
├── README.md
├── Demo.mp4
├── Design.pdf


```

---

## 10. Requirements

- JDK 21
- Maven (or the included Maven Wrapper)
- A graphical environment that supports JavaFX

## 11. How to Run

```bash
git clone https://github.com/gsy611/COMP2042-Snake-Game.git
cd COMP2042-Snake-Game
./mvnw clean compile
./mvnw javafx:run
```

On Windows use `mvnw.cmd` instead of `./mvnw`.

## 12. Controls

| Key | Action |
|---|---|
| Arrow keys | Steer (the first press starts the game) |
| `P` | Pause / resume |
| `TAB` | Restart |
| `+` | enlarge subtitle |
| `-` | shrink subtitle|
| `ESC` | Back to the main menu |

## 13. Testing Results

```bash
./mvnw test
```

On Linux without a display, use a virtual display:

```bash
xvfb-run -a ./mvnw clean test
```

Obstacle Limit Test;

```bash
./mvnw test -Dtest=ObstacleTest#testMaximumObstacleLimit
```

The chessboard is full Test:

```bash
./mvnw test -Dtest="ObstacleTest#testMaximumObstacleLimit+testNoAvailablePositionWhenBoardIsFull"
```


A total of 23 JUnit 5 tests were added to verify the correctness of the game logic and newly implemented features.

The tests cover:

- Game scoring, win conditions, and difficulty settings.
- Obstacle generation, placement, and collision-related conditions.
- Maximum obstacle limit and prevention of overlapping positions.
- High score saving, loading, and persistence across sessions.
- Handling of missing, invalid, and negative high score values.

**Test Execution**

Run the tests using:

```bash
./mvnw test
```

All 23 tests passed without failures.

## 9. High Score Storage

The high score is stored at `~/.advanced-snake/highscore.txt`. It is kept between sessions and is not reset when a new game starts.
