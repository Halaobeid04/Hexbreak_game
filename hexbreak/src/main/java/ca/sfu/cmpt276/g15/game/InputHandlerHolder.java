package ca.sfu.cmpt276.g15.game;

import java.util.concurrent.atomic.AtomicReference;

public final class InputHandlerHolder {
    private static final AtomicReference<InputHandler> REF = new AtomicReference<>();

    private InputHandlerHolder() {}

    public static void set(InputHandler h) { REF.set(h); }
    public static InputHandler get() { return REF.get(); }
}