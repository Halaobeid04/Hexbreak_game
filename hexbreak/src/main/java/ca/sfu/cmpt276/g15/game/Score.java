package ca.sfu.cmpt276.g15.game;

/**
 * Tracks the player's score.
 * Score increases when collecting crystals, decreases when hit by fireballs or traps.
 */
public class Score {
    private int total = 0;

    /**
     * Gets the current total score.
     * @return the score
     */
    public int getTotal() {
        return total;
    }

    /**
     * Adds points to the score.
     * @param pts the points to add
     */
    public void add(int pts) {
        total += pts;
    }

    /**
     * Subtracts points from the score.
     * @param pts the points to subtract
     */
    public void subtract(int pts) {
        total -= pts;
    }

    /**
     * Checks if the score is negative.
     * @return true if score is less than zero
     */
    public boolean isNegative() {
        return total < 0;
    }

    
}
