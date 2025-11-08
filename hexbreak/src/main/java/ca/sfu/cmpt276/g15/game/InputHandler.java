package ca.sfu.cmpt276.g15.game;

import ca.sfu.cmpt276.g15.world.Direction;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Handles keyboard input for player movement.
 * Stores the last pressed direction until it's polled.
 */
public class InputHandler {
    private final AtomicReference<Direction> queued = new AtomicReference<>(Direction.NONE);

    /**
     * Called when a movement key is pressed.
     * @param d the direction that was pressed
     */
    public void onKeyPressed(Direction d) {
        if (d != null) queued.set(d);
    }

    /**
     * Gets and clears the last pressed direction.
     * @return the direction, or NONE if no key was pressed
     */
    public Direction pollDirection() {
        return queued.getAndSet(Direction.NONE);
    }
}
