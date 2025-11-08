package ca.sfu.cmpt276.g15.interact;

import ca.sfu.cmpt276.g15.world.Point2;

/**
 * A poison trap that damages the player when stepped on.
 * Reduces health and score.
 */
public class DarkPoison extends Interactable {
    private final Point2 pos;
    
    /**
     * Creates a poison trap at the given position.
     * @param pos the position to place the trap
     */
    public DarkPoison(Point2 pos) {
        this.pos = pos;
    }

    /**
     * Gets the trap's position.
     * @return the position
     */
    public Point2 getPos() {
        return pos;
    }
}
