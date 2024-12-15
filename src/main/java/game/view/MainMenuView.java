package game.view;

import game.controller.Automata;
import game.controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

// This class is responsible for displaying the main menu
public class MainMenuView {

    private Controller controller;
    private Stage stage;


    public MainMenuView(Stage stage, Controller controller) {
        this.stage = stage;
        this.controller = controller;
    }

    // This method displays the main menu
    public void showMainMenu(Stage stage) {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);

        // Title of the main menu
        Label title = new Label("Main Menu");
        title.setFont(new Font(20));

        // Buttons to play on the default map, play on a random map, show the rules or quit the game
        Button playDefaultButton = new Button("Play on Default Map");
        Button playRandomButton = new Button("Play on Random Map");
        Button rulesButton = new Button("Rules");
        Button quitButton = new Button("Quit Game");

        playDefaultButton.setOnAction(e -> {
            // Transition to the game state
            controller.setAutomataState(Automata.State.GAME_FILE);
        });

        playRandomButton.setOnAction(e -> {
            // Transition to the game state but with a random map
            controller.setAutomataState(Automata.State.GAME_RANDOM);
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

        layout.getChildren().addAll(title, playDefaultButton, playRandomButton, rulesButton, quitButton);

        // Display the scene
        Scene scene = new Scene(layout, 300, 300);
        stage.setScene(scene);
        stage.show();
    }
}

