package ca.sfu.cmpt276.g15.world;

/**
 * Represents a single cell on the game board.
 * Each cell has a type that determines its properties.
 * @param type the type of cell
 */
public record Cell(CellType type) {

    /**
     * Checks if this cell blocks entity movement.
     * @return true if walls or barriers block movement
     */
    public boolean blocksMovement() {
        return type == CellType.WALL || type == CellType.BARRIER_H || type == CellType.BARRIER_V;
    }

}
