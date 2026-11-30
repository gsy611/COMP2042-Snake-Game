
package com.comp2042;

/**
 * Rainbow coin: speeds the game up until the next coin is eaten.
 */
public class RainbowCoin extends Coin {

    /**
     * Creates a rainbow coin on a random free cell.
     *
     * @param x      grid width in cells
     * @param y      grid height in cells
     * @param snek    snake whose cells the coin must avoid
     * @param obstacle obstacles whose cells the coin must avoid
     */
    public RainbowCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle, "resources/views/res/rainbowcoin.png");
    }

    /**
     * Returns the speed boost of this coin.
     *
     * @return speed added to the base game speed (5)
     */
    public double getSpeedBonus() {
        return 5;
    }

    /**
     * Returns the speed boost; the caller applies it to the game loop.
     *
     * @param game     the current game (unused)
     * @param snek     the snake that ate the coin (unused)
     * @param obstacle the obstacles on the grid (unused)
     * @return the value of {@link #getSpeedBonus()}
     */
    @Override
    public double applyEffect(Game game, Snake snek, Obstacle obstacle) {
        return getSpeedBonus();
    }
}
