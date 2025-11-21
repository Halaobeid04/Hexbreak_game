package ca.sfu.cmpt276.g15.game;

/**
 * Tracks the elapsed game time.
 * Used to display the timer in the UI.
 */
public class Clock {
    private long startTime;
    private boolean running;

    /**
     * Starts the clock.
     */
    public void start() {
        if (!running) {
            startTime = System.currentTimeMillis();
            running = true;
        }
    }
    
    /**
     * Updates the clock (currently does nothing).
     */
    public void update() {
    
    }
    
    /**
     * Gets the elapsed time as a formatted string.
     * @return time in format "M:SS"
     */
    public String getElapsedTime() {
        if (!running) return "0:00";
        long now = System.currentTimeMillis();
        long elapsed = (now - startTime) / 1000; // seconds
        long minutes = elapsed / 60;
        long seconds = elapsed % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

  
}

