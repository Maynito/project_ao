package game.controller;

import game.view.MainMenuView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import game.model.Model;
import game.view.View;
import javafx.stage.Stage;
import game.view.RulesView;
import game.view.GameView;

public class Controller {

    private View view;
    private Model model;
    private Automata automata;
    private Stage stage;

    public Controller(View view, Model model, Automata automata, Stage stage) {
        this.view = view;
        this.model = model;
        this.automata = automata;
        this.stage = stage;
        initializeViewActions();
    }

    public Controller getInstance() {
        return this;
    }

    public void initializeViewActions() {
        switch (automata.getCurrentState()) {
            case MAIN_MENU:
                MainMenuView mainMenuView = new MainMenuView(stage, automata);
                mainMenuView.showMainMenu(stage);
                break;
            case GAME:
                GameView gameView = new GameView(stage, automata);
                gameView.showGame(stage);
                break;
            case RULES:
                RulesView rulesView = new RulesView(stage, automata);
                rulesView.showRules(stage);
                break;
            case QUIT:
                // L'état QUIT ferme l'application, rien à faire ici
                break;

            default:
                throw new IllegalStateException("Unknown state: " + automata.getCurrentState());
        }
    }

}
