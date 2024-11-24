package mvcExample;

import java.util.Scanner;
import mvcExample.Manager;

public class RealTimeSystem {

    private Manager manager;
    private Thread inputThread;
    private Thread autoRunThread;
    private boolean running = true;

    public RealTimeSystem(Manager manager) {
        this.manager = manager;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in); // Initialise le jeu

        inputThread = new Thread(() -> {
            while (running) {
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    manager.processCommand(input);
                }
            }
        });

        autoRunThread = new Thread(() -> {
            while (running) {
                try {
                    Thread.sleep(5000); // Attendre 5 secondes (ajustez selon vos besoins)
                    // Envoyer la commande qui fait évoluer le jeu
                    manager.processCommand("run");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        inputThread.setDaemon(true);
        autoRunThread.setDaemon(true);
        inputThread.start();
        autoRunThread.start();
    }

    public void stop() {
        running = false;
        if (inputThread != null) {
            inputThread.interrupt();
        }
        if (autoRunThread != null) {
            autoRunThread.interrupt();
        }
    }


}
