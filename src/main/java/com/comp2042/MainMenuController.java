package com.comp2042;
import java.io.IOException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
/**
 * FXML controller of the main menu.
 *
 * <p>Starting a game builds the model ({@link Game}, {@link Snake}, {@link Coin}, {@link Obstacle}),
 * the {@link GameView} and the {@link GameController}, and wires them to a new game scene.
 */
public class MainMenuController {

    /**
     * Grid width in cells.
     */
    private static final int X_VALUE = 20;

    /**
     * Grid height in cells.
     */
    private static final int Y_VALUE = 20;

    /**
     * Whether special coins may spawn.
     */
    private static final boolean POWER_UP = true;

    /**
     * Difficulty passed to {@link Game}: normal.
     */
    private static final char DIFFICULTY = 'N';

    /**
     * Scene built by {@link #launchSnake(Stage)}.
     */
    private Scene gameScene;

    /**
     * Application-wide view manager.
     */
    private ViewManager viewManager = Main.getViewManager();

    /**
     * Handles the Start button: creates the game stage and scene, closes the menu and shows the game.
     */
    public void handleStart() {
        viewManager.initGameStage();

        Stage gameStage = viewManager.getGameStage();
        launchSnake(gameStage);
        gameStage.setScene(gameScene);
        viewManager.getPrimaryStage().close();
        gameStage.show();
    }

    /**
     * Builds a new game and stores its scene in {@link #gameScene}.
     *
     * <p>Loads the saved high score (0 if it cannot be read), creates the model, view and controller,
     * registers the controller as the key handler and lays out the canvas and score labels.
     *
     * @param gameStage stage that will display the game (used by the controller for full-screen mode)
     */
    private void launchSnake(Stage gameStage) {
        Game game = new Game(X_VALUE, Y_VALUE, POWER_UP, DIFFICULTY);
        HighScoreManager highScoreManager = new HighScoreManager();
        int highScore = 0;
        try {
            highScore = highScoreManager.loadHighScore();
        } catch (IOException e) {
            System.err.println("Failed to load high score: " + e.getMessage());
        }
        Obstacle obstacle = new Obstacle(game.getWidth(), game.getHeight());
        Snake snek = new Snake(game.getWidth(), game.getHeight(), game.isNoBorder(), obstacle);
        Coin coin = new Coin(game.getWidth(), game.getHeight(), snek, obstacle);

        GameView gameView = new GameView(game);
        GameController controller = new GameController(snek, coin, game, gameView, obstacle, gameStage);

        StackPane gamePane = new StackPane();
        gameScene = new Scene(gamePane, game.getWidth() * game.getMultiplier(), game.getHeight() * game.getMultiplier());

        gameScene.setOnKeyPressed(controller::handle);

        gameView.makeScene(gameScene, snek, coin);
        gameView.updateHighScoreLabel(highScore);
        VBox scoreBox = new VBox(8);
scoreBox.getChildren().addAll(
        gameView.highScoreLabel,
        gameView.scoreLabel
);

gamePane.getChildren().addAll(
        gameView.gridCanvas,
        gameView.gameOverLabel,
        gameView.gameWonLabel,
        scoreBox
);

gamePane.setPadding(new Insets(20));
StackPane.setAlignment(gameView.gameOverLabel, Pos.CENTER);
StackPane.setAlignment(gameView.gameWonLabel, Pos.TOP_CENTER);
StackPane.setAlignment(scoreBox, Pos.TOP_RIGHT);
    }

    /**
     * Returns the application-wide view manager.
     *
     * @return the view manager
     */
    public ViewManager getViewManager() {
        return viewManager;
    }

    /**
     * Returns the grid width.
     *
     * @return grid width in cells
     */
    public static int getxValue() {
        return X_VALUE;
    }

    /**
     * Returns the grid height.
     *
     * @return grid height in cells
     */
    public static int getyValue() {
        return Y_VALUE;
    }
}
