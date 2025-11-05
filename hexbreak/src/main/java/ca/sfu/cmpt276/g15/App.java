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
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.StageStyle;


public class App extends Application {
    @Override
    public void start(Stage stage) {
        Game game = new Game();     // your existing Game class
        Renderer renderer = new Renderer(game);

        Scene scene = new Scene(renderer.root(), renderer.width(), renderer.height());
        renderer.attachInput(scene);   // hook W/A/S/D into your InputHandler

        setStageTitle(stage);
        setStageStyle(stage);
        loadAppIcons(stage);
        stage.initStyle(StageStyle.DECORATED);


        stage.setScene(scene);
        stage.show();

        renderer.start(game); // starts the loop (AnimationTimer + game.step())
    }

    public static void main(String[] args) {
        launch(args);
    }

    // Accept Stage as a parameter to access it from start(), since there's no field 'stage'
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

        stage.initStyle(StageStyle.UNDECORATED);
        stage.initStyle(StageStyle.TRANSPARENT);
    }
}
