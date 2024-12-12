package game.view.buildingViews.buildings;

import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Cabin extends BuildingView {
    public Cabin(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{1, 1},
                new ImageView(new Image(Cabin.class.getResource("/cabin.png").toExternalForm()))
        );
    }
}
