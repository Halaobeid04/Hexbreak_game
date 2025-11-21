package ca.sfu.cmpt276.g15;

import javafx.scene.text.Font;
import ca.sfu.cmpt276.g15.game.Game;
import ca.sfu.cmpt276.g15.game.Renderer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.StageStyle;
import javafx.scene.control.Label;

/**
 * Main application class for Hexbreak game.
 * Sets up the JavaFX window and handles the menu screen.
 */
public class App extends Application {

    private static App instance;
    private static Stage mainStage;
    private Renderer renderer;

    /**
     * Starts the JavaFX application and shows the menu screen.
     * @param stage the main window stage
     */
    @Override
    public void start(Stage stage) {
        instance = this;
        mainStage = stage;
        loadFonts();
        // Stage configuration
        setStageTitle(stage);
        setStageStyle(stage);
        loadAppIcons(stage);
        stage.initStyle(StageStyle.DECORATED);

        showMenuScreen(stage);
    }

    /**
     * Creates a styled button for the menu.
     * @param text the button text
     * @param colour the background color as a hex string
     * @param fontSize the font size in pixels
     * @return a styled button
     */
    public Button createButton(String text, String colour, int fontSize) {
        // Create and style button
        Button button  = new Button(text);
        button.setStyle(String.format("-fx-font-family: 'ByteBounce'; -fx-font-size: %dpx; -fx-padding: 10px 20px; -fx-background-color: %s; -fx-text-fill: white;", fontSize, colour));
        return button;
    }

    /**
     * Load custom fonts
     */
    public void loadFonts() {
        var fontStream = App.class.getResourceAsStream(
            "/ca/sfu/cmpt276/g15/resources/ByteBounce.ttf");
        Font.loadFont(fontStream, 10);
        if (fontStream == null) {
            System.err.println("Failed to load font ByteBounce.ttf");
        }
    }

    /**
     * Initializes and starts the game.
     * @param stage the stage to display the game on
     */
    private void startGame(Stage stage) {
        Game game = new Game();
        if (renderer != null) {
            renderer.stop();
        }
        renderer = new Renderer(game);

        mainStage = stage;


        Scene gameScene = new Scene(renderer.root(), renderer.width(), renderer.height());
        renderer.attachInput(gameScene);

        stage.setScene(gameScene);
        renderer.start(game);
    }

    /**
     * Entry point for the application.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Loads all the app icons for the window.
     * @param stage the stage to set icons on
     */
    private void loadAppIcons(Stage stage) {
        stage.getIcons().addAll(
            new Image(App.class.getResourceAsStream("/ca/sfu/cmpt276/g15/resources/AppIcons/Assets.xcassets/AppIcon.appiconset/16.png")),
            new Image(App.class.getResourceAsStream("/ca/sfu/cmpt276/g15/resources/AppIcons/Assets.xcassets/AppIcon.appiconset/32.png")),
            new Image(App.class.getResourceAsStream("/ca/sfu/cmpt276/g15/resources/AppIcons/Assets.xcassets/AppIcon.appiconset/64.png")),
            new Image(App.class.getResourceAsStream("/ca/sfu/cmpt276/g15/resources/AppIcons/Assets.xcassets/AppIcon.appiconset/128.png")),
            new Image(App.class.getResourceAsStream("/ca/sfu/cmpt276/g15/resources/AppIcons/Assets.xcassets/AppIcon.appiconset/256.png")),
            new Image(App.class.getResourceAsStream("/ca/sfu/cmpt276/g15/resources/AppIcons/Assets.xcassets/AppIcon.appiconset/512.png")),
            new Image(App.class.getResourceAsStream("/ca/sfu/cmpt276/g15/resources/AppIcons/Assets.xcassets/AppIcon.appiconset/1024.png"))
        );
    }

    /**
     * Sets the window title.
     * @param stage the stage to set title on
     */
    private void setStageTitle(Stage stage) {
        stage.setTitle("Hexbreak");
    }

    /**
     * Configures the window style settings.
     * @param stage the stage to configure
     */
    private void setStageStyle(Stage stage) {
        stage.setResizable(false);
        // Keep window controls visible for testing
        stage.initStyle(StageStyle.DECORATED);
    }

