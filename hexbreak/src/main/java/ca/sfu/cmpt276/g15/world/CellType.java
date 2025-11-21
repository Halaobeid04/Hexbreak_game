package ca.sfu.cmpt276.g15.world;

/**
 * Types of cells that can appear on the game board.
 */
public enum CellType {
    /**
     * An empty tile that player or entity can occupy
     */
    EMPTY,
    /**
     * A wall that blocks movement
     */
    WALL,
    /**
     * A horizontal barrier that blocks movement
     */
    BARRIER_H,
    /**
     * A vertical barrier that blocks movement
     */
    BARRIER_V,
    /**
     * A tile where player starts the game
     */
    START,
    /**
     * A tile which marks the end of the maze
     */
    END
}
