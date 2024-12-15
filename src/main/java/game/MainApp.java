package game;

import javafx.application.Application;
import javafx.stage.Stage;
import game.controller.Controller;
import game.model.Model;
import game.view.View;
import game.controller.Automata;


// Launches the application
public class MainApp extends Application {

    // Starts the application
    @Override
    public void start(Stage stage) {
        // Create the MVC components
        Automata automata = new Automata();
        Model model = new Model();
        View view = new View(stage);
        Controller controller = new Controller(view, model, automata, stage);

        // Set the controller in the view
        controller.initializeView();

        controller.initializeViewActions();
    }

    // Launches the application
    public static void main(String[] args) {
        launch(args);
    }
}
