package game.view.buildingViews;


import game.view.GameView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class House extends BuildingView {

    public House(Canvas canvas, GameView gameView) {
        super(canvas,
            gameView,
            gameView.map.getInstance(),
            gameView.getPane(),
            new int[]{2, 2},
            new ImageView(new Image(Appartment.class.getResource("/house.png").toExternalForm())));
    }
}