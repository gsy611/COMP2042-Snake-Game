package com.comp2042;

import javafx.scene.paint.Color;

/**
 * Model of one game session: grid size, difficulty settings and score counters.
 *
 * <p>{@code score} counts coins eaten and decides when the game is won, while {@code scorePoints}
 * is the points total shown to the player and stored as the high score.
 */
public class Game {
    /**
     * Background colour of the grid.
     */
    private Color color = Color.web("feffe4");
    /**
     * Grid width in cells.
     */
    private int width;
    /**
     * Grid height in cells.
     */
    private int height;
    /**
     * Number of coins eaten.
     */
    private int score;
    /**
     * Number of coins that must be eaten to win; shrinks as obstacles take up cells.
     */
    private int maxScore;
    /**
     * Size of one grid cell in pixels.
     */
    private double multiplier;
    /**
     * Points collected (sum of coin values).
     */
    private int scorePoints;
    /**
     * Base game speed (updates per second).
     */
    private double speed;
    /**
     * Whether special coins may spawn.
     */
    private boolean powerUp;
    /**
     * Whether the snake wraps around the borders instead of dying.
     */
    private boolean noBorder;

    /**
     * Creates a game and applies the difficulty settings.
     *
     * <p>Cells are 10 px if the grid is taller than 50 cells, otherwise 20 px. The win target starts
     * at {@code x * y - 2}.
     *
     * @param x          grid width in cells
     * @param y          grid height in cells
     * @param powerUp    whether special coins may spawn
     * @param difficulty {@code 'E'} easy (speed 8.5, borders wrap), {@code 'N'} normal (speed 8.5, borders
     *                   are deadly) or {@code 'H'} hard (speed 13, borders are deadly); any other value
     *                   leaves the speed at 0
     */
    public Game(int x, int y, boolean powerUp, char difficulty) {
        if (difficulty == 'E') {
            speed = 8.5;
            noBorder = true;
        } else if (difficulty == 'N') {
            speed = 8.5;
            noBorder = false;
        } else if (difficulty == 'H') {
            speed = 13;
            noBorder = false;
        }
        this.powerUp = powerUp;
        width = x;
        height = y;
        maxScore = x * y - 2;
        this.powerUp = powerUp;
        if (height > 50) {
            multiplier = 10;
        } else {
            multiplier = 20;
        }
    }

    /**
     * Checks whether the win target has been reached.
     *
     * @return {@code true} if the number of coins eaten equals the win target
     */
    public boolean gameWon() {
        return score == maxScore;
    }

    /**
     * Increments the number of coins eaten.
     */
    public void incScore() {
        score++;
    }

    /**
     * Lowers the win target, e.g. when new obstacles occupy cells that coins can no longer use.
     *
     * @param amount number of cells removed from the target
     */
    public void decMaxScore(int amount) {
        this.maxScore -= amount;
    }

    /**
     * Returns the grid width.
     *
     * @return width in cells
     */
    public int getWidth() {
        return width;
    }

    /**
     * Returns the grid height.
     *
     * @return height in cells
     */
    public int getHeight() {
        return height;
    }

    /**
     * Resets both score counters and restores the initial win target.
     */
    public void resetScore() {
        score = 0;
        scorePoints = 0;
        maxScore = width * height - 2;
    }

    /**
     * Returns the grid background colour.
     *
     * @return background colour
     */
    public Color getColor() {
        return color;
    }

     /**
     * Returns the cell size.
     *
     * @return pixels per grid cell
     */
    public double getMultiplier() {
        return multiplier;
    }

    /**
     * Adds points to the total.
     *
     * @param n points to add
     */
    public void addPoints(int n) {
        scorePoints += n;
    }

    /**
     * Returns the points total.
     *
     * @return points collected so far
     */
    public int getScorePoints() {
        return scorePoints;
    }

    /**
     * Returns whether special coins may spawn.
     *
     * @return {@code true} if power-ups are enabled
     */
    public boolean isPowerUp() {
        return powerUp;
    }

    /**
     * Returns the base game speed.
     *
     * @return updates per second
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Returns the border mode.
     *
     * @return {@code true} if the snake wraps around the borders
     */
    public boolean isNoBorder() {
        return noBorder;
    }

    /**
     * Sets the win target to the current score, so {@link #gameWon()} becomes {@code true}.
     * Used when no free cell is left for another coin.
     */
    public void finishGame() {
        maxScore = score;
}
}
