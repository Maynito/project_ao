package game.view;

import game.controller.Controller;
import javafx.stage.Stage;

// This class represents the view of the game
public class View {
    private Stage stage;
    private Controller controller;

    public View(Stage stage) {
        this.stage = stage;
    }

    // Set the controller
    public void setController(Controller controller) {
        this.controller = controller;
    }
}
