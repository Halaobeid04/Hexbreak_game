package ca.sfu.cmpt276.g15.game;

public class Score {
    private int total = 0;

    public int getTotal() {
        return total;
    }

    public void add(int pts) {
        total += pts;
    }

    public void subtract(int pts) {
        total -= pts;
    }

    public boolean isNegative() {
        return total < 0;
    }
}
