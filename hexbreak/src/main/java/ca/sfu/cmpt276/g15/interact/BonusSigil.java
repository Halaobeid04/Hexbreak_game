package ca.sfu.cmpt276.g15.interact;

import ca.sfu.cmpt276.g15.world.Point2;

public class BonusSigil extends Interactable {

    private int ticksRemaining;
    private final Point2 pos;
    public BonusSigil(Point2 pos, int duration) {
        this.pos = pos;
        this.ticksRemaining = duration;
    }

    public Point2 getPos() {
        return pos;
    }

    public boolean tick() {
        ticksRemaining--;
        return ticksRemaining <= 0;
    }
}
