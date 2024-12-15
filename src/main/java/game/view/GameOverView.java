package game.view;

import game.controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class GameOverView {

    private Controller controller;
    private Stage stage;

    public GameOverView (Stage stage, Controller controller) {
        this.stage = stage;
        this.controller = controller;
    }

    public void showGameOver (Stage stage) {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);

        Label title = new Label("YOU LOST");
        title.setFont(new Font(30));

        Button backButton = new Button("Back to Main Menu");
        backButton.setOnAction(e -> {
            controller.setAutomataState(game.controller.Automata.State.MAIN_MENU);
            MainMenuView mainMenuView = new MainMenuView(stage, controller);
            mainMenuView.showMainMenu(stage);
        });

        layout.getChildren().addAll(title, backButton);

        Scene scene = new Scene(layout, 300, 200);
        stage.setScene(scene);
        stage.show();
    }
}
