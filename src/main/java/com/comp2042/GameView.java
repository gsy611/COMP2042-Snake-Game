package com.comp2042;

import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.awt.*;

/**
 * View of the game screen.
 *
 * <p>Draws the grid on a {@link Canvas} (coin, snake sprites, obstacles), manages the game-over,
 * game-won and score labels, and handles scaling for full-screen mode. The labels are created by
 * {@link #makeScene(Scene, Snake, Coin)}; the caller adds them to the scene.
 */
public class GameView {

    /**
     * Canvas that the grid is drawn on.
     */
    public Canvas gridCanvas;
    /**
     * Drawing context of {@link #gridCanvas}.
     */
    public GraphicsContext gc;

    /**
     * "GAME OVER" label, hidden until the snake dies.
     */
    public Label gameOverLabel;
    /**
     * "YOU WON!" label, hidden until the game is won.
     */
    public Label gameWonLabel;
    /**
     * Shows the current score.
     */
    public Label scoreLabel;
    /**
     * Shows the high score.
     */
    public Label highScoreLabel;
    /**
     * Whether the game-over label is visible.
     */
    private boolean gameOverVis = false;
    /**
     * Whether the game-won label is visible.
     */
    private boolean gameWonVis = false;
    /**
     * Game state and settings.
     */
    private Game game;
    /**
     * Initial canvas width in pixels.
     */
    private double initX;
    /**
     * Initial canvas height in pixels.
     */
    private double initY;
    /**
     * Current scale relative to the initial size (1 = normal).
     */
    private double fullScale = 1;
    /**
     * Whether the canvas is currently scaled up for full screen.
     */
    private boolean fullsize = false;
    /**
     * Corner marker per cell: 0 = none, 1 to 4 = corner sprite rotated by 90 degrees times the value.
     */
    private int[][] turnArray = new int[MainMenuController.getxValue()][MainMenuController.getyValue()];

    /**
     * Creates a view for a game.
     *
     * @param game game state and settings
     */
    public GameView(Game game) {
        this.game = game;
    }

    /**
     * Creates the canvas (sized like the scene), draws the first frame and creates the labels.
     * Must be called before any other drawing or label method.
     *
     * @param scene the game scene, which determines the canvas size
     * @param snek  the snake
     * @param coin  the first coin
     */
    public void makeScene(Scene scene, Snake snek, Coin coin) {
        Scene gameScene = scene;
        gridCanvas = new Canvas(gameScene.getWidth(), gameScene.getHeight());
        initX = scene.getWidth();
        initY = scene.getHeight();
        gc = gridCanvas.getGraphicsContext2D();
        drawGrid(coin, snek, gc);

        gameOverLabel = new Label("GAME OVER");
        gameOverLabel.setId("gameOverLabel");
        String css = "resources/views/styling.css";
        gameOverLabel.getStylesheets().add(css);
        gameOverLabel.setVisible(false);

        gameWonLabel = new Label("YOU WON!");
        gameWonLabel.setId("gameWonLabel");
        gameWonLabel.getStylesheets().add(css);
        gameWonLabel.setVisible(false);

        scoreLabel = new Label("Score: " + game.getScorePoints());
        scoreLabel.setId("scoreLabel");
        scoreLabel.getStylesheets().add(css);
        scoreLabel.setFont(new Font("Arial", 15));
        scoreLabel.setVisible(true);
        highScoreLabel = new Label("High Score: 0");
        highScoreLabel.setId("highScoreLabel");
        highScoreLabel.getStylesheets().add(css);
        highScoreLabel.setFont(new Font("Arial", 20));
        highScoreLabel.setVisible(true);
    }

