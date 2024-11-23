package mvcExample.view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import mvcExample.model.Model;
import java.util.Random;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.VBox;
import mvcExample.ressources.Ressource;
import mvcExample.controller.Automata;
import mvcExample.controller.State;

public class GameView {

    private Label label;
    private Button playButton;
    private Button quitButton;
    private Button rulesButton;

    private Stage stage;
    private Automata automata;
    private boolean houseButtonClicked = false;


    public GameView(Stage stage, Automata automata) {
        this.stage = stage;
        this.automata = automata;
    }

    public void showGame(Stage stage) {
        Ressource rhum = new Ressource("Rhum", 0);

        stage.setTitle("Notre jeu de pirates");

        int rows = 12;
        int cols = 12;

        int width = 64;  // Largeur d'une case
        int height = 32; // Hauteur d'une case

        String[] imagesPath = {"/water.png", "/sand.png", "/house.png"};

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


        Pane pane = new Pane();
        Random rand = new Random();

        double gridWidth = (cols + rows) * (width / 2);
        double gridHeight = (cols + rows) * (height / 2);

        // Centrage de la grille
        double offsetX = (1920 - gridWidth) / 2;
        double offsetY = (1080 - gridHeight) / 2;

        // Génération de la grille isométrique
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                double x = (j - i) * (width / 2) + offsetX;
                double y = (j + i) * (height / 2) + offsetY;


                // Affichage de l'image
                int index = rand.nextInt(images.length);
                ImageView imageView = new ImageView(images[index % 2]);
                board[i][j] = images[index % 2];
                imageView.setPreserveRatio(false); // Assurez-vous que l'image remplit toute la case
                imageView.setFitWidth(width);
                imageView.setFitHeight(height);

                // faire en sorte que les tuiles soient bien alignées

                imageView.setLayoutX(x + (cols * width / 2));
                imageView.setLayoutY(y - i);

                pane.getChildren().add(imageView);

                if (i == 0 && j == 0) {
                    // Affichage d'une maison
                    ImageView houseImageView = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
                    houseImageView.setPreserveRatio(true);
                    houseImageView.setFitWidth(width);

                    houseImageView.setLayoutX(x + (cols * width / 2));
                    houseImageView.setLayoutY(y - height - 1);

                    pane.getChildren().add(houseImageView);
                }
            }
        }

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

        pane.getChildren().add(menu);

        Button houseButton = new Button();
        VBox bottomMenu = new VBox();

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

        pane.setOnMouseClicked(e -> {
            if (houseButtonClicked) {
                double mouseX = e.getX() - offsetX - (cols * width / 2);
                double mouseY = e.getY() - offsetY;

                System.out.println("mouseX : " + mouseX + " mouseY : " + mouseY);

                int j = (int) Math.round((mouseX / (width / 2) + mouseY / (height / 2)) / 2) - 1;
                int i = (int) Math.round((mouseY / (height / 2) - mouseX / (width / 2)) / 2);

                System.out.println("i : " + i + " j : " + j);
                if (i >= 0 && i < rows && j >= 0 && j < cols && board[i][j] != images[0]) {
                    double x = (j - i) * (width / 2) + offsetX;
                    double y = (j + i) * (height / 2) + offsetY;

                    // Affichage de la maison
                    ImageView houseImageView = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
                    houseImageView.setPreserveRatio(true);
                    houseImageView.setFitWidth(width);

                    houseImageView.setLayoutX(x + (cols * width / 2));
                    houseImageView.setLayoutY(y - height - 10);

                    pane.getChildren().add(houseImageView);

                    houseButtonClicked = false;

                } else {
                    System.out.println("Zone invalide");
                }

            }
        });



        getRhumButton.setOnAction(e -> {
            rhum.setQuantity(rhum.getQuantity() + 1);
            System.out.println("Vous avez récupéré 1 rhum !");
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

        pane.getChildren().add(topMenu);


        Scene scene = new Scene(pane, 1920, 1080);
        stage.setScene(scene);
        stage.show();

    }
}