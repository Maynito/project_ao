package game;
import game.view.GameLauncherView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {
        GameLauncherView game = new GameLauncherView(stage);
        Scene scene = new Scene(game, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Game");
        stage.show();
    }
}