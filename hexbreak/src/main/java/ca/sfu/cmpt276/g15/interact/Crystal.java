package ca.sfu.cmpt276.g15.interact;
import ca.sfu.cmpt276.g15.world.Point2;

public class Crystal extends Interactable{
    private final Point2 pos;

    public Crystal(Point2 pos) {
        this.pos = pos;
    }
    
    public Point2 getPos() {
        return pos;
    }
}