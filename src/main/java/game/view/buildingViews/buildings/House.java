package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class House extends BuildingView {

    public House(Canvas canvas, GameView gameView) {
        super(canvas,
            gameView,
            new int[]{2, 2},
            new ImageView(new Image(House.class.getResource("/house.png").toExternalForm())),
            4
        );

        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 2,
                Ressource.ResourceType.STONE, 2
        );

        // Consume 4 rhum for 4 people
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 4
        );

        this.setConstructionCost(cost);
        this.setConsumption(consumption);
    }
}