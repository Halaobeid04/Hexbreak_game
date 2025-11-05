package ca.sfu.cmpt276.g15.entity;

import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;

public class Witch extends Entity {
    public Witch(Point2 pos) {
        super(pos);
    }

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
}
