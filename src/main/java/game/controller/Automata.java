package game.controller;

// Automata is used to manage the states of the game : main menu, game, pause menu, options menu, etc.
public class Automata {

    // Enumerated type for the states of the automata
    public enum State {
        MAIN_MENU,
        GAME_FILE,
        GAME_RANDOM,
        PAUSE_MENU,
        QUIT,
        RULES,
        GAME_OVER,
        WIN
    }

    private State currentState;

    public Automata() {
        currentState = State.MAIN_MENU; // Initial state
    }

    // Getters and setters
    public State getCurrentState() {
        return currentState;
    }
    public void setCurrentState(State nextState) {
        currentState = nextState;
    }
}