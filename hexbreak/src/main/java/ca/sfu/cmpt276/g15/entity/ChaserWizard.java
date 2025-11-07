package ca.sfu.cmpt276.g15.entity;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;

public class ChaserWizard extends Wizard {
    private static final int MOVE_TICKS = 5; // the higher the number, the slower they are
    private int tickCounter = 0;

    public ChaserWizard(Point2 pos) {
        super(pos);
    }

    /** Moves toward the witch using BFS, never shoots. */
    public void update(Board board, Point2 target) {
        tickCounter++;
        if (tickCounter % MOVE_TICKS != 0) {
            return; // skip this tick, move only every few ticks
        }

        Point2 next = nextStepToward(board, target);
        if (next != null && canMoveTo(next, board)) {
            setPos(next);
        }
    }

    /** Finds the next step along the shortest path to the target. */
    private Point2 nextStepToward(Board board, Point2 target) {
        if (target == null) return null;
        if (getPos().equals(target)) return getPos();

        Queue<Point2> q = new ArrayDeque<>();
        Set<Point2> visited = new HashSet<>();
        Map<Point2, Point2> parent = new HashMap<>();

        q.add(getPos());
        visited.add(getPos());

        while (!q.isEmpty()) {
            Point2 cur = q.poll();
            if (cur.equals(target)) break;

            for (Direction d : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST}) {
                Point2 nb = stepFrom(cur, d);
                if (!board.inBounds(nb) || board.isBlocked(nb)) continue;
                if (visited.add(nb)) {
                    parent.put(nb, cur);
                    q.add(nb);
                }
            }
        }

        if (!parent.containsKey(target)) return null; // unreachable

        // trace back one step toward the witch
        Point2 cur = target;
        Point2 prev = parent.get(cur);
        while (prev != null && !prev.equals(getPos())) {
            cur = prev;
            prev = parent.get(cur);
        }
        return cur;
    }
}
