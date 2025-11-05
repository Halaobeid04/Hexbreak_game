package ca.sfu.cmpt276.g15.game;

import ca.sfu.cmpt276.g15.world.Direction;
import java.util.concurrent.atomic.AtomicReference;

public class InputHandler {
    private final AtomicReference<Direction> queued = new AtomicReference<>(Direction.NONE);

    public void onKeyPressed(Direction d) {
        if (d != null) queued.set(d);
    }

    public Direction pollDirection() {
        return queued.getAndSet(Direction.NONE);
    }
}
