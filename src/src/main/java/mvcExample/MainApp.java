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



public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        Model model = new Model();
        View view = new View(stage);
        Controller controller = new Controller(view, model);

        view.showMainMenu(stage);

    }

}
