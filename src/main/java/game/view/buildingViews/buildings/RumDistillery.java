package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class RumDistillery extends BuildingView {

    // This game is about pirates that mainly drinks Rhum, so we need a RumDistillery instead of a Farm to produce Rhum instead of food

    // RumDistillery is a building of size 3x2 that takes 2 seconds to build
    public RumDistillery(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 2},
                new ImageView(new Image(RumDistillery.class.getResource("/buildings/rumfactory.png").toExternalForm())),
                2
        );

        // It costs 5 wood and 5 stone
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 5,
                Ressource.ResourceType.STONE, 5
        );

        // It produces 10 rhum
        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.RHUM, 10
        );

        // And consumes 5 rhum for 5 people living in the building
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 5
        );

        // Setters from the parent class
        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
