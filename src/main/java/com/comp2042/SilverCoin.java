
package com.comp2042;

import java.util.Random;

/**
 * Silver coin: adds new obstacles to the grid when eaten.
 */
public class SilverCoin extends Coin {

    /**
     * Creates a silver coin on a random free cell.
     *
     * @param x      grid width in cells
     * @param y      grid height in cells
     * @param snek    snake whose cells the coin must avoid
     * @param obstacle obstacles whose cells the coin must avoid
     */
    public SilverCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle, "resources/views/res/silvercoin.png");
    }

    /**
     * Adds between 3 and {@code width * height / 20 + 2} random obstacles (subject to the obstacle limit)
     * and lowers the win target by the number actually added.
     *
     * @param game     the current game, whose win target is reduced
     * @param snek     the snake, whose cells stay free
     * @param obstacle the obstacles to extend
     * @return 0 (no speed bonus)
     */
    @Override
    public double applyEffect(Game game, Snake snek, Obstacle obstacle) {
        Random rnd = new Random();

        int obstacleCount =
                rnd.nextInt(game.getWidth() * game.getHeight() / 20) + 3;

        int addedObstacles =
                obstacle.newObstacles(snek, this, obstacleCount);

        game.decMaxScore(addedObstacles);

        return 0;
    }
}
