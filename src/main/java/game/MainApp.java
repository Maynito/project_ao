package game;

import javafx.application.Application;
import javafx.stage.Stage;
import game.controller.Controller;
import game.model.Model;
import game.view.View;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import game.controller.Automata;


public class MainApp extends Application {

    private RealTimeSystem realTimeSystem;

    @Override
    public void start(Stage stage) {
        Automata automata = new Automata();
        Model model = new Model();
        View view = new View(stage);
        Controller controller = new Controller(view, model, automata, stage);

        // Set the controller in the view
        controller.initializeView();

        controller.initializeViewActions();

        Manager manager = new Manager();
        realTimeSystem = new RealTimeSystem(manager);
        realTimeSystem.start();

    }

    public void stop() {
        if (realTimeSystem != null) {
            realTimeSystem.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

}
