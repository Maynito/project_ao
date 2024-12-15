package game.view.buildingViews;

import javafx.scene.image.ImageView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import game.view.GameView;
import game.view.Map;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.Objects;

// BuildingView is a class that represents a building in the game.
public class BuildingView {

    // We need a canvas, a gameView, a size, an image and a construction time to create a building
    private Pane pane;
    private Canvas canvas;
    private ImageView img;

    // We need a map to place the building and also different coordinates to place the building
    private Map map;
    private GameView gameView;
    private double x = -1;
    private double y = -1;
    private int i = -1;
    private int j = -1;
    HBox bottomMenu;
    private final int[] size;
    private int constructionTime;

    // We need to know the required resources, the production and the consumption of the building
    java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> requiredResources;
    java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> production;
    java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> consumption;


    public BuildingView(Canvas canvas, GameView gameView, int[] size, ImageView img, int constructionTime) {
        this.canvas = canvas;
        this.gameView = gameView.getInstance();
        this.map = gameView.map.getInstance();
        this.pane = gameView.getPane();
        this.size = size;
        this.img = img;
        this.bottomMenu = gameView.getBottomMenu();
        this.constructionTime = constructionTime;
        setupCanvasInteractions();
    }

    // Setters for the required resources, the production and the consumption of the building
    public void setConstructionCost(java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> requiredResources) {
        this.requiredResources = requiredResources;
    }

    public void setProduction(java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> production) {
        this.production = production;
    }

    public void setConsumption(java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> consumption) {
        this.consumption = consumption;
    }


    // Check if the construction is possible at the given coordinates by checking in the zone that the building will take
    private boolean constructionPossible(int i, int j) {

        int[][] zone = getZone(i, j);
        for (int[] coord : zone) {

            // Check if the coordinates are in the map
            if (coord[0] < 0 || coord[0] >= map.getRows() || coord[1] < 0 || coord[1] >= map.getCols()) {
                return false;
            }

            // Check if there is a building at the coordinates
            if (map.getBuilding(coord[0], coord[1]) != null) {
                return false;
            }

            // Check if there is water at the coordinates
            if (Objects.equals(map.getDecor(coord[0], coord[1]), "water")) {
                return false;
            }

            // Check if there is a building at the coordinates
            if (map.isAnyBuilding(coord[0], coord[1])) {
                return false;
            }
        }
        return true;
    }

    // Get the zone that the building will take
    private int[][] getZone(int i, int j) {
        int[][] zone = new int[size[0] * size[1]][2];
        int k = 0;
        for (int x = 0; x < size[1]; x++) {
            for (int y = 0; y < size[0]; y++) {
                zone[k] = new int[]{i + x, j + y};
                k++;
            }
        }
        return zone;
    }

    // Setup the interactions with the canvas
    private void setupCanvasInteractions() {

        // If the building button is clicked, we can place the building at the given coordinates
        if (gameView.BuildingButtonClicked) {
            canvas.setOnMouseClicked(e -> {
                pane.getChildren().remove(img);

                // Get the coordinates of the building in the grid
                this.j = (int) (e.getX() / map.getWidth());
                this.i = (int) (e.getY() / map.getHeight());


                if (constructionPossible(i, j)) {

                    // Get the coordinates of the building in the canvas
                    x = j * map.getWidth() + map.getMarginX();
                    y = i * map.getHeight() + map.getMarginY();

                    // Check if the player has enough resources to build the building, if not, show a popup
                    try {
                        gameView.controller.checkRessources(requiredResources);
                    } catch (IllegalArgumentException ex) {
                        gameView.showPopUp("You need : " + requiredResources);
                        return;
                    }

                    // Check if the player has enough resources to maintain the building, if not, show a popup
                    try {
                        if (consumption != null) {
                            gameView.controller.checkRessources(consumption);
                        }
                    } catch (IllegalArgumentException ex) {
                        gameView.showPopUp("You'll need : " + consumption + " ressources to maintain this building.");
                        return;
                    }

                    // Remove the required resources from the player's inventory
                    gameView.controller.removeRessources(requiredResources);

                    // Set the building at the given coordinates in the canvas and in the map
                    img.setPreserveRatio(true);
                    img.setFitWidth((map.getWidth()*size[0]));

                    img.setLayoutX(x);
                    img.setLayoutY(y);
                    map.setBuilding(i, j, this);

                    // Start the construction of the building
                    startConstruction();

                    // Remove the building button and the bottom menu
                    gameView.BuildingButtonClicked = false;
                    pane.getChildren().remove(bottomMenu);
                    // remove the listener
                    canvas.setOnMouseClicked(null);
                } else {

                    // If the construction is not possible, show a popup
                    gameView.showPopUp("Cannot build here.");
                }
            });
        }
    }

    // Start the construction of the building
    private void startConstruction() {

        // Start the construction of the building, during the construction time, the building is transparent
        showBuilding();
        img.setOpacity(0.6);

        // After the construction time, the building is visible and the production and consumption of the building are added to the player's inventory
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(constructionTime), e -> {
            img.setOpacity(1);
            gameView.controller.addBuilding(requiredResources, production, consumption, i, j);
        }));
        timeline.setCycleCount(1);
        timeline.play();
    }

    // Show the building on the canvas
    public void showBuilding() {
        img.setVisible(true);
        pane.getChildren().add(this.img);

        // Set the building zone in the map
        int [][] zone = getZone(i, j);
        for (int[] coord : zone) {
            map.setAnyBuilding(coord[0], coord[1], true);
        }
    }

    // Hide the building on the canvas
    public void hideBuilding() {
        this.img.setVisible(false);

        // Remove the building zone in the map
        int[][] zone = getZone(i, j);
        for (int[] coord : zone) {
            map.setAnyBuilding(coord[0], coord[1], false);
        }
    }

    // Get the image of the building
    public ImageView getImageView() {
        return img;
    }
}