    /**
     * Switches the stage to or from full-screen mode. When entering, the canvas is enlarged by the largest
     * factor that fits the screen; when leaving, it returns to its initial size. Then redraws.
     *
     * @param fullScreen   {@code true} to enter full screen, {@code false} to leave it
     * @param primaryStage the stage to switch
     * @param obstacle     the obstacles
     * @param snek         the snake
     * @param coin         the current coin
     */
    public void scaleToFullscreen(boolean fullScreen, Stage primaryStage, Obstacle obstacle, Snake snek, Coin coin) {
        primaryStage.setFullScreen(fullScreen);

        double xScaling = Screen.getPrimary().getVisualBounds().getHeight() / initY;
        double yScaling = Screen.getPrimary().getVisualBounds().getWidth() / initX;

        if (fullScreen && !fullsize) {
            if (xScaling < yScaling) {
                fullScale = xScaling;
            } else {
                fullScale = yScaling;
            }
            gridCanvas.setWidth(gridCanvas.getWidth() * fullScale);
            gridCanvas.setHeight(gridCanvas.getHeight() * fullScale);
            fullsize = true;
        } else if (!fullScreen) {
            fullScale = 1;
            gridCanvas.setWidth(initX);
            gridCanvas.setHeight(initY);
            fullsize = false;
        }

        gameOverLabel.setFont(new Font("Arial", 25 * fullScale));
        gameWonLabel.setFont(new Font("Arial", 25 * fullScale));
        drawGrid(coin, snek, obstacle, gc);
    }

/**
 * Redraws the whole frame: background, coin, snake and obstacles.
 *
 * @param coin     the current coin
 * @param snek     the snake
 * @param obstacle the obstacles
 * @param gc       graphics context to draw on
 */
public void drawGrid(
        Coin coin,
        Snake snek,
        Obstacle obstacle,
        GraphicsContext gc) {

    drawGridInternal(coin, snek, obstacle, gc);
}
/**
 * Draws a frame without obstacles (used for the first frame).
 *
 * @param coin the current coin
 * @param snek the snake
 * @param gc   graphics context to draw on
 */
private void drawGrid(Coin coin, Snake snek, GraphicsContext gc) {
    drawGridInternal(coin, snek, null, gc);
}
/**
 * Draws background, coin, snake body, head and, if given, obstacles.
 *
 * @param coin     the current coin
 * @param snek     the snake
 * @param obstacle the obstacles, or {@code null} to draw none
 * @param gc       graphics context to draw on
 */
private void drawGridInternal(
        Coin coin,
        Snake snek,
        Obstacle obstacle,
        GraphicsContext gc) {

    // Draw background.
    gc.setFill(game.getColor());
    gc.fillRect(0, 0, gridCanvas.getWidth(), gridCanvas.getHeight());

    // Draw coin.
    gc.drawImage(
            coin.getImage(),
            coin.getPos().x * game.getMultiplier() * fullScale,
            coin.getPos().y * game.getMultiplier() * fullScale,
            game.getMultiplier() * fullScale - 3 * fullScale,
            game.getMultiplier() * fullScale - 3 * fullScale
    );

    // Draw snake body.
    for (int i = 0; i < snek.getBody().size(); i++) {
    drawBody(snek, snek.getBody().get(i), i);
}

    // Draw snake head.
    drawHead(snek);

    // Draw obstacles if available.
    if (obstacle != null) {
        gc.setFill(obstacle.getColor());

        for (Point point : obstacle.getObstacles()) {
            gc.fillRect(
                    point.x * game.getMultiplier() * fullScale,
                    point.y * game.getMultiplier() * fullScale,
                    game.getMultiplier() * fullScale,
                    game.getMultiplier() * fullScale
            );
        }
    }
}

    /**
     * Draws the head sprite rotated to the snake's heading.
     *
     * @param snek the snake
     */
    private void drawHead(Snake snek) {
        snek.getImageViewHead().setRotate(snek.getSnakeDir());
        SnapshotParameters params = new SnapshotParameters();
        params.setFill(Color.TRANSPARENT);
        Image rotatedImage = snek.getImageViewHead().snapshot(params, null);
        gc.drawImage(rotatedImage, (snek.getHead().x * game.getMultiplier()) * fullScale, (snek.getHead().y * game.getMultiplier()) * fullScale, game.getMultiplier() * fullScale * fullScale, game.getMultiplier() * fullScale * fullScale);
    }

    /**
     * Draws one body segment with the tail, corner or straight sprite as appropriate. Also clears the corner
     * marker once the tail has reached it.
     *
     * @param snek  the snake
     * @param point cell of the segment
     * @param index index of the segment in the body (0 = tail)
     */
    private void drawBody(Snake snek, Point point, int index) {
        Image rotatedImage;
        if (snek.getBody().size() <= 1) {
            snek.getImageViewTail().setRotate(snek.getSnakeDir());
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            rotatedImage = snek.getImageViewTail().snapshot(params, null);
        } else if (index == 0) {
            int rotateTail;
            if (snek.getBody().get(1).getX() == snek.getBody().get(0).getX() && snek.getBody().get(1).getY() == snek.getBody().get(0).getY() - 1) {
                rotateTail = 0;
            } else if (snek.getBody().get(1).getX() == snek.getBody().get(0).getX() && snek.getBody().get(1).getY() == snek.getBody().get(0).getY() + 1) {
                rotateTail = 180;
            } else if (snek.getBody().get(1).getX() == snek.getBody().get(0).getX() - 1 && snek.getBody().get(1).getY() == snek.getBody().get(0).getY()) {
                rotateTail = 270;
            } else {
                rotateTail = 90;
            }
            snek.getImageViewTail().setRotate(rotateTail);
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            rotatedImage = snek.getImageViewTail().snapshot(params, null);
        } else if (index > 0 && (turnArray[(int) snek.getBody().get(index).getX()][(int) snek.getBody().get(index).getY()] != 0)) {
            snek.getImageViewTurn().setRotate(90 * turnArray[(int) snek.getBody().get(index).getX()][(int) snek.getBody().get(index).getY()]);
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            rotatedImage = snek.getImageViewTurn().snapshot(params, null);
        } else {
            snek.getImageViewBody().setRotate(snek.getBodyDir(index));
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            rotatedImage = snek.getImageViewBody().snapshot(params, null);
        }

        if (turnArray[(int) snek.getBody().get(0).getX()][(int) snek.getBody().get(0).getY()] != 0) {
            turnArray[(int) snek.getBody().get(0).getX()][(int) snek.getBody().get(0).getY()] = 0;
        }

        gc.drawImage(rotatedImage, (point.x * game.getMultiplier()) * fullScale, (point.y * game.getMultiplier()) * fullScale, game.getMultiplier() * fullScale * fullScale, game.getMultiplier() * fullScale * fullScale);
    }

