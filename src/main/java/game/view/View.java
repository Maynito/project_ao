package game.view;

import game.controller.Controller;
import javafx.stage.Stage;

public class View {
    private Stage stage;
    private Controller controller;

    public View(Stage stage) {
        this.stage = stage;
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }
}
