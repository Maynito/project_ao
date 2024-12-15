package game.controller;

import game.model.buildings.Building;
import game.model.ressources.Ressource;
import game.view.*;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import game.model.Model;
import javafx.stage.Stage;

import java.util.Map;

public class Controller {

    private View view;
    private Model model;
    private Automata automata;
    private Stage stage;

    MainMenuView mainMenuView;
    GameView gameView;
    RulesView rulesView;
    GameOverView gameOverView;
    WinView winView;

    public Controller(View view, Model model, Automata automata, Stage stage) {
        this.view = view;
        this.model = model;
        this.automata = automata;
        this.stage = stage;
        mainMenuView = new MainMenuView(stage, this);
        gameView = new GameView(stage, this);
        rulesView = new RulesView(stage, this);
        gameOverView = new GameOverView(stage, this);
        winView = new WinView(stage, this);
        initializeViewActions();
    }

    public Controller getInstance() {
        return this;
    }

    public void initializeViewActions() {
        gameView.getTimeline().getKeyFrames().clear();
        gameView.getTimeline().stop();
        switch (automata.getCurrentState()) {
            case MAIN_MENU:
                mainMenuView.showMainMenu(stage);
                break;
            case GAME:
                model = new Model();
                gameView = new GameView(stage, this);
                gameView.showGame(stage);
                break;
            case RULES:
                rulesView.showRules(stage);
                break;
            case QUIT:
                break;
            case GAME_OVER:
                gameOverView.showGameOver(stage);
                break;
            case WIN:
                winView.showWin(stage);
                break;

            default:
                throw new IllegalStateException("Unknown state: " + automata.getCurrentState());
        }
    }

    public void initializeView() {
        this.view.setController(this);
    }

    public Ressource getRessource(Ressource.ResourceType type) {
        return model.getRessource(type);
    }

    public void addBuilding(Map<Ressource.ResourceType, Integer> requiredResources, Map<Ressource.ResourceType, Integer> production, Map<Ressource.ResourceType, Integer> consumption, int i, int j) {
        model.addBuilding(requiredResources, production, consumption, i, j);
    }

    public void checkRessources(Map<Ressource.ResourceType, Integer> requiredResources) throws IllegalArgumentException {
        model.checkRessources(requiredResources);
    }

    public void removeRessources(Map<Ressource.ResourceType, Integer> requiredResources) {
        model.removeRessources(requiredResources);
    }

    public void removeBuilding(int i, int j) {
        model.removeBuilding(i, j);
    }

    public void updateRessources() {
        try {
            model.updateRessources();
        } catch (OutOfMemoryError e) {
            setAutomataState(Automata.State.WIN);
        }
    }

    public void setAutomataState(Automata.State state) {
        automata.setCurrentState(state);
        initializeViewActions();
    }



}
