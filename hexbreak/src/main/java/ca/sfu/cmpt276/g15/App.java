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

        // Main menu setup
        VBox menuRoot = new VBox(55);
        menuRoot.setAlignment(Pos.CENTER);
        menuRoot.setBackground(new Background(new BackgroundFill(Color.web("#87ADFF"), CornerRadii.EMPTY, Insets.EMPTY)));

        Button startButton = new Button("Start");
        Button optionsButton = new Button("Options");
        Button quitButton = new Button("Quit");
        
        // Title
        Label title = new Label("Hexbreak");
        title.setTextFill(Color.web("#FFFFFF"));
        title.setEffect(new DropShadow(5, Color.web("#ff00bfff")));
        title.setFont(javafx.scene.text.Font.font("Arial", 48));
        menuRoot.getChildren().add(title);
        // Button styles
        startButton.setStyle("-fx-font-size: 24px; -fx-padding: 10px 20px; -fx-background-color: #FFC000; -fx-text-fill: white;");
        optionsButton.setStyle("-fx-font-size: 24px; -fx-padding: 10px 20px; -fx-background-color: #FFC000; -fx-text-fill: white;");
        quitButton.setStyle("-fx-font-size: 24px; -fx-padding: 10px 20px; -fx-background-color: #FFC000; -fx-text-fill: white;");

        // Add buttons to menu
        menuRoot.getChildren().addAll(startButton, optionsButton, quitButton);
        Scene menuScene = new Scene(menuRoot, 800, 800, Color.BLACK);
        stage.setScene(menuScene);
        stage.show();

        // Button logic
        startButton.setOnAction(e -> startGame(stage));
        quitButton.setOnAction(e -> stage.close());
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
}
