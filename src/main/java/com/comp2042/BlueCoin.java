
package com.comp2042;

/**
 * Blue coin: lets the snake pass through the borders until the next coin is eaten.
 */
public class BlueCoin extends Coin {

    /**
     * Creates a blue coin on a random free cell.
     *
     * @param x      grid width in cells
     * @param y      grid height in cells
     * @param snek    snake whose cells the coin must avoid
     * @param obstacle obstacles whose cells the coin must avoid
     */
    public BlueCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle, "resources/views/res/bluecoin.png");
    }

    /**
     * Makes the snake ignore the borders.
     *
     * @param game     the current game (unused)
     * @param snek     the snake that ate the coin
     * @param obstacle the obstacles on the grid (unused)
     * @return 0 (no speed bonus)
     */
    @Override
    public double applyEffect(Game game, Snake snek, Obstacle obstacle) {
        snek.ignoreBorders(true);
        return 0;
    }
}
