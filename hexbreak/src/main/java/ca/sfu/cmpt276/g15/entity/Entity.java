package ca.sfu.cmpt276.g15.entity;

import ca.sfu.cmpt276.g15.world.Point2;
import ca.sfu.cmpt276.g15.world.Board;

public abstract class Entity {
    protected Point2 pos;

    protected Entity(Point2 pos) { this.pos = pos; }

    public Point2 getPos() { return pos; }

    protected void setPos(Point2 p) { this.pos = p; }

    protected boolean canMoveTo(Point2 p, Board b) {
        return b.inBounds(p) && !b.isBlocked(p);
    }
}
