package ca.sfu.cmpt276.g15.entity;

import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;

/**
 * The player's character.
 * Can be moved around the board using arrow keys or WASD.
 */
public class Witch extends Entity {
    /**
     * Creates a witch at the given position.
     * @param pos the starting position
     */
    public Witch(Point2 pos) {
        super(pos);
    }

    /**
     * Moves the witch in the given direction if possible.
     * @param d the direction to move
     * @param b the game board
     */
    public void move(Direction d, Board b) {
        int dx = 0, dy = 0;
        switch (d) {
            case EAST -> dx = 1;
            case WEST -> dx = -1;
            case SOUTH -> dy = 1;
            case NORTH -> dy = -1;
            default -> {}
        }
        if (dx == 0 && dy == 0) return;
        Point2 next = pos.translate(dx, dy);
        if (canMoveTo(next, b)) {
            setPos(next);
        }
    }

    /**
     * Tests the position set
     * @param p the position
     */
    public void testSetPos(Point2 p) {
        this.pos = p;
    }
}
