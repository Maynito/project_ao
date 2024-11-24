package mvcExample;

import javafx.application.Application;
import javafx.stage.Stage;
import mvcExample.controller.Controller;
import mvcExample.model.Model;
import mvcExample.view.View;
import java.util.Random;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import mvcExample.controller.Automata;
import mvcExample.Manager;
import mvcExample.RealTimeSystem;


public class MainApp extends Application {

    private RealTimeSystem realTimeSystem;

    @Override
    public void start(Stage stage) {
        Automata automata = new Automata();
        Model model = new Model();
        View view = new View(stage, automata);
        Controller controller = new Controller(view, model, automata, stage);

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
