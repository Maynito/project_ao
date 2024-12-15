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

public class BuildingView {
    private Pane pane;
    private Canvas canvas;
    private ImageView img;

    private Map map;
    private GameView gameView;
    private double x = -1;
    private double y = -1;
    private int i = -1;
    private int j = -1;
    HBox bottomMenu;
    private final int[] size;
    private int constructionTime;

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

    public void setConstructionCost(java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> requiredResources) {
        this.requiredResources = requiredResources;
    }

    public void setProduction(java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> production) {
        this.production = production;
    }

    public void setConsumption(java.util.Map<game.model.ressources.Ressource.ResourceType, Integer> consumption) {
        this.consumption = consumption;
    }


    private boolean constructionPossible(int i, int j) {

        int[][] zone = getZone(i, j);
        for (int[] coord : zone) {
            if (coord[0] < 0 || coord[0] >= map.getRows() || coord[1] < 0 || coord[1] >= map.getCols()) {
                return false;
            }
            if (map.getBuilding(coord[0], coord[1]) != null) {
                return false;
            }
            if (Objects.equals(map.getDecor(coord[0], coord[1]), "water")) {
                return false;
            }
            if (map.isAnyBuilding(coord[0], coord[1])) {
                return false;
            }
        }
        return true;
    }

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

    private void setupCanvasInteractions() {
        if (gameView.BuildingButtonClicked) {
            canvas.setOnMouseClicked(e -> {
                pane.getChildren().remove(img);
                this.j = (int) (e.getX() / map.getWidth());
                this.i = (int) (e.getY() / map.getHeight());

                if (constructionPossible(i, j)) {
                    x = j * map.getWidth() + map.getMarginX();
                    y = i * map.getHeight() + map.getMarginY();

                    try {
                        gameView.controller.checkRessources(requiredResources);
                    } catch (IllegalArgumentException ex) {
                        gameView.showPopUp("You need : " + requiredResources);
                        return;
                    }

                    try {
                        if (consumption != null) {
                            gameView.controller.checkRessources(consumption);
                        }
                    } catch (IllegalArgumentException ex) {
                        gameView.showPopUp("You'll need : " + consumption + " ressources to maintain this building.");
                        return;
                    }

                    gameView.controller.removeRessources(requiredResources);
                    img.setPreserveRatio(true);
                    img.setFitWidth((map.getWidth()*size[0]));

                    img.setLayoutX(x);
                    img.setLayoutY(y);
                    map.setBuilding(i, j, this);

                    startConstruction();
                    gameView.BuildingButtonClicked = false;
                    pane.getChildren().remove(bottomMenu);
                    // remove the listener
                    canvas.setOnMouseClicked(null);
                } else {
                    gameView.showPopUp("Cannot build here.");
                }
            });
        }
    }

    private void startConstruction() {
        showBuilding();
        img.setOpacity(0.6);

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(constructionTime), e -> {
            img.setOpacity(1);
            gameView.controller.addBuilding(requiredResources, production, consumption, i, j);
        }));
        timeline.setCycleCount(1);
        timeline.play();
    }

    public void showBuilding() {
        img.setVisible(true);
        pane.getChildren().add(this.img);

        int [][] zone = getZone(i, j);
        for (int[] coord : zone) {
            map.setAnyBuilding(coord[0], coord[1], true);
        }
    }

    public void hideBuilding() {
        this.img.setVisible(false);

        int[][] zone = getZone(i, j);
        for (int[] coord : zone) {
            map.setAnyBuilding(coord[0], coord[1], false);
        }
    }

    public ImageView getImageView() {
        return img;
    }
}