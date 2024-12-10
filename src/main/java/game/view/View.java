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



}
