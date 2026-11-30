# Advanced Snake Game

## 1. Project Overview

Advanced Snake Game is a Java-based desktop game developed using JavaFX. The project extends the traditional Snake Game with additional gameplay features, improved code structure, and persistent high-score tracking.
This project focuses on software maintenance, code refactoring, bug fixing, testing, and feature enhancement.

## 2. Technologies Used

- **Java 21** – Main programming language
- **JavaFX 21.0.2** – Graphical user interface
- **Maven** – Project build and dependency management
- **JUnit 5** – Unit testing
- **Git and GitHub** – Version control and collaboration

## 3. Features

### Gameplay
- Control the snake using keyboard arrow keys.
- Collect coins to increase the score.
- Avoid obstacles and collisions.
- Game-over and game-won conditions.
- Pause and resume gameplay.

### Coin System
- Different coin types with different scoring effects.
- Gold, Rainbow, Blue, and Silver coins.
- Polymorphism is used to manage coin-specific effects.

### High Score System
- Automatically tracks the highest score achieved.
- Saves the high score locally between game sessions.
- Loads the saved high score when a new game starts.
- Updates the displayed record when a new high score is achieved.

## 4. Code Improvements

The project includes several code maintenance and refactoring improvements:

- **Code Refactoring** – Improved code encapsulation and simplified game controller logic.
- **Polymorphism** – Used polymorphism to handle different coin types and their scoring effects.
- **Centralised Resource Management** – Centralised coin image management to reduce duplicated code.
- **Bug Fixes** – Fixed issues involving coin generation, obstacle spawning, snake movement, and game reset behaviour.
- **Persistent Data Storage** – Implemented local high-score storage to retain player records between game sessions.
- **Unit Testing** – Added JUnit 5 tests to verify game logic, obstacle behaviour, and high-score management.

## 5. Project Structure

```text
CW2026/
├── src/
│   ├── main/
│   │   ├── java/com/comp2042/
│   │   │   ├── Main.java
|   |   |   ├── MainMenuController.java
|   |   |   ├── ViewManager.java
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
│   │   └── resources/
│   │       └── resources/views/
│   └── test/
│       └── java/com/comp2042/
│           ├── GameTest.java
│           ├── ObstacleTest.java
│           └── HighScoreManagerTest.java
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
└── .mvn/
     ├── maven-wrapper.jar
     ├── maven-wrapper.properties
     └── MavenWrapperDownloader.java
```

## 6. Requirements

- Java Development Kit (JDK) 21
- Maven (or use the included Maven Wrapper)
- A graphical environment that supports JavaFX

## 7. How to Run

Clone the repository:

```bash
git clone https://github.com/gsy611/COMP2042-Snake-Game.git
cd COMP2042-Snake-Game
```

Compile the project:

```bash
./mvnw clean compile
```

Run the game:

```bash
./mvnw javafx:run
```

On Windows, use:

```powershell
mvnw.cmd javafx:run
```

## 8. Running Tests

Run the unit tests with:

```bash
./mvnw test
```

On Linux systems without a graphical display, JavaFX tests may require a virtual display:

```bash
xvfb-run -a ./mvnw clean test
```

## 9. High Score Storage

The high score is stored locally at:

```text
~/.advanced-snake/highscore.txt
```

The saved record is maintained between game sessions and is not reset when starting a new game.

## 10. Testing

The project includes JUnit 5 tests for:

- Game score and difficulty logic.
- Obstacle generation and collision-related position checks.
- High-score loading, saving, and updating.