    /**
     * Marks the head's cell as a corner for the given change of direction, so the corner sprite is drawn
     * there later. Any other transition clears the marker.
     *
     * @param snek              the snake
     * @param previousDirection arrow key of the previous direction
     * @param currentDirection  arrow key of the new direction
     */
    public void turnDir(Snake snek, KeyCode previousDirection, KeyCode currentDirection) {

    int x = (int) snek.getHead().getX();
    int y = (int) snek.getHead().getY();

    if ((previousDirection == KeyCode.LEFT && currentDirection == KeyCode.UP)
            || (previousDirection == KeyCode.DOWN && currentDirection == KeyCode.RIGHT)) {

        turnArray[x][y] = 2;

    } else if ((previousDirection == KeyCode.LEFT && currentDirection == KeyCode.DOWN)
            || (previousDirection == KeyCode.UP && currentDirection == KeyCode.RIGHT)) {

        turnArray[x][y] = 3;

    } else if ((previousDirection == KeyCode.RIGHT && currentDirection == KeyCode.UP)
            || (previousDirection == KeyCode.DOWN && currentDirection == KeyCode.LEFT)) {

        turnArray[x][y] = 1;

    } else if ((previousDirection == KeyCode.UP && currentDirection == KeyCode.LEFT)
            || (previousDirection == KeyCode.RIGHT && currentDirection == KeyCode.DOWN)) {

        turnArray[x][y] = 4;

    } else {
        turnArray[x][y] = 0;
    }
}
    /**
     * Clears all corner markers.
     */
    public void resetTurnArray() {
        for (int i = 0; i < turnArray.length; i++) {
            for (int j = 0; j < turnArray[i].length; j++) {
                turnArray[i][j] = 0;
        }
    }
}
    /**
     * Shows the game-over label while the snake is dead and hides it again once it is alive.
     *
     * @param snek the snake
     */
    public void gameOver(Snake snek) {
        if (snek.getDead() && !gameOverVis) {
            gameOverVis = true;
            gameOverLabel.setVisible(true);
        } else if (!snek.getDead() && gameOverVis) {
            gameOverLabel.setVisible(false);
            gameOverVis = false;
        }
    }

    /**
     * Shows the game-won label once the game is won and hides it again after a restart.
     */
    public void gameWon() {
        if (game.gameWon() && !gameWonVis) {
            gameWonVis = true;
            gameWonLabel.setVisible(true);
        } else if (!game.gameWon() && gameWonVis) {
            gameWonVis = false;
            gameWonLabel.setVisible(false);
        }
    }

    /**
     * Updates the score label with the current points.
     */
    public void updateScoreLabel() {
        scoreLabel.setText("Score: " + game.getScorePoints());
    }
    /**
     * Updates the high-score label.
     *
     * @param highScore value to display
     */
    public void updateHighScoreLabel(int highScore) {
        highScoreLabel.setText("High Score: " + highScore);
    }
    /**
     * Sets the label font sizes: larger in full screen (messages 50, scores 35) than in a window (15).
     *
     * @param fullscreen {@code true} if the game is in full screen
     */
    public void updateFontSize(boolean fullscreen) {
    int messageFontSize = fullscreen ? 50 : 15;
    int scoreFontSize = fullscreen ? 35 : 15;

    gameOverLabel.setStyle(
            "-fx-font-size: " + messageFontSize + ";"
    );

    gameWonLabel.setStyle(
            "-fx-font-size: " + messageFontSize + ";"
    );

    scoreLabel.setStyle(
            "-fx-font-size: " + scoreFontSize + ";"
    );
    highScoreLabel.setStyle(
            "-fx-font-size: " + scoreFontSize + ";"
);
}
}
