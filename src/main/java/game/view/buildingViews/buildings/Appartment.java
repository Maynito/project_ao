package game.view.buildingViews.buildings;


import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Appartment extends BuildingView {

    public Appartment(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 3},
                new ImageView(new Image(Appartment.class.getResource("/appartment.png").toExternalForm()))
        );
    }
}