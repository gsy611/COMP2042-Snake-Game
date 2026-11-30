package com.comp2042;
import java.io.IOException;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Random;

/**
 * Game loop and keyboard handler.
 *
 * <p>A {@link Timeline} ticks {@link #updateGame()}, which moves the snake, resolves coin pickups,
 * updates the high score and asks the {@link GameView} to redraw. Keys: arrows steer, {@code P}
 * pauses, {@code TAB} restarts, {@code +}/{@code -} toggle full screen, {@code ESC} returns to the menu.
 */
public class GameController {
    /**
     * The snake.
     */
    private Snake snek;
    /**
     * The current coin.
     */
    private Coin coin;
    /**
     * View that draws the game.
     */
    private GameView gameView;
    /**
     * Game state and settings.
     */
    private Game game;
    /**
     * Game window (for full-screen mode).
     */
    private Stage stage;
    /**
     * Obstacles on the grid.
     */
    private Obstacle obstacle;
    /**
     * Persists the high score.
     */
    private final HighScoreManager highScoreManager;
    /**
     * Current direction.
     */
    private KeyCode key = KeyCode.LEFT;
    /**
     * Previous direction, used to choose the corner sprite.
     */
    private KeyCode lastKey = KeyCode.LEFT;
    /**
     * Whether a direction change was already accepted during this tick.
     */
    private boolean keyPressed = false;
    /**
     * Whether the game is paused.
     */
    private boolean paused = false;

    /**
     * Creates the controller and prepares the game loop. The loop starts on the first arrow key.
     *
     * @param snek     the snake
     * @param coin     the first coin
     * @param game     game state and settings
     * @param gameView view that draws the game
     * @param obstacle obstacles on the grid
     * @param stage    game window
     */
    public GameController(Snake snek, Coin coin, Game game, GameView gameView, Obstacle obstacle, Stage stage) {
        this.snek = snek;
        this.coin = coin;
        this.gameView = gameView;
        this.game = game;
        this.stage = stage;

        this.obstacle = obstacle;
        this.highScoreManager = new HighScoreManager();
        animation.setCycleCount(Animation.INDEFINITE);
        animation.setRate(game.getSpeed());
    }

    /**
     * Game loop: its rate equals the current speed, i.e. the number of ticks per second.
     */
    private final Timeline animation = new Timeline(
        new KeyFrame(Duration.seconds(1), event -> updateGame())
);

    /**
 * Runs one tick: moves the snake, handles a eaten coin (score, effect, next coin or win), stops the
 * loop when the snake dies, and redraws the view.
 */
private void updateGame() {
    // Stop the game if the snake is already dead.
    if (snek.getDead()) {
        stopAnimation();
        gameView.gameOver(snek);
        return;
    }

    moveSnake();

    // Check whether the snake has eaten the coin.
    if (!snek.getDead() && snek.ateCoin(coin)) {
        powerCoin();
        game.incScore();

        if (game.gameWon()) {
            stopAnimation();
        } else {
            newCoin();
        }
    }

    keyPressed = false;

    if (snek.getDead()) {
        stopAnimation();
    }

    updateGameView();
}

/**
 * Moves the snake one cell in the current direction.
 */
private void moveSnake() {
    if (key == KeyCode.LEFT) {
        snek.move('L');
    } else if (key == KeyCode.RIGHT) {
        snek.move('R');
    } else if (key == KeyCode.UP) {
        snek.move('U');
    } else if (key == KeyCode.DOWN) {
        snek.move('D');
    }
}

/**
 * Redraws the grid and refreshes the game-over, game-won and score displays.
 */
private void updateGameView() {
    gameView.drawGrid(coin, snek, obstacle, gameView.gc);
    gameView.gameWon();
    gameView.gameOver(snek);
    gameView.updateScoreLabel();
}

    /**
     * Stops the game loop.
     */
    private void stopAnimation() {
    animation.stop();
}
    
/**
 * Handles a key press: arrows steer; {@code P} pauses or resumes; {@code TAB} restarts;
 * {@code +}/{@code =} enter and {@code -} leave full screen; {@code ESC} returns to the main menu.
 *
 * @param event the key event
 */
public void handle(KeyEvent event) {
    KeyCode code = event.getCode();
    if (code.isArrowKey()) {
        handleDirectionKey(code);
        return;
    }

    switch (code) {
        case P:
            pauseGame();
            break;

        case TAB:
            reset();
            break;

        case EQUALS:
        case PLUS:
            changeScreenSize(true);
            break;

        case MINUS:
            changeScreenSize(false);
            break;

        case ESCAPE:
            returnToMainMenu();
            break;

        default:
            break;
    }
}

/**
 * Handles an arrow key: starts the loop and accepts at most one non-reversing direction change per
 * tick. Ignored while paused, after the snake has died, or after the game is won.
 *
 * @param code the arrow key
 */
private void handleDirectionKey(KeyCode code) {

    // Ignore direction input while paused or after the game ends.
    if (paused || snek.getDead() || game.gameWon()) {
        return;
    }

    if (code.isArrowKey()) {
        animation.play();
    }

    if (valKey(code) && !keyPressed) {
        lastKey = key;
        key = code;
        keyPressed = true;

        gameView.turnDir(snek, lastKey, key);
    }
}

/**
 * Pauses a running game or resumes a paused one.
 */
private void pauseGame() {

    if (paused) {
        // Resume the game.
        paused = false;
        animation.play();

    } else if (animation.getStatus() == Animation.Status.RUNNING) {
        // Pause the game.
        animation.pause();
        paused = true;
    }
}

/**
 * Switches full-screen mode and scales the view and fonts accordingly.
 *
 * @param fullscreen {@code true} to enter full screen, {@code false} to leave it
 */
private void changeScreenSize(boolean fullscreen) {
    gameView.scaleToFullscreen(fullscreen, stage, obstacle, snek, coin);
    gameView.updateFontSize(fullscreen);
}

/**
 * Closes the game window and shows the main menu again.
 */
private void returnToMainMenu() {
    MainMenuController mainMenuController = new MainMenuController();
    mainMenuController.getViewManager().getPrimaryStage().show();
    mainMenuController.getViewManager().getGameStage().close();
}


