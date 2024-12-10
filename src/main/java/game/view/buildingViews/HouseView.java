package game.view.buildingViews;

import game.view.GameView;
import game.view.Map;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class HouseView implements BuildingView {
    private Pane pane;
    private Canvas canvas;
    private ImageView img;

    private Map map;
    private GameView gameView;

    public HouseView(Pane pane, Canvas canvas, GameView gameView) {
        this.pane = pane;
        this.canvas = canvas;
        this.gameView = gameView.getInstance();
        this.map = gameView.map.getInstance();
        this.img = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
        setupCanvasInteractions();
    }



    private void setupCanvasInteractions() {
//        canvas.setOnMouseMoved(e -> {
//            if (gameView.houseButtonClicked) {
//                int j = (int) (e.getX() / gameView.width);
//                int i = (int) (e.getY() / gameView.height);
//                double x = j * gameView.width + gameView.marginX;
//                double y = i * gameView.height + gameView.marginY;
//                img.setOpacity(0.50);
//                img.setLayoutX(x);
//                img.setLayoutY(y);
//            } else {
//                img.setOpacity(0);
//            }
//        });

        canvas.setOnMouseClicked(e -> {
            if (gameView.houseButtonClicked) {
                pane.getChildren().remove(img);
                int j = (int) (e.getX() / gameView.width);
                int i = (int) (e.getY() / gameView.height);
                if (i >= 0 && i < gameView.rows && j >= 0 && j < gameView.cols) {
                    double x = j * gameView.width + gameView.marginX;
                    double y = i * gameView.height + gameView.marginY;
                    img.setPreserveRatio(true);
                    img.setFitWidth(gameView.width);
                    img.setLayoutX(x);
                    img.setLayoutY(y);
                    pane.getChildren().add(img);
                    // copie l'instance et la place dans la map
                    map.setBuilding(i, j, new HouseView(pane, canvas, gameView));


                    gameView.houseButtonClicked = false;

                }
            }
        });

//        img.setOnMouseDragged(e -> img.setOpacity(0.5));
//        img.setOnMouseReleased(e -> img.setOpacity(1));
    }

    @Override
    public void showBuilding() {
        pane.getChildren().add(canvas);
    }

    @Override
    public void hideBuilding() {
        pane.getChildren().remove(canvas);
    }

    @Override
    public void moveBuilding(int x, int y) {
        img.setLayoutX(x);
        img.setLayoutY(y);
    }

    @Override
    public void removeBuilding() {
        pane.getChildren().remove(img);
    }
}