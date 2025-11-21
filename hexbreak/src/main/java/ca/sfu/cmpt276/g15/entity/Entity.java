package ca.sfu.cmpt276.g15.entity;

import ca.sfu.cmpt276.g15.world.Point2;
import ca.sfu.cmpt276.g15.world.Board;

/**
 * Base class for all entities in the game.
 * Handles position and basic movement checks.
 */
public abstract class Entity {
    /**
     * Variable representing position
     */
    protected Point2 pos;

    /**
     * Creates an entity at the given position.
     * @param pos the starting position
     */
    protected Entity(Point2 pos) { this.pos = pos; }

    /**
     * Gets the entity's current position.
     * @return the position
     */
    public Point2 getPos() { return pos; }

    /**
     * Sets the entity's position.
     * @param p the new position
     */
    protected void setPos(Point2 p) { this.pos = p; }

    /**
     * Checks if the entity can move to the given position.
     * @param p the position to check
     * @param b the game board
     * @return true if the position is valid and not blocked
     */
    protected boolean canMoveTo(Point2 p, Board b) {
        return b.inBounds(p) && !b.isBlocked(p);
    }
}
