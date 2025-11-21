package ca.sfu.cmpt276.g15.world;

import java.util.Objects;

/**
 * Represents a 2D point with integer coordinates.
 * Used for positions on the game board.
 */
public class Point2 {
    /**
     * Represents the x coordinate of a point
     */
    public final int x;
    /**
     * Represents the y coordinate of a point
     */
    public final int y;

    /**
     * Creates a point with the given coordinates.
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Point2(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Creates a new point offset by the given amounts.
     * @param dx the x offset
     * @param dy the y offset
     * @return a new point at (x+dx, y+dy)
     */
    public Point2 translate(int dx, int dy) {
        return new Point2(this.x + dx, this.y + dy);
    }


    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point2)) return false;
        Point2 point2 = (Point2) o;
        return x == point2.x && y == point2.y;
    }

    @Override public int hashCode() { return Objects.hash(x, y); }
    @Override public String toString() { return "(" + x + "," + y + ")"; }
}
