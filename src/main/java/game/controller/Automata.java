package game.controller;

public class Automata {

    public enum State {
        MAIN_MENU,
        GAME,
        PAUSE_MENU,
        OPTIONS_MENU,
        QUIT,
        RULES
    }
    private State currentState;

    public Automata() {
        currentState = State.MAIN_MENU; // etat initial
    }

    public State getCurrentState() {
        return currentState;
    }
    public void setCurrentState(State nextState) {
        System.out.println("Changement d'état : " + currentState + " -> " + nextState);
        currentState = nextState;
        
    }
}