package mvcExample.view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import mvcExample.model.Model;
import java.util.Random;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.VBox;
import mvcExample.ressources.Ressource;
import mvcExample.controller.Automata;
import mvcExample.controller.State;


public class View {

    private Label label;
    private Button playButton;
    private Button quitButton;
    private Button rulesButton;

    private Stage stage;
    private Automata automata;

    private RulesView rulesView;
    private GameView gameView;

    public View(Stage stage, Automata automata) {
        this.stage = stage;
        this.automata = automata;
        this.rulesView = new RulesView(stage, automata);
        this.gameView = new GameView(stage, automata);
    }


    // Afficher un message dans une fenêtre popup
    public void showPopup(String message) {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL); // Modality to block interaction with main window
        popupStage.setTitle("Message");

        // Create the Label with the message
        Label messageLabel = new Label(message);

        // Create the "OK" Button to close the popup
        Button okButton = new Button("OK");
        okButton.setOnAction(e -> popupStage.close()); // Close the popup when clicked

        // VBox layout for the popup
        VBox popupLayout = new VBox(10, messageLabel, okButton);
        popupLayout.setPadding(new Insets(20));

        Scene popupScene = new Scene(popupLayout, 300, 150);
        popupStage.setScene(popupScene);
        popupStage.showAndWait(); // Show the popup and wait for it to be closed
    }

    public void setPlayButtonAction() {
        showMainMenu(stage);
    }

    public void setQuitButtonAction() {
        System.out.println("Quit action not yet implemented.");
    }

    public void setRulesButtonAction() {
        System.out.println("Rules action not yet implemented.");
    }

    public void showMainMenu(Stage stage) {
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
            gameView.showGame(stage);
        });

        rulesButton.setOnAction(e -> {
            // Show the rules
            automata.setCurrentState(Automata.State.PAUSE_MENU);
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
