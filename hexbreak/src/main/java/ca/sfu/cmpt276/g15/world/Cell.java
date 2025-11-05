package ca.sfu.cmpt276.g15.world;

public record Cell(CellType type) {

    public boolean blocksMovement() {
        return type == CellType.WALL || type == CellType.BARRIER_H || type == CellType.BARRIER_V;
    }
}
