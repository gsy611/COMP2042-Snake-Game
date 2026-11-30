package com.comp2042;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

import java.awt.*;
import java.util.ArrayList;

/**
 * The player's snake: head, body segments, heading and death state.
 *
 * <p>Positions are grid cells. The body list runs from the tail (index 0) to the segment behind the
 * head; the head is stored separately. The class also holds the sprites used by {@link GameView}.
 */
public class Snake {
    /**
     * Head colour.
     */
    private Color headColor = Color.web("2eb872");
    /**
     * Body colour.
     */
    private Color bodyColor = Color.web("a3de83");
    /**
     * Whether the snake has died.
     */
    private boolean dead = false;
    /**
     * Cell of the head.
     */
    private final Point head = new Point();
    /**
     * Body cells, tail first.
     */
    private final ArrayList<Point> body = new ArrayList<>();
    /**
     * Grid width in cells.
     */
    private final int gx;
    /**
     * Grid height in cells.
     */
    private final int gy;
    /**
     * Temporary border wrap-around (blue coin effect).
     */
    private boolean ignoreBorders = false;
    /**
     * Permanent border wrap-around (easy difficulty).
     */
    private boolean noBorder;
    /**
     * Obstacles that kill the snake on contact.
     */
    private Obstacle obstacle;
    /**
     * Head sprite image.
     */
    private Image imgInputHead = new Image("resources/views/res/snakehead.png");
    /**
     * Head sprite view.
     */
    private ImageView imageHead = new ImageView(imgInputHead);
    /**
     * Straight body sprite image.
     */
    private Image imgInputBody = new Image("resources/views/res/snakebody.png");
    /**
     * Straight body sprite view.
     */
    private ImageView imageBody = new ImageView(imgInputBody);
    /**
     * Corner sprite image.
     */
    private Image imgInputTurn = new Image("resources/views/res/snaketurnleft.png");
    /**
     * Corner sprite view.
     */
    private ImageView imageTurn = new ImageView(imgInputTurn);
    /**
     * Tail sprite image.
     */
    private Image imgInputTail = new Image("resources/views/res/snaketail.png");
    /**
     * Tail sprite view.
     */
    private ImageView imageTail = new ImageView(imgInputTail);
    /**
     * Heading of the head in degrees: 0 up, 90 right, 180 down, 270 left.
     */
    private int snakeDir = 270;

    /**
     * Creates a snake of length two at the centre of the grid, heading left.
     *
     * @param x        grid width in cells
     * @param y        grid height in cells
     * @param noBorder {@code true} if the snake wraps around the borders instead of dying
     * @param obstacle obstacles that kill the snake on contact
     */
    public Snake(int x, int y, boolean noBorder, Obstacle obstacle) {
        this.obstacle = obstacle;
        this.noBorder = noBorder;
        this.head.setLocation(x / 2, y / 2);
        this.body.add(new Point(x / 2 + 1, y / 2));
        this.gx = x;
        this.gy = y;
    }

    /**
     * Moves the head one cell and appends the old head cell to the body.
     *
     * <p>The snake dies if it hits a border (unless borders wrap, in which case it re-enters on the
     * opposite side), hits an obstacle, or runs into its own body (touching the tail cell, which is about
     * to be vacated, is allowed). After a fatal move the head stays on its previous cell. Call
     * {@link #ateCoin(Coin)} afterwards to remove the tail when no coin was eaten.
     *
     * @param dir direction: {@code 'U'}, {@code 'D'}, {@code 'L'} or {@code 'R'}
     */
    public void move(char dir) {
        body.add(new Point(head));
        switch (dir) {
            case 'U':
                snakeDir = 0;
                head.translate(0, -1);
                if (borderControl() && (!ignoreBorders && !noBorder) || obstacle.contains(head) ) {
                    head.translate(0, 1);
                    dead = true;
                } else if (borderControl() && (ignoreBorders || noBorder)) {
                    head.setLocation(head.getX(), gy - 1);
                }
                break;

            case 'D':
                snakeDir = 180;
                head.translate(0, 1);
                if (borderControl() && (!ignoreBorders && !noBorder) || obstacle.contains(head)) {
                    head.translate(0, -1);
                    dead = true;
                } else if (borderControl() && (ignoreBorders || noBorder)) {
                    head.setLocation(head.getX(), 0);
                }
                break;

            case 'L':
                snakeDir = 270;
                head.translate(-1, 0);
                if (borderControl() && (!ignoreBorders && !noBorder) || obstacle.contains(head)) {
                    head.translate(1, 0);
                    dead = true;
                } else if (borderControl() && (ignoreBorders || noBorder)) {
                    head.setLocation(gx - 1, head.getY());
                }
                break;

            case 'R':
                snakeDir = 90;
                head.translate(1, 0);
                if (borderControl() && (!ignoreBorders && !noBorder) || obstacle.contains(head)) {
                    head.translate(-1, 0);
                    dead = true;
                } else if (borderControl() && (ignoreBorders || noBorder)) {
                    head.setLocation(0, head.getY());
                }
                break;
        }

        if (body.size() > 4 && hitSelf() && !body.get(0).equals(head)) {
            dead = true;
        }
    }

