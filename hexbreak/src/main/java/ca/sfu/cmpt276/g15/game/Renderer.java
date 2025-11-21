package ca.sfu.cmpt276.g15.game;

import java.io.InputStream;
import java.util.EnumMap;
import java.util.Map;

import ca.sfu.cmpt276.g15.App;
import ca.sfu.cmpt276.g15.GameSound.SoundManager;
import ca.sfu.cmpt276.g15.entity.Wizard;
import ca.sfu.cmpt276.g15.world.Board;
import ca.sfu.cmpt276.g15.world.Cell;
import ca.sfu.cmpt276.g15.world.CellType;
import ca.sfu.cmpt276.g15.world.Direction;
import ca.sfu.cmpt276.g15.world.Point2;
import javafx.animation.AnimationTimer;
import javafx.geometry.VPos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;


/**
 * Handles all the drawing and rendering for the game.
 * Uses JavaFX Canvas to draw the game board, entities, and UI.
 */
public class Renderer {
    private final Game gameRef;
    private final Group root = new Group();
    private final Canvas canvas = new Canvas(Constants.WINDOW_PX, Constants.WINDOW_PX);
    private final GraphicsContext g = canvas.getGraphicsContext2D();
    private double winTextAlpha = 1.0;
private boolean fadingOut = true;
private double winTextOffset = 0;
private boolean winTextUp = true;


    private final Map<CellType, Image> tiles = new EnumMap<>(CellType.class);
    // sprite images optional; not used yet
    private Image exitImg;      // optional
    private Image witchImg;
    private Image wizardImg;
    private Image chaserImg;
    private Image fireballImg;

    private AnimationTimer timer;

    /**
     * Creates a new renderer for the given game.
     * @param game the game instance to render
     */
    public Renderer(Game game) {
        this.gameRef = game;
        root.getChildren().add(canvas);
        loadTiles();
        // You can also load entity sprites here if you add them later
    }

    /**
     * Gets the root node for the scene.
     * @return the root group
     */
    public Group root() { return root; }
    
    /**
     * Gets the canvas width.
     * @return width in pixels
     */
    public int width()  { return (int) canvas.getWidth();  }
    
    /**
     * Gets the canvas height.
     * @return height in pixels
     */
    public int height() { return (int) canvas.getHeight(); }

    /**
     * Loads all the tile and sprite images from resources.
     */
    private void loadTiles() {
        tiles.put(CellType.EMPTY,   load("/ca/sfu/cmpt276/g15/resources/empty.png"));
        tiles.put(CellType.WALL,    load("/ca/sfu/cmpt276/g15/resources/wall.png"));
        tiles.put(CellType.BARRIER_H, load("/ca/sfu/cmpt276/g15/resources/barrier_h.png"));
        tiles.put(CellType.BARRIER_V, load("/ca/sfu/cmpt276/g15/resources/barrier_v.png"));
        tiles.put(CellType.START,   load("/ca/sfu/cmpt276/g15/resources/start.png"));
        tiles.put(CellType.END,     load("/ca/sfu/cmpt276/g15/resources/end.png"));
        witchImg    = load("/ca/sfu/cmpt276/g15/resources/witch.png");
        wizardImg   = load("/ca/sfu/cmpt276/g15/resources/wizard.png");
        chaserImg   = load("/ca/sfu/cmpt276/g15/resources/chaser_wizard.png");
        fireballImg = load("/ca/sfu/cmpt276/g15/resources/fireball.png");
    }

    /**
     * Loads an image from the resources folder.
     * @param path the resource path
     * @return the loaded image
     * @throws IllegalStateException if the resource is missing
     */
    private Image load(String path) {
        InputStream in = Renderer.class.getResourceAsStream(path);
        if (in == null) {
            throw new IllegalStateException("Missing resource: " + path + " (place PNGs in src/main/resources...)");
        }
        return new Image(in, Constants.TILE_PX, Constants.TILE_PX, false, false);
    }

