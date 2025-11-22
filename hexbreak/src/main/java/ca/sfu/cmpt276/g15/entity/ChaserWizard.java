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

/**
 * A wizard that chases the player using pathfinding.
 * Doesn't shoot fireballs, just tries to catch the witch.
 */
public class ChaserWizard extends Wizard {
    private static final int MOVE_TICKS = 3; // the higher the number, the slower they are
    private static final Direction[] CARDINAL_DIRECTIONS = {Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};

    private int tickCounter = 0;

    /**
     * Creates a chaser wizard at the given position.
     * @param pos the starting position
     */
    public ChaserWizard(Point2 pos) {
        super(pos);
    }

    /**
     * Updates the chaser wizard to move toward the target.
     * Uses pathfinding to find the shortest path.
     * @param board the game board
     * @param target the position to chase (usually the witch)
     */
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

    /**
     * Finds the next step along the shortest path to the target using BFS.
     * @param board the game board
     * @param target the target position
     * @return the next position to move to, or null if unreachable
     */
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

            for (Direction d : CARDINAL_DIRECTIONS) {
                Point2 neighbor = stepFrom(cur, d);
                if (!board.inBounds(neighbor) || board.isBlocked(neighbor)) continue;
                if (visited.add(neighbor)) {
                    parent.put(neighbor, cur);
                    q.add(neighbor);
                }
            }
        }

        if (!parent.containsKey(target)) return null; // unreachable

        // trace back one step toward the witch
        Point2 current = target;
        Point2 previous = parent.get(current);
        while (previous != null && !previous.equals(getPos())) {
            current = previous;
            previous = parent.get(current);
        }
        return current;
    }
}
