package ca.sfu.cmpt276.g15.interact;

import ca.sfu.cmpt276.g15.world.Point2;
/**
 * Represents a bonus sigil on the game which appears temporarily
 */
public class BonusSigil extends Interactable {

    private int ticksRemaining;
    private final Point2 pos;

    /** 
     * Constructor for bonus sigil
     * @param pos the position of the object
     * @param duration the amount of ticks remaining on object
     */
    public BonusSigil(Point2 pos, int duration) {
        this.pos = pos;
        this.ticksRemaining = duration;
    }

    /**
     * Gets the position of the object
     * @return the position
     */
    public Point2 getPos() {
        return pos;
    }

    /**
     * Reduces the duration of the calling object by ticking down
     * @return the ticks remaining
     */
    public boolean tick() {
        ticksRemaining--;
        return ticksRemaining <= 0;
    }
}
