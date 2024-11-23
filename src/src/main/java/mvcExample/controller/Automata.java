package mvcExample.controller;

public class Automata {

    private State currentState;

    public Automata() {
        currentState = State.MAIN_MENU; // etat initial
    }

    public State getCurrentState() {
        return currentState;
    }
    public void transitionTo(State newState) {
        System.out.println("Transition from " + currentState + " to " + newState);
        currentState = newState;
    }
}