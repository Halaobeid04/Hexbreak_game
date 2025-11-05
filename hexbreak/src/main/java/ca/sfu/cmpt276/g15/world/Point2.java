package ca.sfu.cmpt276.g15.world;

import java.util.Objects;

public class Point2 {
    public final int x;
    public final int y;

    public Point2(int x, int y) {
        this.x = x;
        this.y = y;
    }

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
