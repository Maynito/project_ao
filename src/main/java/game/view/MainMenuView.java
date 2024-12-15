package game.view;

import game.controller.Automata;
import game.controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MainMenuView {

    private Controller controller;
    private Stage stage;


    public MainMenuView(Stage stage, Controller controller) {
        this.stage = stage;
        this.controller = controller;
    }

    public void showMainMenu(Stage stage) {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);

        Label title = new Label("Main Menu");
        title.setFont(new Font(20));

        Button playButton = new Button("Play !");
        Button rulesButton = new Button("Rules");
        Button quitButton = new Button("Quit Game");

        playButton.setOnAction(e -> {
            // Transition to the game state
            controller.setAutomataState(Automata.State.GAME);
        });

        rulesButton.setOnAction(e -> {
            // Show the rules
            controller.setAutomataState(Automata.State.RULES);
        });

        quitButton.setOnAction(e -> {
            // Quit the game
            controller.setAutomataState(Automata.State.QUIT);
            System.exit(0);
        });

        layout.getChildren().addAll(title,playButton, rulesButton, quitButton);

        Scene scene = new Scene(layout, 300, 300);
        stage.setScene(scene);
        stage.show();
    }
}

