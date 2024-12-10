package game.view.buildingViews;

import game.view.GameView;
import game.view.Map;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.Objects;

public class HouseView implements BuildingView {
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


    public HouseView(Canvas canvas, GameView gameView) {
        this.canvas = canvas;
        this.gameView = gameView.getInstance();
        this.map = gameView.map.getInstance();
        this.pane = gameView.getPane();
        this.img = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
        setupCanvasInteractions();
    }

    private boolean constructionPossible(int i, int j) {
        System.out.println("i: " + i + " j: " + j);
        System.out.println("Building is null: " + (map.getBuilding(i, j) == null));
        System.out.println("Decor is water: " + !Objects.equals(map.getDecor(i, j), "water"));
        return (this.i >= 0 && this.i < map.getRows() && this.j >= 0 && this.j < map.getCols() && map.getBuilding(this.i, this.j) == null && !Objects.equals(map.getDecor(this.i, this.j), "water"));
    }

    private void setupCanvasInteractions() {
//        canvas.setOnMouseMoved(e -> {
//            ImageView img = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
//            pane.getChildren().add(img);
//            if (gameView.BuildingButtonClicked) {
//                int j = (int) (e.getX() / map.getWidth());
//                int i = (int) (e.getY() / map.getHeight());
//                double x = j * map.getWidth() + map.getMarginX();
//                double y = i * map.getHeight() + map.getMarginY();
//                img.setOpacity(0.50);
//                img.setLayoutX(x);
//                img.setLayoutY(y);
//                img.setPreserveRatio(true);
//                img.setFitWidth(map.getWidth());
//                pane.getChildren().remove(img);
//            } else {
//
//            }
//        });


        if (gameView.BuildingButtonClicked) {
            canvas.setOnMouseClicked(e -> {
                pane.getChildren().remove(img);
                this.j = (int) (e.getX() / map.getWidth());
                this.i = (int) (e.getY() / map.getHeight());
                if (constructionPossible(i, j)) {
                    x = j * map.getWidth() + map.getMarginX();
                    y = i * map.getHeight() + map.getMarginY();
                    this.img.setPreserveRatio(true);
                    this.img.setFitWidth(map.getWidth());

                    moveBuilding((int) x, (int) y);

                    System.out.println(this.img);
                    System.out.println(pane.getChildren().add(this.img));
                    // copie l'instance et la place dans la map
                    map.setBuilding(i, j, this);


                    gameView.BuildingButtonClicked = false;
                    // remove the listener
                    canvas.setOnMouseClicked(null);
                }
            });
        }
    }

    @Override
    public void showBuilding() {
        this.img.setVisible(true);
        pane.getChildren().add(this.img);
    }

    @Override
    public void hideBuilding() {
        System.out.println("HIDE");
        System.out.println(this.img);
        this.img.setVisible(false);
        System.out.println(pane.getChildren().remove(this.img));
    }

    @Override
    public void moveBuilding(int x, int y) {
        img.setLayoutX(x);
        img.setLayoutY(y);
    }


    @Override
    public ImageView getImageView() {
        return img;
    }
}