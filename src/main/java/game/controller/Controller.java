package game.controller;

import game.model.ressources.Ressource;
import game.view.*;
import game.model.Model;
import javafx.stage.Stage;

import java.util.Map;

public class Controller {
    // Initialization of the MVC design pattern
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

        // Initialization of the views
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

    // Initialization of the actions that can be performed by the user via the Automata that is used to control the game
    public void initializeViewActions() {

        // We clear the timeline and stop it to avoid any conflicts
        gameView.getTimeline().getKeyFrames().clear();
        gameView.getTimeline().stop();

        switch (automata.getCurrentState()) {
            case MAIN_MENU:
                mainMenuView.showMainMenu(stage);
                break;

            // We start the game with a default map strored in /src/main/resources/map.txt
            case GAME_FILE:
                model = new Model();
                gameView = new GameView(stage, this);
                gameView.showGame(stage, false);
                break;

            // We start the game with a random map
            case GAME_RANDOM:
                model = new Model();
                gameView = new GameView(stage, this);
                gameView.showGame(stage, true);
                break;

            // We show the rules of the game
            case RULES:
                rulesView.showRules(stage);
                break;

            // We quit the game
            case QUIT:
                break;

            // We show the game over view because the player lost
            case GAME_OVER:
                gameOverView.showGameOver(stage);
                break;

            // We show the win view because the player won
            case WIN:
                winView.showWin(stage);
                break;

            default:
                throw new IllegalStateException("Unknown state: " + automata.getCurrentState());
        }
    }

    // Initialization of the view
    public void initializeView() {
        this.view.setController(this);
    }

    // Get a resource from the model
    public Ressource getRessource(Ressource.ResourceType type) {
        return model.getRessource(type);
    }

    // Adds a building to the BuildingManager of the model
    public void addBuilding(Map<Ressource.ResourceType, Integer> requiredResources, Map<Ressource.ResourceType, Integer> production, Map<Ressource.ResourceType, Integer> consumption, int i, int j) {
        model.addBuilding(requiredResources, production, consumption, i, j);
    }

    // Checks if the resources are available, if not, throws an exception and we catch it in the view to display a message to the user
    public void checkRessources(Map<Ressource.ResourceType, Integer> requiredResources) throws IllegalArgumentException {
        model.checkRessources(requiredResources);
    }

    // Removes an amount of resources by using the Map of resources
    public void removeRessources(Map<Ressource.ResourceType, Integer> requiredResources) {
        model.removeRessources(requiredResources);
    }

    // Destroys a building in the BuildingManager of the model
    public void removeBuilding(int i, int j) {
        model.removeBuilding(i, j);
    }

    // Updates the resources count in the model. This method is called every second by the timeline
    public void updateRessources() {
        try {
            model.updateRessources();
        } catch (OutOfMemoryError e) {
            setAutomataState(Automata.State.WIN);
        } catch (IllegalArgumentException e) {
            setAutomataState(Automata.State.GAME_OVER);
        }
    }

    // Sets the state of the automata and updates the view
    public void setAutomataState(Automata.State state) {
        automata.setCurrentState(state);
        initializeViewActions();
    }



}
