package ca.sfu.cmpt276.g15;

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

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // Stage configuration
        setStageTitle(stage);
        setStageStyle(stage);
        loadAppIcons(stage);
        stage.initStyle(StageStyle.DECORATED);

        showMenuScreen(stage);
    }

    // Button Factory
    public Button createButton(String text, String colour, int fontSize) {
        // Create and style button
        Button button  = new Button(text);
        button.setStyle(String.format("-fx-font-size: %dpx; -fx-padding: 10px 20px; -fx-background-color: %s; -fx-text-fill: white;", fontSize, colour));
        return button;
    }

    // Start the actual game
    private void startGame(Stage stage) {
        Game game = new Game();
        Renderer renderer = new Renderer(game);

        Scene gameScene = new Scene(renderer.root(), renderer.width(), renderer.height());
        renderer.attachInput(gameScene);

        stage.setScene(gameScene);
        renderer.start(game);
    }

    public static void main(String[] args) {
        launch(args);
    }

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

    private void setStageTitle(Stage stage) {
        stage.setTitle("Hexbreak");
    }

    private void setStageStyle(Stage stage) {
        stage.setResizable(false);
        // Keep window controls visible for testing
        stage.initStyle(StageStyle.DECORATED);
    }

    // Menu screen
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
        Button startButton = createButton("Start Game", "#FFC000", 24);
        Button optionsButton = createButton("Options", "#FFC000", 24);
        Button quitButton = createButton("Quit", "#FFC000", 24);
        



        // Add buttons to menu
        menuRoot.getChildren().addAll(startButton, optionsButton, quitButton);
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

    // Create win screen
    private void showWinScreen(Stage stage) {
        StackPane winRoot = new StackPane();
        winRoot.setBackground(new Background(new BackgroundFill(Color.web("#000000"), CornerRadii.EMPTY, Insets.EMPTY)));

        Label winLabel = new Label("You Win!");
        winLabel.setTextFill(Color.web("#00FF00"));
        winLabel.setEffect(new DropShadow(5, Color.web("#00FF00")));
        winLabel.setFont(javafx.scene.text.Font.font("Arial", 48));
        winRoot.getChildren().add(winLabel);
        Button exitButton = createButton("Exit", "#FF0000", 24);
        exitButton.setOnAction(e -> stage.close());
        Button restartButton = createButton("Restart", "#00FF00", 24);
        restartButton.setOnAction(e -> startGame(stage));
    

        Scene winScene = new Scene(winRoot, 800, 800, Color.BLACK);
        stage.setScene(winScene);
    }

}
