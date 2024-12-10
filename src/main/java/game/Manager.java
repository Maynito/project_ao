package game;


import game.view.GameView;

public class Manager {


    public static void main(String[] args) {
        System.out.println("Hello World!");
    }

    public void update() {

    }

    public void processCommand(String input) {
        if (input.equals("run")) {
//            System.out.println("Commande 'run' reçue");
        } else {
            System.out.println("Commande inconnue");
        }
    }
}