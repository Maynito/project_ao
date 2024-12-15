package game.controller;

public class Automata {

    public enum State {
        MAIN_MENU,
        GAME,
        PAUSE_MENU,
        OPTIONS_MENU,
        QUIT,
        RULES,
        GAME_OVER,
        WIN
    }
    private State currentState;

    public Automata() {
        currentState = State.MAIN_MENU; // Initial state
    }

    public State getCurrentState() {
        return currentState;
    }
    public void setCurrentState(State nextState) {
        currentState = nextState;
        
    }
}