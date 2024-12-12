package game.view.buildingViews.buildings;

import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class WindMill extends BuildingView {
    public WindMill(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{2, 3},
                new ImageView(new Image(WindMill.class.getResource("/windmill.png").toExternalForm()))
        );
    }
}
