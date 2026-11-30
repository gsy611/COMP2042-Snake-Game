
package com.comp2042;

/**
 * Gold coin: worth 15 points, no other effect.
 */
public class GoldCoin extends Coin {

    /**
     * Creates a gold coin on a random free cell.
     *
     * @param x      grid width in cells
     * @param y      grid height in cells
     * @param snek    snake whose cells the coin must avoid
     * @param obstacle obstacles whose cells the coin must avoid
     */
    public GoldCoin(int x, int y, Snake snek, Obstacle obstacle) {
        super(x, y, snek, obstacle, "resources/views/res/goldcoin.png");
    }

    /**
     * Returns the score value of this coin.
     *
     * @return 15 points
     */
    @Override
    public int getPoints() {
        return 15;
    }
}