    /**
     * Checks that a key is an arrow key that does not reverse the current direction.
     *
     * @param key the pressed key
     * @return {@code true} if the turn is allowed
     */
    private boolean valKey(KeyCode key) {
    if (!key.isArrowKey()) {
        return false;
    }
    if (key == KeyCode.LEFT) {
        return this.key != KeyCode.RIGHT;
    }
    if (key == KeyCode.RIGHT) {
        return this.key != KeyCode.LEFT;
    }
    if (key == KeyCode.UP) {
        return this.key != KeyCode.DOWN;
    }
    if (key == KeyCode.DOWN) {
        return this.key != KeyCode.UP;
    }
    return false;
}

    /**
     * Restarts the game with a new snake and coin and no obstacles. The saved high score is kept.
     */
    private void reset() {

    animation.stop();
    animation.jumpTo(Duration.ZERO);

    paused = false;

    obstacle.reset();

    // Create new game objects.
    snek = new Snake(game.getWidth(), game.getHeight(), game.isNoBorder(), obstacle);
    gameView.resetTurnArray();
    coin = new Coin(game.getWidth(), game.getHeight(), snek, obstacle);
    animation.setRate(game.getSpeed());
    key = KeyCode.LEFT;
    lastKey = KeyCode.LEFT;
    keyPressed = false;
    game.resetScore();

    gameView.gameWon();
    gameView.gameOver(snek);
    gameView.updateScoreLabel();

    gameView.drawGrid(coin, snek, obstacle, gameView.gc);
}

/**
 * Handles the eaten coin: ends any earlier border pass-through, applies the coin's effect, updates the
 * loop speed (base speed plus the coin's bonus), adds its points and updates the high score.
 */    
private void powerCoin() {
    snek.ignoreBorders(false);

    double speedBonus = coin.applyEffect(game, snek, obstacle);

    animation.setRate(game.getSpeed() + speedBonus);

    game.addPoints(coin.getPoints());
    updateHighScore();
}
/**
 * Saves the current points as the new high score if they exceed the record, and updates the label.
 * A failure to write the file is reported on the standard error stream.
 */
private void updateHighScore() {
    try {
        int currentScore = game.getScorePoints();

        if (highScoreManager.updateHighScore(currentScore)) {
            gameView.updateHighScoreLabel(currentScore);
        }

    } catch (IOException e) {
        System.err.println(
                "Failed to save high score: " + e.getMessage()
        );
    }
}

/**
 * Creates the next coin, or finishes the game as won if no free cell is left.
 */
private void newCoin() {

    if (!Coin.hasAvailablePosition(
            game.getWidth(), game.getHeight(), snek, obstacle)) {

        game.finishGame();
        stopAnimation();
        return;
    }

    coin = createCoin();
}

/**
 * Chooses the next coin at random: gold, rainbow, blue and (only while no obstacles exist) silver
 * each with probability 1/12, otherwise a normal coin. Always a normal coin if power-ups are off.
 *
 * @return the new coin
 */
private Coin createCoin() {

    // Power-ups are disabled: create a normal coin
    if (!game.isPowerUp()) {
        return createNormalCoin();
    }

    Random rnd = new Random();
    int ran = rnd.nextInt(12);

    return switch (ran) {
        case 1 -> new GoldCoin(
                game.getWidth(), game.getHeight(), snek, obstacle);

        case 2 -> new RainbowCoin(
                game.getWidth(), game.getHeight(), snek, obstacle);

        case 3 -> new BlueCoin(
                game.getWidth(), game.getHeight(), snek, obstacle);

        case 4 -> obstacle.isEmpty()
                ? new SilverCoin(game.getWidth(), game.getHeight(), snek, obstacle)
                : createNormalCoin();

        default -> createNormalCoin();
    };
}

/**
 * Creates a normal coin.
 *
 * @return the new coin
 */
private Coin createNormalCoin() {
    return new Coin(game.getWidth(), game.getHeight(), snek, obstacle);
}

    


}
