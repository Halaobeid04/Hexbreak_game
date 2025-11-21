package ca.sfu.cmpt276.g15.game;

/**
 * Game constants for window size, tile size, and grid dimensions.
 */
public final class Constants {
    /**
     * Represents game window size
     */
    public static final int WINDOW_PX = 800;
    /**
     * Represents tile size
     */
    public static final int TILE_PX = 20;
    /**
     * Represents grid tiles
     */
    public static final int GRID_TILES = WINDOW_PX / TILE_PX; // 40
    private Constants() {}
}
