package com.comp2042;

import javafx.scene.image.Image;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

/**
 * A coin on the grid, placed on a random free cell when created.
 *
 * <p>This base class is the normal coin: worth 5 points and without special effect. Subclasses
 * change the value through {@link #getPoints()} and add effects through
 * {@link #applyEffect(Game, Snake, Obstacle)}.
 */
public class Coin {
    /**
     * Grid position of the coin.
     */
    private Point pos;
    /**
     * Sprite of the coin.
     */
    private final Image image;
    /**
     * Checks that a cell is free of the snake and of obstacles.
     *
     * @param candidate cell to test
     * @param snek      the snake
     * @param obstacle  the obstacles
     * @return {@code true} if the cell is free
     */
    private static boolean isPositionAvailable(Point candidate, Snake snek, Obstacle obstacle) {

        return !snek.getHead().equals(candidate)
            && !snek.getBody().contains(candidate)
            && !obstacle.contains(candidate);
    }
     /**
     * Checks whether at least one cell of the grid is free of the snake and of obstacles.
     *
     * @param x        grid width in cells
     * @param y        grid height in cells
     * @param snek     the snake
     * @param obstacle the obstacles
     * @return {@code true} if a new coin could be placed
     */
    public static boolean hasAvailablePosition(
        int x, int y, Snake snek, Obstacle obstacle) {

    for (int i = 0; i < x; i++) {
        for (int j = 0; j < y; j++) {
            Point candidate = new Point(i, j);

            if (isPositionAvailable(candidate, snek, obstacle)) {
                return true;
            }
        }
    }

    return false;
}
    /**
    * Creates a normal coin on a random free cell.
    *
    * @param x      grid width in cells
    * @param y      grid height in cells
    * @param snek    snake whose cells the coin must avoid
    * @param obstacle obstacles whose cells the coin must avoid
    * @throws IllegalArgumentException if {@code x} or {@code y} is not positive
    * @throws IllegalStateException    if no free cell is left on the grid
    */
   public Coin(int x, int y, Snake snek, Obstacle obstacle) {
    this(x, y, snek, obstacle, "resources/views/res/redcoin.png");
}

/**
 * Creates a coin with a given sprite on a random free cell; used by subclasses.
 *
 * @param x      grid width in cells
 * @param y      grid height in cells
 * @param snek    snake whose cells the coin must avoid
 * @param obstacle obstacles whose cells the coin must avoid
 * @param imagePath classpath location of the coin image
 * @throws IllegalArgumentException if {@code x} or {@code y} is not positive
 * @throws IllegalStateException    if no free cell is left on the grid
 */
protected Coin(
        int x, int y, Snake snek, Obstacle obstacle, String imagePath) {

    if (x <= 0 || y <= 0) {
        throw new IllegalArgumentException("Grid dimensions must be positive.");
    }

    this.image = new Image(imagePath);

    ArrayList<Point> availablePositions = new ArrayList<>();

    for (int i = 0; i < x; i++) {
        for (int j = 0; j < y; j++) {
            Point candidate = new Point(i, j);

            if (isPositionAvailable(candidate, snek, obstacle)) {
                availablePositions.add(candidate);
            }
        }
    }

    if (availablePositions.isEmpty()) {
        throw new IllegalStateException("No available position for a coin.");
    }

    Random rnd = new Random();
    pos = availablePositions.get(rnd.nextInt(availablePositions.size()));
}

    /**
     * Returns the coin's position.
     *
     * @return a copy of the grid position
     */
    public Point getPos() {
        return new Point(pos);
    }

    /**
     * Returns the score value of this coin.
     *
     * @return 5 points for a normal coin
     */
    public int getPoints() {
        return 5;
    }

    /**
     * Applies the coin's special effect when it is eaten. A normal coin has none.
     *
     * @param game     the current game
     * @param snek     the snake that ate the coin
     * @param obstacle the obstacles on the grid
     * @return speed to add to the base game speed ({@code 0} for no bonus)
     */
    public double applyEffect(Game game, Snake snek, Obstacle obstacle) {
        return 0;
    }
     /**
     * Returns the coin sprite.
     *
     * @return the coin image
     */
    public Image getImage() {
        return image;
    }   
}
