package mvcExample.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import mvcExample.model.Model;
import mvcExample.view.View;
import mvcExample.controller.Automata;
import javafx.stage.Stage;
import mvcExample.controller.State;
import mvcExample.view.RulesView;
import mvcExample.view.GameView;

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

    public void initializeViewActions() {
        switch (automata.getCurrentState()) {
            case MAIN_MENU:
                view.showMainMenu(stage);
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
