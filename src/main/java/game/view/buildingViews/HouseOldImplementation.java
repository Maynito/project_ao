package game.view.buildingViews;

import game.view.GameView;
import game.view.Map;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class HouseOldImplementation {
    private Pane pane;
    private Canvas canvas;
    private ImageView img;

    private Map map;
    private GameView gameView;
    private double x = -1;
    private double y = -1;
    private int i = -1;
    private int j = -1;
    VBox bottomMenu;
    private final int[] size;


    public HouseOldImplementation(Canvas canvas, GameView gameView) {
        this.canvas = canvas;
        this.gameView = gameView.getInstance();
        this.map = gameView.map.getInstance();
        this.pane = gameView.getPane();
        this.size = new int[]{2, 2};
        this.img = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
//        setupCanvasInteractions();
    }

//    private boolean constructionPossible(int i, int j) {
//        System.out.println("Construction possible");
//        System.out.println("i: " + i + " j: " + j);
//
//        int[][] zone = getZone(i, j);
//        for (int[] coord : zone) {
//            if (coord[0] < 0 || coord[0] >= map.getRows() || coord[1] < 0 || coord[1] >= map.getCols()) {
//                System.out.println("Out of bounds " + coord[0] + " " + coord[1]);
//                return false;
//            }
//            if (map.getBuilding(coord[0], coord[1]) != null) {
//                System.out.println("Building already here " + coord[0] + " " + coord[1]);
//                return false;
//            }
//            if (Objects.equals(map.getDecor(coord[0], coord[1]), "water")) {
//                System.out.println("Not on water " + coord[0] + " " + coord[1]);
//                return false;
//            }
//            if (map.isAnyBuilding(coord[0], coord[1])) {
//                System.out.println("Building already here " + coord[0] + " " + coord[1]);
//                return false;
//            }
//        }
//        for (int[] coord : zone) {
//            map.setAnyBuilding(coord[0], coord[1], true);
//        }
//        return true;
//    }
//
//    private int[][] getZone(int i, int j) {
//        int[][] zone = new int[size[0] * size[1]][2];
//        int k = 0;
//        for (int x = 0; x < size[0]; x++) {
//            for (int y = 0; y < size[1]; y++) {
//                zone[k] = new int[]{i + x, j + y};
//                k++;
//            }
//        }
//        return zone;
//    }
//
//    private void setupCanvasInteractions() {
//        if (gameView.BuildingButtonClicked) {
//            canvas.setOnMouseClicked(e -> {
//                pane.getChildren().remove(img);
//                this.j = (int) (e.getX() / map.getWidth());
//                this.i = (int) (e.getY() / map.getHeight());
//
//                System.out.println("i: " + i + " j: " + j);
//                if (constructionPossible(i, j)) {
//                    x = j * map.getWidth() + map.getMarginX();
//                    y = i * map.getHeight() + map.getMarginY();
//
//                    double ratio = img.getImage().getHeight() / img.getImage().getWidth();
//                    img.setPreserveRatio(true);
//                    img.setFitWidth((map.getWidth()*size[0]));
//
//                    img.setLayoutX(x);
//                    img.setLayoutY(y);
//                    map.setBuilding(i, j, this);
//                    showBuilding();
//                    gameView.BuildingButtonClicked = false;
//                    // remove the listener
//                    canvas.setOnMouseClicked(null);
//                }
//            });
//        }
//    }
//
//    @Override
//    public void showBuilding() {
//        this.img.setVisible(true);
//        pane.getChildren().add(this.img);
//
//        int [][] zone = getZone(i, j);
//        for (int[] coord : zone) {
//            map.setAnyBuilding(coord[0], coord[1], true);
//        }
//    }
//
//    @Override
//    public void hideBuilding() {
//        System.out.println("HIDE");
//        System.out.println(this.img);
//        this.img.setVisible(false);
//        System.out.println(pane.getChildren().remove(this.img));
//
//        int[][] zone = getZone(i, j);
//        for (int[] coord : zone) {
//            map.setAnyBuilding(coord[0], coord[1], false);
//        }
//    }
//
//    public ImageView getImageView() {
//        return img;
//    }
}

