package ca.sfu.cmpt276.g15.interact;

/**
 * The exit portal that appears when all crystals are collected.
 * Player needs to reach this to win the game.
 */
public class ExitPortal {
    private final boolean active;

    /**
     * Creates an exit portal with the given active state.
     * @param active true if the portal is active
     */
    public ExitPortal(boolean active) {
        this.active = active;
    }

    /**
     * Checks if the portal is active.
     * @return true if the portal can be used
     */
    public boolean isActive() {
        return active;
    }
}