    /**
     * Attaches keyboard input handlers to the scene.
     * @param scene the scene to attach input to
     */
    public void attachInput(Scene scene) {
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case W, UP    -> gameRef.getInput().onKeyPressed(Direction.NORTH);
                case S, DOWN  -> gameRef.getInput().onKeyPressed(Direction.SOUTH);
                case A, LEFT  -> gameRef.getInput().onKeyPressed(Direction.WEST);
                case D, RIGHT -> gameRef.getInput().onKeyPressed(Direction.EAST);
                default -> {}
            }
        });
    }

    /**
     * Starts the game loop and begins rendering.
     * @param game the game instance to render
     */
    public void start(Game game) {
        if (!game.isRunning()) game.start();
        SoundManager.playBackgroundMusic();
        timer = new AnimationTimer() {
            private long last = 0;

            @Override public void handle(long now) {
                if (last == 0 || (now - last) > 100_000_000L) {
                    game.step();
                    draw(game);
                    last = now;
                }
            }
        };

        timer = new AnimationTimer() {
    private long last = 0;

    @Override public void handle(long now) {
        if (last == 0 || (now - last) > 100_000_000L) {

            if (game.isWon()) {
                if (fadingOut) {
                    winTextAlpha -= 0.02;
                    if (winTextAlpha <= 0.4) fadingOut = false;
                } else {
                    winTextAlpha += 0.02;
                    if (winTextAlpha >= 1.0) fadingOut = true;
                }
            
    if (winTextUp) {
        winTextOffset -= 0.5;
        if (winTextOffset <= -10) winTextUp = false;
    } else {
        winTextOffset += 0.5;
        if (winTextOffset >= 10) winTextUp = true;
    }
}


            game.step();
            draw(game);
            last = now;
        }
    }
};

        timer.start();
    }

    /**
     * Draws the entire game frame.
     * Draws the board, entities, UI, and win/lose overlays.
     * @param game the game instance to draw
     */
    private void draw(Game game) {
        Board b = game.getBoard();
        if (b == null) return;
        final int T = Constants.TILE_PX;

        // Draw tiles
        for (int y = 0; y < b.height(); y++) {
            for (int x = 0; x < b.width(); x++) {
                Cell c = b.cell(new Point2(x, y));
                Image img = tiles.get(c.type());
                if (img != null) g.drawImage(img, x * T, y * T);
            }
        }
        
        //draw crystals needed to collect
        g.setFill(Color.BLUE);
        for (Point2 c : game.getCrystals().keySet()) {
            double cx = c.x * T + T / 2.0;
            double cy = c.y * T + T / 2.0;
            double s = T / 2.5; // diamond size
            double[] xPoints = {cx, cx + s, cx, cx - s};
            double[] yPoints = {cy - s, cy, cy + s, cy};
            g.fillPolygon(xPoints, yPoints, 4);
        }

        // draw bonus sigils
        g.setFill(Color.SILVER);
        for (Point2 c : game.getBonusSigils().keySet()) {
            double cx = c.x * T + T / 2.0;
            double cy = c.y * T + T / 2.0;
            double s = T / 2.5; // diamond size
            double[] xPoints = {cx, cx + s, cx, cx - s};
            double[] yPoints = {cy - s, cy, cy + s, cy};
            g.fillPolygon(xPoints, yPoints, 4);
        }

        //draw dark poison trap
        g.setFill(Color.BLACK);
        for (Point2 t : game.getTraps().keySet()) {
            double cx = t.x * T + T / 2.0;
            double cy = t.y * T + T / 2.0;
            double r = T / 3.0;
            g.fillOval(cx - r, cy -r, 2*r, 2*r);
        }

        // Draw exit portal tile image if you add one and it’s active
        if (game.getExitPortal() != null && exitImg != null) {
            Point2 end = b.getEndGate();
            g.drawImage(exitImg, end.x * T, end.y * T);
        }

        // Draw witch (simple rectangle for now; swap to sprite if you add it)
        if (game.getWitch() != null) {
            var witchPos = game.getWitch().getPos();
            g.drawImage(witchImg, witchPos.x * T, witchPos.y * T, T, T);
        }

        // Draw wizards (no-op for now, list likely empty)
        for (Wizard wz : game.getWizards()) {
            var p = wz.getPos();
            if (wz instanceof ca.sfu.cmpt276.g15.entity.ChaserWizard) {
                g.drawImage(chaserImg, p.x * T, p.y * T, T, T);
            } else {
                g.drawImage(wizardImg, p.x * T, p.y * T, T, T);
            }
        }

        // Draw fireballs
        var balls = game.getFireballs();
        if (balls != null && !balls.isEmpty()) {
            for (Wizard.Fireball f : balls) {
                var p = f.getPos();
                if (fireballImg != null) {
                    g.drawImage(fireballImg, p.x * T, p.y * T, T, T);
                } else {
                    g.setFill(Color.RED);
                    double r = T * 0.3;
                    double cx = p.x * T + (T - r) / 2.0;
                    double cy = p.y * T + (T - r) / 2.0;
                    g.fillOval(cx, cy, r, r);
                }
            }
        }


        g.save();

        // Optional background bar at top
        g.setFill(Color.rgb(20, 20, 20, 0.7)); // semi-transparent dark bar
        g.fillRect(0, 0, canvas.getWidth(), 35);

        // Text style
        g.setFill(Color.WHITE);
        g.setFont(new Font("ByteBounce", 30));

        double w = canvas.getWidth();
        // Timer
        String time = game.getClock().getElapsedTime();
            g.fillText("Time: " + time, 20, 25);
        
        // hearts
        g.setFill(Color.WHITE);
        g.fillText("Hearts: ", 180, 25);

        int hearts = game.getHearts();
        double heartSize = 13;
        double startX = 265;
        double startY = 12;
        for (int i = 0; i < hearts; i++) {
            double x = startX + i * (heartSize + 8);
            double y = startY;
            //g.fillOval(x, y, heartSize, heartSize);

            // pixel heart
            g.setFill(Color.RED);
            g.fillArc(x, y - heartSize / 2 + 4, heartSize / 2, heartSize / 2, 0, 180, javafx.scene.shape.ArcType.ROUND);
            g.fillArc(x + heartSize / 2 , y - heartSize / 2 + 4, heartSize / 2, heartSize / 2, 0, 180, javafx.scene.shape.ArcType.ROUND);
            g.fillPolygon(
                new double[]{x - 1, x + heartSize + 1, x + heartSize / 2},
                new double[]{y, y, y + heartSize / 1.2},
                3);
        }


        // Score
        g.setFill(Color.WHITE);
        int score = game.getScore().getTotal();
            g.fillText("Score: " + score, w / 2 - 40, 25);

        // Crystals remaining
        int remaining = game.getRemainingCrystals();
        g.fillText("Crystals: " + remaining, w - 150, 25);

        g.restore();


        // Win overlay
        if (game.isWon()) {
            double h = canvas.getHeight();
            g.save();
            g.setGlobalAlpha(0.65);
            g.setFill(Color.GREY);
            g.fillRect(0, 0, w, h);
            g.restore();

            g.save();
            g.setGlobalAlpha(winTextAlpha);
            g.setFill(Color.WHITE);
            g.setFont(new Font("ByteBounce", 68));
            g.setTextAlign(TextAlignment.CENTER);
            g.setTextBaseline(VPos.CENTER);
            g.fillText("You Won!", w / 2.0 - 20, h / 2.0 + winTextOffset);
            g.restore();

            // trigger win screen
            if (!game.isWinHandler()) {
                game.setWinHandler(true);

                javafx.animation.PauseTransition delay = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(2.5));
                delay.setOnFinished(e -> {
                    javafx.application.Platform.runLater(() -> {
                        App.getInstance().showOptionScreen(App.getMainStage());
                    });
                });
                delay.play();
            }
        }

        // Lose overlay
        if (game.isDead()) {
            double x = canvas.getWidth();
            double y = canvas.getHeight();
            g.save();
            g.setGlobalAlpha(0.65);
            g.setFill(Color.GREY);
            g.fillRect(0,0,x,y);
            g.restore();

            g.save();
            g.setGlobalAlpha(1.0);
            g.setFill(Color.RED);
            g.setFont(new Font("ByteBounce", 68));
            g.setTextAlign(TextAlignment.CENTER);
            g.setTextBaseline(VPos.CENTER);
            g.fillText("Game Over!", x / 2.0 - 20, y / 2.0);
            g.restore();

            // menu for options
            if (!game.isWinHandler()) {
                game.setWinHandler(true);
                
                javafx.animation.PauseTransition delay = new javafx.animation.PauseTransition(javafx.util.Duration.seconds(2.5));
                delay.setOnFinished(e -> {
                    javafx.application.Platform.runLater(() -> {
                        App.getInstance().showOptionScreen(App.getMainStage());
                    });
                });
                delay.play();
            }
        }
    }

    /**
     * Stops the game
     */
    public void stop() {
        if (timer != null) {
            timer.stop();
        }
    }
}
