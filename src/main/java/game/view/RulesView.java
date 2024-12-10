package game.view;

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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.VBox;
import game.controller.Automata;

public class RulesView {

    private Automata automata;
    private Stage stage;

    public RulesView(Stage stage, Automata automata) {
        this.stage = stage;
        this.automata = automata;
    }

    public void showRules(Stage stage) {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);

        Label title = new Label("Règles");
        title.setFont(new Font(20));

        TextArea rules = new TextArea();
        rules.setText("Voici les règles du jeu:\n\n1. Règle 1\n2. Règle 2\n3. Règle 3");

        Button backButton = new Button("Retour");
        backButton.setOnAction(e -> {
            automata.setCurrentState(Automata.State.MAIN_MENU);
            MainMenuView mainMenuView = new MainMenuView(stage, automata);
            mainMenuView.showMainMenu(stage);
        });

        layout.getChildren().addAll(title, rules, backButton);

        Scene scene = new Scene(layout, 300, 300);
        stage.setScene(scene);
        stage.show();
    }
}