    /**
     * Displays the main menu screen with buttons.
     * @param stage the stage to show the menu on
     */
    private void showMenuScreen(Stage stage) {
    Image bg = new Image(App.class.getResourceAsStream(
        "/ca/sfu/cmpt276/g15/resources/hexbreak800x800.png"));        
        javafx.scene.image.ImageView bgView = new javafx.scene.image.ImageView(bg);
        bgView.setFitWidth(800);
        bgView.setFitHeight(800);
        bgView.setPreserveRatio(false);
        bgView.setOpacity(1.0);
          // Main menu setup
        VBox menuRoot = new VBox(55);
        menuRoot.setAlignment(Pos.CENTER);
        menuRoot.setPadding(new Insets(200, 0, 0, 0)); 
        menuRoot.setBackground(Background.EMPTY); 
        menuRoot.setOpacity(1.0);

        // Buttons
        Button startButton = createButton("Start Game", "#FFC000", 34);
        Button quitButton = createButton("Quit", "#FFC000", 34);
        

        // Add glow effect to buttons
        startButton.setOnMouseEntered(e -> startButton.setEffect(new DropShadow(10, Color.web("#FF8C00"))));
        startButton.setOnMouseExited(e -> startButton.setEffect(new DropShadow(5, Color.web("#FFA500"))));
        quitButton.setOnMouseEntered(e -> quitButton.setEffect(new DropShadow(10, Color.web("#FF8C00"))));
        quitButton.setOnMouseExited(e -> quitButton.setEffect(new DropShadow(5, Color.web("#FFA500"))));
        



        // Add buttons to menu
        menuRoot.getChildren().addAll(startButton, quitButton);
        StackPane mainMenu = new StackPane();
        mainMenu.getChildren().addAll(bgView, menuRoot);

        Scene menuScene = new Scene(mainMenu, 800, 800);
        menuScene.setFill(Color.BLACK);
        mainMenu.setOpacity(1.0);
        stage.setScene(menuScene);
        stage.show();


        // Button logic
        startButton.setOnAction(e -> startGame(stage));
        quitButton.setOnAction(e -> stage.close());
    }

    /**
     * Shows the win screen when the player completes the game.
     * @param stage the stage to display the win screen on
     */
    public void showOptionScreen(Stage stage) {
        StackPane winRoot = new StackPane();
        Image bg = new Image(App.class.getResourceAsStream("/ca/sfu/cmpt276/g15/resources/hexbreak800x800.png"));
        javafx.scene.image.ImageView bgView = new javafx.scene.image.ImageView(bg);
        bgView.setFitWidth(800);
        bgView.setFitHeight(800);
        bgView.setPreserveRatio(false);
        bgView.setOpacity(1.0);
  
        Button exitButton = createButton("Exit", "#FF0000", 34);
        exitButton.setOnAction(e -> stage.close());
        exitButton.setOnMouseEntered(e -> exitButton.setEffect(new DropShadow(10, Color.web("#8B0000"))));
        exitButton.setOnMouseExited(e -> exitButton.setEffect(new DropShadow(5, Color.web("#FF0000"))));
        Button restartButton = createButton("Restart", "#00FF00", 34);
        restartButton.setOnAction(e -> startGame(stage));
        restartButton.setOnMouseEntered(e -> restartButton.setEffect(new DropShadow(10, Color.web("#006400"))));
        restartButton.setOnMouseExited(e -> restartButton.setEffect(new DropShadow(5, Color.web("#00FF00"))));
    
        VBox vbox = new VBox(20, restartButton, exitButton);
        vbox.setAlignment(Pos.CENTER);
        winRoot.getChildren().addAll(bgView, vbox);

        Scene winScene = new Scene(winRoot, 800, 800, Color.BLACK);
        stage.setScene(winScene);
    }

    /**
     * Gets the singleton instance of the App.
     * @return the App instance
     */
    public static App getInstance() {
        return instance;
    }

    /**
     * Gets the main application stage.
     * @return the main Stage
     */
    public static Stage getMainStage() {
        return mainStage;
    }

}
