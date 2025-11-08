package ca.sfu.cmpt276.g15.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;

/**
 * Enemy wizard that shoots fireballs.
 * Shoots in random directions at regular intervals.
 */
public class Wizard extends Entity {
    private static final int FIREBALL_TIME = 20;//time between shots

    private final Random rng = new Random();
    private int cooldown = rng.nextInt(FIREBALL_TIME);

    /**
     * Creates a wizard at the given position.
     * @param pos the starting position
     */
    public Wizard(Point2 pos) {
        super(pos);
    }

    /**
     * Updates the wizard and spawns fireballs when cooldown is ready.
     * @param board the game board
     * @return list of newly spawned fireballs
     */
    public List<Fireball> update(Board board) {
        List<Fireball> spawned = new ArrayList<>();

        if (cooldown > 0) {
            cooldown--;
            return spawned; 
        }

        Direction[] dirs = {Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};//pick a random direction to shoot
        Direction chosen = null;
        for (int i = 0; i < 4; i++) {
            Direction tryDir = dirs[rng.nextInt(dirs.length)];
            Point2 next = stepFrom(pos, tryDir);
            if (board.inBounds(next) && !board.isBlocked(next)) {
                chosen = tryDir;
                break;
            }
        }
        if (chosen == null) chosen = Direction.NORTH; 

        spawned.add(new Fireball(pos, chosen));
        cooldown = FIREBALL_TIME;
        return spawned;
    }

    /**
     * Calculates the next position when moving one cell in a direction.
     * @param p the current position
     * @param d the direction to move
     * @return the new position
     */
    protected Point2 stepFrom(Point2 p, Direction d) {
        int dx = 0, dy = 0;
        switch (d) {
            case EAST -> dx = 1;
            case WEST -> dx = -1;
            case SOUTH -> dy = 1;
            case NORTH -> dy = -1;
            default -> {}
        }
        return p.translate(dx, dy);
    }

    /**
     * A fireball projectile shot by wizards.
     * Moves in a straight line until it hits a wall.
     */
    public static class Fireball {
        private Point2 pos;
        private final Direction dir;
        private boolean alive = true;

        /**
         * Creates a fireball at the given position moving in the given direction.
         * @param start the starting position
         * @param dir the direction to move
         */
        public Fireball(Point2 start, Direction dir) {
            this.pos = start;
            this.dir = dir;
        }

        /**
         * Gets the fireball's current position.
         * @return the position
         */
        public Point2 getPos() { return pos; }
        
        /**
         * Checks if the fireball is still alive.
         * @return true if the fireball hasn't hit a wall yet
         */
        public boolean isAlive() { return alive; }

        /**
         * Moves the fireball one cell forward.
         * Kills the fireball if it hits a wall or goes out of bounds.
         * @param board the game board
         */
        public void step(Board board) {
            if (!alive) return;

            int dx = 0, dy = 0;
            switch (dir) {
                case EAST -> dx = 1;
                case WEST -> dx = -1;
                case SOUTH -> dy = 1;
                case NORTH -> dy = -1;
                default -> {}
            }

            Point2 next = pos.translate(dx, dy);
            if (!board.inBounds(next) || board.isBlocked(next)) {
                alive = false;
            } else {
                pos = next;
            }
        }
    }
}
