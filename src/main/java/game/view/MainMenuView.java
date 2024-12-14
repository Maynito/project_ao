package game.view;

import game.controller.Automata;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MainMenuView {

    private Automata automata;
    private Stage stage;


    public MainMenuView(Stage stage, Automata automata) {
        this.stage = stage;
        this.automata = automata;
    }

    public void showMainMenu(Stage stage) {

        System.out.println("Showing main menu");
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);

        Label title = new Label("Accueil");
        title.setFont(new Font(20));

        Button playButton = new Button("Jouer");
        Button rulesButton = new Button("Règles");
        Button quitButton = new Button("Quitter");

        playButton.setOnAction(e -> {
            // Transition to the game state
            automata.setCurrentState(Automata.State.GAME);
            GameView gameView = new GameView(stage, automata);
            gameView.showGame(stage);
        });

        rulesButton.setOnAction(e -> {
            // Show the rules
            automata.setCurrentState(Automata.State.PAUSE_MENU);
            RulesView rulesView = new RulesView(stage, automata);
            rulesView.showRules(stage);
        });

        quitButton.setOnAction(e -> {
            // Quit the game
            automata.setCurrentState(Automata.State.QUIT);
            System.exit(0);
        });

        layout.getChildren().addAll(title,playButton, rulesButton, quitButton);

        Scene scene = new Scene(layout, 300, 300);
        stage.setScene(scene);
        stage.show();
    }
}

