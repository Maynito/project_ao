package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class House extends BuildingView {

    // House is a building of size 2x2 that takes 4 seconds to build
    public House(Canvas canvas, GameView gameView) {
        super(canvas,
            gameView,
            new int[]{2, 2},
            new ImageView(new Image(House.class.getResource("/buildings/house.png").toExternalForm())),
            4
        );

        // It costs 2 wood and 2 stone
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 2,
                Ressource.ResourceType.STONE, 2
        );

        // And consumes 4 rhum for 4 people living in the building
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 4
        );

        // Setters from the parent class
        this.setConstructionCost(cost);
        this.setConsumption(consumption);
    }
}