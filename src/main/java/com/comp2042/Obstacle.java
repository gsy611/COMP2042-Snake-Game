package com.comp2042;

import javafx.scene.paint.Color;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

/**
 * The obstacle cells on the grid. Touching one kills the snake; at most 50 can exist at a time.
 */
public class Obstacle {
    /**
     * Drawing colour of the obstacles.
     */
    private Color color = Color.BLACK;
    /**
     * Occupied cells.
     */
    private ArrayList<Point> obstacles = new ArrayList<>();
    /**
     * Grid width in cells.
     */
    private int x;
    /**
     * Grid height in cells.
     */
    private int y;

    /**
     * Creates an empty obstacle set.
     *
     * @param x grid width in cells
     * @param y grid height in cells
     */
    public Obstacle(int x, int y) {
       this.x = x;
       this.y = y;
    }

/**
 * Adds up to {@code amount} obstacles on random free cells, i.e. not on the snake, the coin or an
 * existing obstacle. The total never exceeds 50.
 *
 * @param snek   the snake
 * @param coin   the current coin
 * @param amount requested number of obstacles
 * @return number of obstacles actually added (0 if the limit is reached or no cell is free)
 */
public int newObstacles(Snake snek, Coin coin, int amount) {

    // Do not generate more than 50 obstacles
    if (obstacles.size() >= 50) {
        return 0;
    }

    Random rnd = new Random();

    // Store all available positions
    ArrayList<Point> availablePositions = new ArrayList<>();

    // Check every valid grid position
    for (int i = 0; i < x; i++) {
        for (int j = 0; j < y; j++) {

            Point p = new Point(i, j);

            // Check whether the position is occupied
            if (!p.equals(coin.getPos())
                    && !snek.getBody().contains(p)
                    && !snek.getHead().equals(p)
                    && !obstacles.contains(p)) {

                availablePositions.add(p);
            }
        }
    }

    // Generate obstacles only when positions are available
    int remainingCapacity = 50 - obstacles.size();

    int actualAmount = Math.min(
            amount,
            Math.min(availablePositions.size(), remainingCapacity)
    );

    for (int i = 0; i < actualAmount; i++) {

        // Select a random available position
        int index = rnd.nextInt(availablePositions.size());

        Point selectedPosition = availablePositions.remove(index);

        obstacles.add(selectedPosition);
    }
    return actualAmount;
}

    
    /**
     * Returns the drawing colour.
     *
     * @return obstacle colour
     */
    public Color getColor() {
        return color;
    }

    /**
     * Returns the obstacle cells.
     *
     * @return a copy of the occupied cells
     */
    public ArrayList<Point> getObstacles() {
        ArrayList<Point> copy = new ArrayList<>();

        for (Point point : obstacles) {
            copy.add(new Point(point));
        }

        return copy;
    }

    /**
     * Removes all obstacles.
     */
    public void reset() {
        obstacles.clear();
    }
    /**
     * Checks whether a cell holds an obstacle.
     *
     * @param point cell to test
     * @return {@code true} if the cell is an obstacle
     */
    public boolean contains(Point point) {
        return obstacles.contains(point);
    }

    /**
     * Checks whether there are no obstacles.
     *
     * @return {@code true} if the grid has no obstacles
     */
    public boolean isEmpty() {
        return obstacles.isEmpty();
    }
}
