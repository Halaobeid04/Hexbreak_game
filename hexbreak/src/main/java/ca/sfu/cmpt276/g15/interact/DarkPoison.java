package ca.sfu.cmpt276.g15.interact;

import ca.sfu.cmpt276.g15.world.Point2;

public class DarkPoison extends Interactable {
    private final Point2 pos;
    
    public DarkPoison(Point2 pos) {
        this.pos = pos;
    }

    public Point2 getPos() {
        return pos;
    }
}
