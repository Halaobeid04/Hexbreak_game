package ca.sfu.cmpt276.g15.world;

import ca.sfu.cmpt276.g15.game.Constants;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Represents the game board/maze.
 * Contains cells, start gate, and end gate positions.
 */
public class Board {
    private final Cell[][] grid;
    private final Point2 startGate;
    private final Point2 endGate;

    /**
     * Creates a new board with the given grid and gate positions.
     * @param grid the 2D array of cells
     * @param startGate the starting position
     * @param endGate the ending position
     */
    public Board(Cell[][] grid, Point2 startGate, Point2 endGate) {
        this.grid = grid;
        this.startGate = startGate;
        this.endGate = endGate;
    }

    /**
     * Gets the board width.
     * @return width in cells
     */
    public int width()  { return grid[0].length; }
    
    /**
     * Gets the board height.
     * @return height in cells
     */
    public int height() { return grid.length; }
    
    /**
     * Checks if a position is within the board bounds.
     * @param p the position to check
     * @return true if the position is valid
     */
    public boolean inBounds(Point2 p) {
        return p.x >= 0 && p.x < width() && p.y >= 0 && p.y < height();
    }
    
    /**
     * Gets the cell at the given position.
     * @param p the position
     * @return the cell at that position
     */
    public Cell cell(Point2 p) { return grid[p.y][p.x]; }
    
    /**
     * Checks if a position is blocked (wall or barrier).
     * @param p the position to check
     * @return true if movement is blocked
     */
    public boolean isBlocked(Point2 p) { return cell(p).blocksMovement(); }

    /**
     * Gets the start gate position.
     * @return the start position
     */
    public Point2 getStartGate() { return startGate; }
    
    /**
     * Gets the end gate position.
     * @return the end position
     */
    public Point2 getEndGate()   { return endGate; }

    /**
     * Loads a board from a text file.
     * File format: '.' = empty, '#' = wall, '|' = vertical barrier,
     * '-' = horizontal barrier, 'S' = start, 'E' = end.
     * @param path the file path
     * @return the loaded board
     * @throws IllegalArgumentException if the file format is invalid
     */
    public static Board loadFromFile(String path) {
        final int W = Constants.GRID_TILES; // 40
        final int H = Constants.GRID_TILES; // 40

        try {
            var lines = Files.readAllLines(Path.of(path), StandardCharsets.UTF_8);
            // drop trailing blank lines (some editors add one)
            while (!lines.isEmpty() && lines.get(lines.size()-1).isBlank()) {
                lines.remove(lines.size()-1);
            }
            if (lines.size() != H) {
                throw new IllegalArgumentException("Level must have exactly " + H + " rows, found " + lines.size());
            }

            Cell[][] grid = new Cell[H][W];
            Point2 start = null;
            Point2 end   = null;

            for (int y = 0; y < H; y++) {
                String row = lines.get(y);
                if (row.length() != W) {
                    throw new IllegalArgumentException("Row " + y + " must have exactly " + W + " columns, found " + row.length());
                }
                for (int x = 0; x < W; x++) {
                    char c = row.charAt(x);
                    switch (c) {
                        case '.' -> grid[y][x] = new Cell(CellType.EMPTY);
                        case '#' -> grid[y][x] = new Cell(CellType.WALL);
                        case '|' -> grid[y][x] = new Cell(CellType.BARRIER_V);
                        case '-' -> grid[y][x] = new Cell(CellType.BARRIER_H);
                        case 'S' -> {
                            grid[y][x] = new Cell(CellType.START);
                            start = new Point2(x, y);
                        }
                        case 'E' -> {
                            grid[y][x] = new Cell(CellType.END);
                            end = new Point2(x, y);
                        }
                        default -> throw new IllegalArgumentException(
                                "Invalid tile '" + c + "' at (" + x + "," + y + "). Allowed: . # | S E");
                    }
                }
            }

            if (start == null) throw new IllegalArgumentException("Missing start gate 'S' in level file.");
            if (end == null)   throw new IllegalArgumentException("Missing end gate 'E' in level file.");

            return new Board(grid, start, end);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read level file: " + path, e);
        }
    }
}