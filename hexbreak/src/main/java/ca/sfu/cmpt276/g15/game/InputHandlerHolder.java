package ca.sfu.cmpt276.g15.game;

import java.util.concurrent.atomic.AtomicReference;

/**
 * Holds a global reference to the input handler.
 * Used for accessing input from different parts of the code.
 */
public final class InputHandlerHolder {
    private static final AtomicReference<InputHandler> REF = new AtomicReference<>();

    private InputHandlerHolder() {}

    /**
     * Sets the global input handler reference.
     * @param h the input handler to set
     */
    public static void set(InputHandler h) { REF.set(h); }
    
    /**
     * Gets the global input handler reference.
     * @return the input handler, or null if not set
     */
    public static InputHandler get() { return REF.get(); }
}