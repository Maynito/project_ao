package game.view.buildingViews.buildings;


import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class Appartment extends BuildingView {

    public Appartment(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 3},
                new ImageView(new Image(Appartment.class.getResource("/appartment.png").toExternalForm())),
                6 // construction time
        );

        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 50,
                Ressource.ResourceType.STONE, 50
        );

        // Appartment consumes 60 rhum for 60 people
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 60
        );

        this.setConstructionCost(cost);
        this.setConsumption(consumption);
    }
}