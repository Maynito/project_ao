package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class Quarry extends BuildingView {
    public Quarry(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{2, 2},
                new ImageView(new Image(Quarry.class.getResource("/quarry.png").toExternalForm())),
                2
        );

        // Cost 50 wood
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 50
        );

        // Produces 4 stone, 4 iron and 4 coal
        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.STONE, 4,
                Ressource.ResourceType.IRON, 4,
                Ressource.ResourceType.COAL, 4
        );

        // Consume 2 rhum for 2 people
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 2
        );

        this.setProduction(production);
        this.setConsumption(consumption);
        this.setConstructionCost(cost);
    }
}
