package game.view.buildingViews.buildings;

import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ToolFactory extends BuildingView {
    public ToolFactory(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 3},
                new ImageView(new Image(ToolFactory.class.getResource("/toolfactory.png").toExternalForm()))
        );
    }
}