    /**
     * Returns the rotation of a body sprite.
     *
     * @param bodyCount index of the body segment
     * @return 270 if the segment is level with the previous one (horizontal), otherwise 0 (vertical);
     *         always 0 for index 0
     */
    public int getBodyDir(int bodyCount) {
        if (bodyCount == 0) {
            return 0;
        } else if (body.get(bodyCount).getY() == body.get(bodyCount - 1).getY()) {
            return 270;
        } else {
            return 0;
        }
    }

    /**
     * Checks whether the head is on the coin. If not, the tail is removed so the snake keeps its length;
     * if so, the tail stays and the snake grows by one. Call once after every {@link #move(char)}.
     *
     * @param coin the current coin
     * @return {@code true} if the coin was eaten
     */
    public boolean ateCoin(Coin coin) {
        if (!head.equals(coin.getPos())) {
            body.remove(0);
        }
        return head.equals(coin.getPos());
    }

    /**
     * Checks whether the head is outside the grid.
     *
     * @return {@code true} if out of bounds
     */
    private boolean borderControl() {
        return head.getX() < 0 || head.getY() < 0 || head.getX() >= gx || head.getY() >= gy;
    }

    /**
     * Checks whether the head overlaps a body segment.
     *
     * @return {@code true} on self-collision
     */
    public boolean hitSelf() {
        return body.contains(head);
    }

    /**
     * Returns the body cells.
     *
     * @return a copy of the body cells, tail first
     */
    public ArrayList<Point> getBody() {
        ArrayList<Point> copy = new ArrayList<>();
        for (Point point : body) {
            copy.add(new Point(point));
    }
    return copy;
    }

    /**
     * Returns the head cell.
     *
     * @return a copy of the head position
     */
    public Point getHead() {
        return new Point(head);
    }

    /**
     * Returns the head colour.
     *
     * @return head colour
     */
    public Color getHeadColor() {
        return headColor;
    }

    /**
     * Returns the body colour.
     *
     * @return body colour
     */
    public Color getBodyColor() {
        return bodyColor;
    }

    /**
     * Returns whether the snake has died.
     *
     * @return {@code true} if dead
     */
    public boolean getDead() {
        return dead;
    }

    /**
     * Enables or disables temporary border wrap-around (blue coin effect).
     *
     * @param ign {@code true} to pass through borders
     */
    public void ignoreBorders(boolean ign) {
        ignoreBorders = ign;
    }

    /**
     * Returns the head sprite.
     *
     * @return head image view
     */
    public ImageView getImageViewHead() {
        return imageHead;
    }

    /**
     * Returns the straight body sprite.
     *
     * @return body image view
     */
    public ImageView getImageViewBody() {
        return imageBody;
    }

    /**
     * Returns the corner sprite.
     *
     * @return corner image view
     */
    public ImageView getImageViewTurn() {
        return imageTurn;
    }

    /**
     * Returns the heading of the head.
     *
     * @return degrees: 0 up, 90 right, 180 down, 270 left
     */
    public int getSnakeDir() {
        return snakeDir;
    }

    /**
     * Returns the tail sprite.
     *
     * @return tail image view
     */
    public ImageView getImageViewTail() {
        return imageTail;
    }
}
