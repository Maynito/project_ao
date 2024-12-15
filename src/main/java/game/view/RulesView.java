package game.view;

import game.controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import javafx.scene.text.Font;
import javafx.scene.layout.VBox;
import game.controller.Automata;

// This class is responsible for displaying the rules of the game
public class RulesView {

    private Controller controller;
    private Stage stage;

    public RulesView(Stage stage, Controller controller) {
        this.stage = stage;
        this.controller = controller;
    }

    // This method displays the rules of the game
    public void showRules(Stage stage) {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);

        // Title of the rules
        Label title = new Label("Rules");
        title.setFont(new Font(20));

        // Text area with the rules of the game
        TextArea rules = new TextArea();
        rules.setText("The goal is to reach a number of 100 Tools\n" +
                "\nWe won't tell you what resources you need to reach this goal\n" +
                "\nYou will have to figure it out by yourself\n" +
                "\nGood luck !");

        // Button to go back to the main menu
        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            controller.setAutomataState(Automata.State.MAIN_MENU);
            MainMenuView mainMenuView = new MainMenuView(stage, controller);
            mainMenuView.showMainMenu(stage);
        });

        layout.getChildren().addAll(title, rules, backButton);

        // Display the scene
        Scene scene = new Scene(layout, 400, 300);
        stage.setScene(scene);
        stage.show();
    }
}