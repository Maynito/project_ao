package game.view.buildingViews.buildings;

import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class RumDistillery extends BuildingView {
    public RumDistillery(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 2},
                new ImageView(new Image(RumDistillery.class.getResource("/rumfactory.png").toExternalForm()))
        );
    }
}
