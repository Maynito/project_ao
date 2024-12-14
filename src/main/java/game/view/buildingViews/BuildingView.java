package game.view.buildingViews;

import javafx.scene.image.ImageView;

import game.view.GameView;
import game.view.Map;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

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


    public BuildingView(Canvas canvas, GameView gameView, int[] size, ImageView img) {
        this.canvas = canvas;
        this.gameView = gameView.getInstance();
        this.map = gameView.map.getInstance();
        this.pane = gameView.getPane();
        this.size = size;
        this.img = img;
        this.bottomMenu = gameView.getBottomMenu();
        setupCanvasInteractions();
    }


    private boolean constructionPossible(int i, int j) {

        int[][] zone = getZone(i, j);
        for (int[] coord : zone) {
            if (coord[0] < 0 || coord[0] >= map.getRows() || coord[1] < 0 || coord[1] >= map.getCols()) {
                System.out.println("Out of bounds " + coord[0] + " " + coord[1]);
                return false;
            }
            if (map.getBuilding(coord[0], coord[1]) != null) {
                System.out.println("Building already here 1" + coord[0] + " " + coord[1]);
                return false;
            }
            if (Objects.equals(map.getDecor(coord[0], coord[1]), "water")) {
                System.out.println("Not on water " + coord[0] + " " + coord[1]);
                return false;
            }
            System.out.println("Any building: " + coord[0] + " " + coord[1] + " " + map.isAnyBuilding(coord[0], coord[1]));
            if (map.isAnyBuilding(coord[0], coord[1])) {
                System.out.println("Building already here 2" + coord[0] + " " + coord[1]);
                return false;
            }
        }
        System.out.println("Construction possible");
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

                System.out.println("i: " + i + " j: " + j);
                if (constructionPossible(i, j)) {
                    x = j * map.getWidth() + map.getMarginX();
                    y = i * map.getHeight() + map.getMarginY();

                    double ratio = img.getImage().getHeight() / img.getImage().getWidth();
                    img.setPreserveRatio(true);
                    img.setFitWidth((map.getWidth()*size[0]));

                    img.setLayoutX(x);
                    img.setLayoutY(y);
                    map.setBuilding(i, j, this);

                    // add ressources

                    showBuilding();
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

    public void showBuilding() {
        this.img.setVisible(true);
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