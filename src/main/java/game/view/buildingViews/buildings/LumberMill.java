package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class LumberMill extends BuildingView {

    // LumberMill is a building of size 3x2 that takes 4 seconds to build
    public LumberMill(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 2},
                new ImageView(new Image(LumberMill.class.getResource("/buildings/lumbermill.png").toExternalForm())),
                4
        );

        // It costs 50 wood and 50 stone
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 50,
                Ressource.ResourceType.STONE, 50
        );

        // It produces 4 lumber
        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.LUMBER, 4
        );

        // And consumes 4 wood
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.WOOD, 4
        );

        // Setters from the parent class
        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
