package game.view.buildingViews.buildings;

import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class House extends BuildingView {

    public House(Canvas canvas, GameView gameView) {
        super(canvas,
            gameView,
                new int[]{2, 2},
            new ImageView(new Image(House.class.getResource("/house.png").toExternalForm())));
    }
}