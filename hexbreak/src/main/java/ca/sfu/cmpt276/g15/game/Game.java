package ca.sfu.cmpt276.g15.game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import ca.sfu.cmpt276.g15.GameSound.SoundManager;
import ca.sfu.cmpt276.g15.entity.ChaserWizard;
import ca.sfu.cmpt276.g15.entity.Witch;
import ca.sfu.cmpt276.g15.entity.Wizard;
import ca.sfu.cmpt276.g15.interact.BonusSigil;
import ca.sfu.cmpt276.g15.interact.Crystal;
import ca.sfu.cmpt276.g15.interact.DarkPoison;
import ca.sfu.cmpt276.g15.interact.ExitPortal;
import ca.sfu.cmpt276.g15.interact.Interactable;
import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Cell;
import ca.sfu.cmpt276.g15.world.CellType;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;

/**
 * Main game logic class.
 * Handles game state, entities, and game loop updates.
 */
public class Game {
    private boolean winHandler = false;
    private Board board;
    private Witch witch;
    private final List<Wizard> wizards;
    private final List<Wizard.Fireball> fireballs;
    private final Map<Point2, Interactable> items;
    private final Score score;
    private final Clock clock;
    private final Spawner spawner;
    private long tick;
    private boolean running;
    private ExitPortal exitPortal;
    private Renderer renderer;
    private final InputHandler input;
    private boolean won;
    private Map<Point2, Interactable> crystals = new HashMap<>();
    private Map<Point2, BonusSigil> bonusSigils = new HashMap<>();
    private Map<Point2, Interactable> traps = new HashMap<>();
    private int crystalsCollected = 0;
    private int hearts = 3; // health
    
    /**
     * A function that returns the list of fireballs
     * @return the list of fireballs
     */
    public List<Wizard.Fireball> getFireballs() { return fireballs; }
    List<Wizard.Fireball> spawned = new ArrayList<>();
    
    /**
     * Creates a new game instance.
     */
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

    /**
     * Checks if the game is currently running.
     * @return true if the game is running
     */
    public boolean isRunning() {
        return running;
    }
    
    /**
     * Gets all the crystals on the board.
     * @return map of crystal positions to crystal objects
     */
    public Map<Point2, Interactable> getCrystals() {
        return crystals;
    }

    /**
     * Gets all the bonus sigils on the board.
     * @return map of sigil positions to sigil objects
     */
    public Map<Point2, BonusSigil> getBonusSigils() {
        return bonusSigils;
    }

    /**
     * Gets all the poison traps on the board.
     * @return map of trap positions to trap objects
     */
    public Map<Point2, Interactable> getTraps() { 
        return traps;
    }

    final int totalCrystals = 7;
    final int totalTraps = 5;
    final int totalWizards = 8;
    final int totalChasers = 3;

    /**
     * Initializes and starts a new game.
     * Loads the board, spawns entities, and sets up game state.
     */
    public void start() {
        if (running) return;
        winHandler = false; // for win screen
        this.board = Board.loadFromFile("src/main/java/ca/sfu/cmpt276/g15/Resources/maze1.txt");
        // Place witch at start gat/
        this.witch = new Witch(board.getStartGate());
        // Start with no wizards and no exit portal logic yet
        wizards.clear();
        fireballs.clear();

        Random rng = new Random();
        for (int i = 0; i < totalWizards; i++) {//wizards
            Point2 pos;
            do {
                pos = new Point2(rng.nextInt(board.width()), rng.nextInt(board.height()));
            } while (board.isBlocked(pos) || pos.equals(board.getStartGate()) || pos.equals(board.getEndGate()));
            wizards.add(new Wizard(pos));
        }

        for (int i = 0; i < totalChasers; i++) { //chasers
            Point2 pos;
            do {
                pos = new Point2(rng.nextInt(board.width()), rng.nextInt(board.height()));
            } while (board.isBlocked(pos) || pos.equals(board.getStartGate()) || pos.equals(board.getEndGate()));
            wizards.add(new ChaserWizard(pos));
        }

        this.exitPortal = null;
        this.tick = 0L;
        this.running = true;


        // Spawn x crystals randomly (as of right now)
        Random rand = new Random();
        for (int i = 0; i < totalCrystals; i++) {
            Point2 pos;
        do {
            pos = new Point2(rand.nextInt(Constants.GRID_TILES), rand.nextInt(Constants.GRID_TILES));
        } while (!board.cell(pos).type().equals(CellType.EMPTY) || crystals.containsKey(pos) || traps.containsKey(pos));
            Crystal c = new Crystal(pos);
            crystals.put(pos, c);

        // spawn x dark poison traps
        for (int j = 0; j < totalTraps; j++) {
            //Point2 posT;
            do {
                pos = new Point2(rand.nextInt(Constants.GRID_TILES), rand.nextInt(Constants.GRID_TILES));
            } while (!board.cell(pos).type().equals(CellType.EMPTY) || crystals.containsKey(pos));
                DarkPoison t = new DarkPoison(pos);
                traps.put(pos, t);
            }
        }       
        clock.start();
    }

