package game.view.buildingViews.buildings;

import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Quarry extends BuildingView {
    public Quarry(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{2, 2},
                new ImageView(new Image(Quarry.class.getResource("/quarry.png").toExternalForm()))
        );
    }
}
