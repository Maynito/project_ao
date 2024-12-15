package game.view;

import game.controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

// This class is responsible for displaying the win screen
public class WinView {
    private Controller controller;
    private Stage stage;

    public WinView (Stage stage, Controller controller) {
        this.stage = stage;
        this.controller = controller;
    }

    // This method displays the win screen
    public void showWin (Stage stage) {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);

        // Title of the win screen
        Label title = new Label("YOU WON !!!!");
        title.setFont(new Font(30));

        // Button to go back to the main menu
        Button backButton = new Button("Back to Main Menu");
        backButton.setOnAction(e -> {
            controller.setAutomataState(game.controller.Automata.State.MAIN_MENU);
            MainMenuView mainMenuView = new MainMenuView(stage, controller);
            mainMenuView.showMainMenu(stage);
        });

        layout.getChildren().addAll(title, backButton);

        // Display the scene
        Scene scene = new Scene(layout, 300, 200);
        stage.setScene(scene);
        stage.show();
    }
}
