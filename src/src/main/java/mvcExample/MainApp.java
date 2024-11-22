package mvcExample;

import javafx.application.Application;
import javafx.stage.Stage;
import mvcExample.controller.Controller;
import mvcExample.model.Model;
import mvcExample.view.View;
import java.util.Random;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;



public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        stage.setTitle("Notre jeu de pirate");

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

        // Génération de la grille isométrique
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                double x = (j - i) * (width / 2);
                double y = (j + i) * (height / 2);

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

        Scene scene = new Scene(pane, 1920, 1080);
        stage.setScene(scene);
        stage.show();

    }

}
