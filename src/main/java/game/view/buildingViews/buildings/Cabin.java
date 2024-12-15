package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class Cabin extends BuildingView {

    // Cabin is a building of size 1x1 that takes 2 seconds to build
    public Cabin(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{1, 1},
                new ImageView(new Image(Cabin.class.getResource("/buildings/cabin.png").toExternalForm())),
                2
        );

        // It costs 1 wood
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 1
        );

        // It produces 2 rhum and 2 wood
        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.RHUM, 2,
                Ressource.ResourceType.WOOD, 2
        );

        // And consumes 2 rhum for 2 people living in the building
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 2
        );

        // Setters from the parent class
        this.setConstructionCost(cost);
        this.setConsumption(consumption);
        this.setProduction(production);

    }
}
