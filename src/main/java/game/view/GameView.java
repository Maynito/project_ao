package game.view;

import game.controller.Automata;
import game.ressources.Ressource;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;

public class GameView {

    private Label label;
    private Button playButton;
    private Button quitButton;
    private Button rulesButton;

    private Stage stage;
    private Automata automata;
    private boolean houseButtonClicked = false;

    int rows = 12;
    int cols = 12;

    int width = 60;
    int height = 60;


    public GameView(Stage stage, Automata automata) {
        this.stage = stage;
        this.automata = automata;
    }

    public void showGame(Stage stage) {

        Ressource rhum = new Ressource("Rhum", 0);

        stage.setTitle("Notre jeu de pirates");



        String[] imagesPath = {"/ground.png", "/herbe.png", "/water.png"};

        Image[] images = new Image[imagesPath.length];

        Image[][] board = new Image[rows][cols];

        // Chargement des images
        for (int i = 0; i < imagesPath.length; i++) {
            if (getClass().getResource(imagesPath[i]) == null) {
                System.out.println("Image introuvable : " + imagesPath[i]);
                continue;
            }
            images[i] = new Image(getClass().getResource(imagesPath[i]).toExternalForm());
        }

        Random rand = new Random();

        // valeur pour centrer la grille

        double totalGridWidth = cols * width;
        double totalGridHeight = rows * height;

        // canvas pour afficher la grille
        Canvas canvas = new Canvas(totalGridWidth, totalGridHeight);

        double marginX = (1920 - totalGridWidth) / 2;
        double marginY = (1080 - totalGridHeight) / 2;

        canvas.setLayoutX(marginX);
        canvas.setLayoutY(marginY);

        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Génération de la grille 2D
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                double x = j * width ;
                double y = i * height ;

                // Affichage de l'image
                int index = rand.nextInt(images.length);

                gc.drawImage(images[index], x, y, width, height);


                if (i == 0 && j == 0) {
                    // Affichage d'une maison
                    gc.drawImage(new Image(getClass().getResource("/house.png").toExternalForm()), x, y, width, height);
                }
            }
        }


        Pane pane = new Pane();

        // menu à gauche de la page

        VBox menu = new VBox();
        menu.setLayoutX(0);
        menu.setLayoutY(0);
        menu.setPrefWidth(100);
        menu.setPrefHeight(1080);
        menu.setSpacing(10);
        menu.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, null, null)));

        Label menuLabel = new Label("Menu");
        menuLabel.setFont(new Font(20));

        Button QuitButton = new Button("Quit");
        Button getRhumButton = new Button("Get Rhum");
        Button RestartButton = new Button("Restart");
        Button ConstructHouseButton = new Button("Construct House");

        menu.getChildren().addAll(menuLabel, QuitButton, getRhumButton, RestartButton, ConstructHouseButton);

        Button houseButton = new Button();
        VBox bottomMenu = new VBox();

        // menu en haut de la page avec les informations sur les ressources

        VBox topMenu = new VBox();
        topMenu.setLayoutX(100);
        topMenu.setLayoutY(0);
        topMenu.setPrefWidth(1820);
        topMenu.setPrefHeight(100);
        topMenu.setSpacing(10);

        // afficher le png de la ressource rhum
        ImageView rhumImageView = new ImageView(new Image(getClass().getResource("/rhum.png").toExternalForm()));
        rhumImageView.setFitWidth(50);
        rhumImageView.setFitHeight(50);

        Label rhumLabel = new Label("Rhum : " + rhum.getQuantity());
        rhumLabel.setFont(new Font(20));

        topMenu.getChildren().addAll(rhumImageView, rhumLabel);

        pane.getChildren().addAll(topMenu, menu, canvas);

        Scene scene = new Scene(pane, 1920, 1080);
        stage.setScene(scene);
        stage.show();

        ConstructHouseButton.setOnAction(e -> {
            // faire un menu en bas de la page
            bottomMenu.setLayoutX(100);
            bottomMenu.setLayoutY(900);
            bottomMenu.setPrefWidth(1820);
            bottomMenu.setPrefHeight(100);
            bottomMenu.setSpacing(10);
            bottomMenu.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, null, null)));

            ImageView houseImageView = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
            houseImageView.setFitWidth(width);
            houseImageView.setPreserveRatio(true);

            houseButton.setGraphic(houseImageView);

            bottomMenu.getChildren().addAll(houseButton);

            pane.getChildren().add(bottomMenu);


        });

        houseButton.setOnAction(e -> {

            houseButtonClicked = true;
            System.out.println("Selection d'une zone pour construire une maison");
            bottomMenu.getChildren().remove(houseButton);
            pane.getChildren().remove(bottomMenu);

        });



        AtomicReference<Double> CmouseX = new AtomicReference<>((double) 0);
        AtomicReference<Double> CmouseY = new AtomicReference<>((double) 0);

        ImageView previewHouseImageView = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
        previewHouseImageView.setPreserveRatio(true);
        previewHouseImageView.setFitWidth(width);
        pane.getChildren().add(previewHouseImageView);

        canvas.setOnMouseMoved(e -> {
            if (houseButtonClicked){
                CmouseX.set(e.getX());
                CmouseY.set(e.getY());

                int j = (int) ((CmouseX.get()) / width);
                int i = (int) (CmouseY.get() / height);

                System.out.println("i : " + i + " j : " + j);
                double x = j * width + marginX;
                double y = i * height + marginY;
                // Affichage de la maison

                previewHouseImageView.setOpacity(0.50);
                previewHouseImageView.setLayoutX(x);
                previewHouseImageView.setLayoutY(y);
            } else {
                previewHouseImageView.setOpacity(0);
            }
        });

        canvas.setOnMouseClicked(e -> {
            if (houseButtonClicked) {
                pane.getChildren().remove(previewHouseImageView);
                double mouseX = e.getX();
                double mouseY = e.getY();

                System.out.println("mouseX : " + mouseX + " mouseY : " + mouseY);


                int j = (int) (mouseX / width);
                int i = (int) (mouseY / height);

                System.out.println("i : " + i + " j : " + j);
                if (i >= 0 && i < rows && j >= 0 && j < cols && board[i][j] != images[0]) {
                    double x = j * width + marginX;
                    double y = i * height + marginY;
                    // Affichage de la maison
                    ImageView houseImageView = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
                    houseImageView.setPreserveRatio(true);
                    houseImageView.setFitWidth(width);

                    houseImageView.setLayoutX(x);
                    houseImageView.setLayoutY(y);

                    pane.getChildren().add(houseImageView);

                    houseButtonClicked = false;
                } else {
                    System.out.println("Zone invalide");
                }
            }
        });

        getRhumButton.setOnAction(e -> {
            rhum.setQuantity(rhum.getQuantity() + 1);
            rhumLabel.setText("Rhum : " + rhum.getQuantity());
            System.out.println("rhum");
        });

        QuitButton.setOnAction(e -> {
            automata.setCurrentState(Automata.State.QUIT);
            System.exit(0);
        });

        RestartButton.setOnAction(e -> {
            automata.setCurrentState(Automata.State.MAIN_MENU);
            View view = new View(stage, automata);
            view.showMainMenu(stage);
        });

    }
}