    /**
     * Updates the game state for one frame.
     * Handles player movement, entity updates, collisions, and win/lose conditions.
     */
    public void step() {
        if (!running) return;
        clock.update();
        Direction dir = input.pollDirection();
        if (dir != Direction.NONE && witch != null) {
            witch.move(dir, board);
        }


        List<Wizard.Fireball> spawned = new ArrayList<>();
        for (Wizard wz : wizards) {
            if (wz instanceof ChaserWizard) {
            ChaserWizard cw = (ChaserWizard) wz;
            cw.update(board, witch.getPos());
            if (cw.getPos().equals(witch.getPos())) { // chaser touches the witch
                gameLost();
                return;
            }
            } else {
            spawned.addAll(wz.update(board));
            if (wz.getPos().equals(witch.getPos())) {
                System.out.println("Wizard hit");
            }
            }
        }
        fireballs.addAll(spawned);

        for (int i = fireballs.size() - 1; i >= 0; i--) {//check for fireball collisions
            Wizard.Fireball f = fireballs.get(i);
            f.step(board);
            if (!f.isAlive()) {
                fireballs.remove(i);
                continue;
            }
            if (f.getPos().equals(witch.getPos())) {// fireball hits witch decrement score by 50
                score.subtract(50);
                fireballs.remove(i);
            }
        }

        // if witch is on bonus sigil
        Point2 witchPos = witch.getPos();
        if (bonusSigils.containsKey(witchPos)) {
            // add points
            score.add(200);
            bonusSigils.remove(witchPos);
        }

        List<Point2> expired = new ArrayList<>();
        for (var entry : bonusSigils.entrySet()) {
            BonusSigil sigil = entry.getValue();
            if (sigil.tick()) {
                expired.add(entry.getKey());
            }
        }
        expired.forEach(bonusSigils::remove);
        

          // if witch on crystals collect
        if (crystals.containsKey(witchPos)) {
            crystalsCollected++;
            crystals.remove(witchPos);
            // add points
            score.add(100);
        }

        // if witch steps into trap
        if (traps.containsKey(witchPos)) {
            score.subtract(50);
            loseHeart();
            traps.remove(witchPos);
            System.out.println("Ouch! You stepped in poison!");

            if (isDead()) {
                running = false;
                System.out.println("Game Over!");
            }
        }

        if (tick % 100 == 0) {
            Random rand = new Random();
            Point2 p;
            do {
                p = new Point2(rand.nextInt(board.width()), rand.nextInt(board.height()));
            
            } while (board.isBlocked(p) || crystals.containsKey(p) || traps.containsKey(p));
            BonusSigil sigil = new BonusSigil(p, 150); 
            bonusSigils.put(p, sigil);
        }

        // Check win condition: witch on end gate
        if (witch != null && board != null && witch.getPos().equals(board.getEndGate())) {
            if (crystalsCollected == totalCrystals) {
                gameWon();
            } else {
                System.out.println("Collect all crystals to open exit");
            }
        }
        tick++;
    }

    /**
     * Gets the game board.
     * @return the board
     */
    public Board getBoard() { return board; }
    
    /**
     * Gets the player's witch character.
     * @return the witch entity
     */
    public Witch getWitch() { return witch; }
    
    /**
     * Gets all the wizards in the game.
     * @return list of wizard entities
     */
    public List<Wizard> getWizards() { return wizards; }
    
    /**
     * Gets the exit portal.
     * @return the exit portal, or null if not spawned
     */
    public ExitPortal getExitPortal() { return exitPortal; }
    
    /**
     * Gets the input handler.
     * @return the input handler
     */
    public InputHandler getInput() { return input; }
    
    /**
     * Checks if the player has won.
     * @return true if the game is won
     */
    public boolean isWon() { return won; }
    
    /**
     * Gets the game clock.
     * @return the clock
     */
    public Clock getClock() { return clock; }
    
    /**
     * Gets the score tracker.
     * @return the score object
     */
    public Score getScore() { return score; }
    
    /**
     * Gets the current number of hearts (health).
     * @return number of hearts remaining
     */
    public int getHearts() { return hearts;}
    
    /**
     * Decreases the player's health by one heart.
     */
    public void loseHeart() { if (hearts > 0) hearts--;}
    
    /**
     * Checks if the player is dead.
     * @return true if hearts are zero or less
     */
    public boolean isDead() { return hearts <= 0;}
    
    /**
     * Gets the number of crystals still needed to collect.
     * @return remaining crystals to collect
     */
    public int getRemainingCrystals() {
        return totalCrystals - crystalsCollected;
    }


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

    /**
     * Handles the win condition when player completes the game.
     */
    private void gameWon() {
        SoundManager.playWinSound();
        clock.update();
        running = false;
        won = true;
        System.out.println("You won the game!");
    }
    
    /**
     * Handles the lose condition when player dies.
     */
    private void gameLost() {
        SoundManager.playLoseSound();
        clock.update();
        running = false;
        won = false;
        hearts = 0; 
        System.out.println("You lost the game!");
    }


    /**
     * Win handler checker
     * @return the winHandler flag
     */
    public boolean isWinHandler() {
        return winHandler;
    }

    /** 
     * Set win handler
     * @param b boolean to set win handler
     */
    public void setWinHandler(boolean b) {
        this.winHandler = b;
    }
}
