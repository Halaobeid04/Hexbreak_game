package ca.sfu.cmpt276.g15.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;

public class Wizard extends Entity {
    private static final int FIREBALL_TIME = 20;//time between shots

    private final Random rng = new Random();
    private int cooldown = rng.nextInt(FIREBALL_TIME);

    public Wizard(Point2 pos) {
        super(pos);
    }

    public List<Fireball> update(Board board) {// spawns projectiles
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

        spawned.add(new Fireball(pos, chosen));//spawn fireball in the chosen direction
        cooldown = FIREBALL_TIME;
        return spawned;
    }

    /** Helper: move one cell in a direction from point p. */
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

    public static class Fireball {//fireball moving across the board
        private Point2 pos;
        private final Direction dir;
        private boolean alive = true;

        public Fireball(Point2 start, Direction dir) {
            this.pos = start;
            this.dir = dir;
        }

        public Point2 getPos() { return pos; }
        public boolean isAlive() { return alive; }

        public void step(Board board) {//moves the fireballs one cell forward until it hits a wall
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
