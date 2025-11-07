package ca.sfu.cmpt276.g15.game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import ca.sfu.cmpt276.g15.entity.ChaserWizard;
import ca.sfu.cmpt276.g15.entity.Witch;
import ca.sfu.cmpt276.g15.entity.Wizard;
import ca.sfu.cmpt276.g15.interact.ExitPortal;
import ca.sfu.cmpt276.g15.interact.Interactable;
import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Cell;
import ca.sfu.cmpt276.g15.world.CellType;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;

public class Game {
    private Board board;
    private Witch witch;
    private List<Wizard> wizards;
    private List<Wizard.Fireball> fireballs;
    private Map<Point2, Interactable> items;
    private Score score;
    private Clock clock;
    private Spawner spawner;
    private long tick;
    private boolean running;
    private ExitPortal exitPortal;
    private Renderer renderer;
    private InputHandler input;
    private boolean won;
    public List<Wizard.Fireball> getFireballs() { return fireballs; }
    public Game() {
        this.items = new HashMap<>();
        this.wizards = new ArrayList<>();
        this.fireballs = new ArrayList<>();
        this.score = new Score();
        this.clock = new Clock();
        this.spawner = new Spawner();
        this.input = new InputHandler();
        this.running = false;
        this.won = false;
    }

    public boolean isRunning() {
        return running;
    }

    public void start() {
        if (running) return;
        this.board = Board.loadFromFile("src/main/java/ca/sfu/cmpt276/g15/Resources/maze1.txt");
        // Place witch at start gat/
        this.witch = new Witch(board.getStartGate());
        // Start with no wizards and no exit portal logic yet
/////////////////////////////////////////////////////////////////////////////////////
        wizards.clear();
        fireballs.clear();

        Random rng = new Random();
        for (int i = 0; i < 3; i++) {//wizards
            Point2 pos;
            do {
                pos = new Point2(rng.nextInt(board.width()), rng.nextInt(board.height()));
            } while (board.isBlocked(pos) || pos.equals(board.getStartGate()) || pos.equals(board.getEndGate()));
            wizards.add(new Wizard(pos));
        }

        for (int i = 0; i < 2; i++) { //chasers
            Point2 pos;
            do {
                pos = new Point2(rng.nextInt(board.width()), rng.nextInt(board.height()));
            } while (board.isBlocked(pos) || pos.equals(board.getStartGate()) || pos.equals(board.getEndGate()));
            wizards.add(new ChaserWizard(pos));
        }

//////////////////////////////////////////////////////////////////////////////

        this.exitPortal = null;
        this.tick = 0L;
        this.running = true;
        clock.start();
    }

    public void step() {
        if (!running) return;
        clock.update();
        Direction dir = input.pollDirection();
        if (dir != Direction.NONE && witch != null) {
            witch.move(dir, board);
        }


        List<Wizard.Fireball> spawned = new ArrayList<>();
        for (Wizard wz : wizards) {
            if (wz instanceof ChaserWizard cw) {
                cw.update(board, witch.getPos());
            } else {
                spawned.addAll(wz.update(board));
            }
            if (wz.getPos().equals(witch.getPos())) {//still need to implement what happens when the witch hits a wizard
                gameWon();  
                return;
            }
        }
        fireballs.addAll(spawned);

        for (int i = fireballs.size() - 1; i >= 0; i--) {//move fireballs and check for collisions
            Wizard.Fireball f = fireballs.get(i);
            f.step(board);
            if (!f.isAlive()) {
                fireballs.remove(i);
                continue;
            }
            if (f.getPos().equals(witch.getPos())) {
                gameWon();//implement game lost func
                return;
            }
        }


        // Check win condition: witch on end gate
        if (witch != null && board != null && witch.getPos().equals(board.getEndGate())) {
            gameWon();
        }
        tick++;
    }

    public Board getBoard() { return board; }
    public Witch getWitch() { return witch; }
    public List<Wizard> getWizards() { return wizards; }
    public ExitPortal getExitPortal() { return exitPortal; }
    public InputHandler getInput() { return input; }
    public boolean isWon() { return won; }
    public Clock getClock() { return clock; }
    public Score getScore() { return score; }


    private Board generateDefaultBoard() {
        final int W = Constants.GRID_TILES;
        final int H = Constants.GRID_TILES;
        Cell[][] grid = new Cell[H][W];

        for (int y = 0; y < H; y++) {
            for (int x = 0; x < W; x++) {
                boolean isBorder = (x == 0 || y == 0 || x == W - 1 || y == H - 1);
                grid[y][x] = new Cell(isBorder ? CellType.WALL : CellType.EMPTY);
            }
        }

        Point2 start = new Point2(2, 2);
        Point2 end = new Point2(W - 3, H - 3);
        grid[start.y][start.x] = new Cell(CellType.START);
        grid[end.y][end.x] = new Cell(CellType.END);

        return new Board(grid, start, end);
    }

    private void gameWon() {
        clock.update();
        running = false;
        won = true;
        System.out.println("You won the game!");
        
        
    }
}
