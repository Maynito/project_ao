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


public class View {

    private Label label;
    private Button addTicketButton;
    private Button processTicketButton;
    private TextField ticketInputField;
    private TextArea ticketListArea;

    public View(Stage stage) {

        Ressource rhum = new Ressource("Rhum", 0);

        stage.setTitle("Notre jeu de pirates");

        int rows = 20;
        int cols = 20;

        int width = 64;  // Largeur d'une case
        int height = 32; // Hauteur d'une case

        String[] imagesPath = {"/water.png", "/sand.png"};

        Image[] images = new Image[imagesPath.length];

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

        double offsetX = (1920 - gridWidth) / 2;
        double offsetY = (1080 - gridHeight) / 2;

        // Génération de la grille isométrique
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                double x = (j - i) * (width / 2) + offsetX;
                double y = (j + i) * (height / 2) + offsetY;

                // Affichage de l'image
                ImageView imageView = new ImageView(images[rand.nextInt(images.length)]);
                imageView.setPreserveRatio(false); // Assurez-vous que l'image remplit toute la case
                imageView.setFitWidth(width);
                imageView.setFitHeight(height);

                imageView.setLayoutX(x + (cols * width / 2));
                imageView.setLayoutY(y);

                pane.getChildren().add(imageView);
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

        Button getGoldButton = new Button("Get Gold");
        Button getRhumButton = new Button("Get Rhum");

        menu.getChildren().addAll(menuLabel, getGoldButton, getRhumButton);

        pane.getChildren().add(menu);

        getRhumButton.setOnAction(e -> {
            rhum.setQuantity(rhum.getQuantity() + 1);
            showPopup("Vous avez récupéré 1 rhum !");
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

    // Set action for the "Ajouter ticket" button
    public void setOnAddTicketAction(EventHandler<ActionEvent> event) {
        addTicketButton.setOnAction(event);
    }

    // Set action for the "Traiter ticket" button
    public void setOnProcessTicketAction(EventHandler<ActionEvent> event) {
        processTicketButton.setOnAction(event);
    }

    // Retrieve the input from the ticket text field
    public String getTicketInputText() {
        return ticketInputField.getText();
    }

    // Clear the input text field after adding a ticket
    public void clearTicketInput() {
        ticketInputField.clear();
    }

    // Afficher un message dans une fenêtre popup
    public void showPopup(String message) {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL); // Modality to block interaction with main window
        popupStage.setTitle("Message");

        // Create the Label with the message
        Label messageLabel = new Label(message);

        // Create the "OK" Button to close the popup
        Button okButton = new Button("OK");
        okButton.setOnAction(e -> popupStage.close()); // Close the popup when clicked

        // VBox layout for the popup
        VBox popupLayout = new VBox(10, messageLabel, okButton);
        popupLayout.setPadding(new Insets(20));

        Scene popupScene = new Scene(popupLayout, 300, 150);
        popupStage.setScene(popupScene);
        popupStage.showAndWait(); // Show the popup and wait for it to be closed
    }
}
