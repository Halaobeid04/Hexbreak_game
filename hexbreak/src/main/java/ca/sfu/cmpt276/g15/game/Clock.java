package ca.sfu.cmpt276.g15.game;

public class Clock {
    private long startTime;
    private boolean running;

    public void start() {
        if (!running) {
            startTime = System.currentTimeMillis();
            running = true;
        }
    }
    
    public void update() {
    
    }
    public String getElapsedTime() {
        if (!running) return "0:00";
        long now = System.currentTimeMillis();
        long elapsed = (now - startTime) / 1000; // seconds
        long minutes = elapsed / 60;
        long seconds = elapsed % 60;
        return String.format("%d:%02d", minutes, seconds);
    }
}

