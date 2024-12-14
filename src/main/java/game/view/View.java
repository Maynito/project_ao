package game.view;

import javafx.stage.Stage;
import game.controller.Automata;


public class View {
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
