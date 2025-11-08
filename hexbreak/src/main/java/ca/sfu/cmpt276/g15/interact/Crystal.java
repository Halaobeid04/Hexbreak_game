package ca.sfu.cmpt276.g15.interact;
import ca.sfu.cmpt276.g15.world.Point2;

/**
 * A collectible crystal that gives points when collected.
 * Player needs to collect all crystals to win.
 */
public class Crystal extends Interactable{
    private final Point2 pos;

    /**
     * Creates a crystal at the given position.
     * @param pos the position to place the crystal
     */
    public Crystal(Point2 pos) {
        this.pos = pos;
    }
    
    /**
     * Gets the crystal's position.
     * @return the position
     */
    public Point2 getPos() {
        return pos;
    }
}