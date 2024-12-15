package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

// WindMill is a building of size 2x3 that takes 4 seconds to build
public class WindMill extends BuildingView {
    public WindMill(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{2, 3},
                new ImageView(new Image(WindMill.class.getResource("/buildings/windmill.png").toExternalForm())),
                4
        );

        // It costs 50 wood and 50 stone
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 50,
                Ressource.ResourceType.STONE, 50
        );

        // It produces 4 cement instead of flour
        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.CEMENT, 4
        );

        // And consumes 4 stone and 4 coal
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.STONE, 4,
                Ressource.ResourceType.COAL, 4
        );

        // Setters from the parent class
        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
