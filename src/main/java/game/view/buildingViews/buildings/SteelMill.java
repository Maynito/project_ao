package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class SteelMill extends BuildingView {

    // SteelMill is a building of size 2x2 that takes 6 seconds to build
    public SteelMill(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{2, 2},
                new ImageView(new Image(SteelMill.class.getResource("/buildings/steelmill.png").toExternalForm())),
                6
        );

        // It costs 100 wood and 50 stone
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 100,
                Ressource.ResourceType.STONE, 50
        );

        // It produces 4 steel
        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.STEEL, 4
        );

        // And consumes 4 iron and 2 coal
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.IRON, 4,
                Ressource.ResourceType.COAL, 2
        );

        // Setters from the parent class
        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
