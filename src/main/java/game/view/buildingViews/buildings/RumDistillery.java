package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class RumDistillery extends BuildingView {
    public RumDistillery(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 2},
                new ImageView(new Image(RumDistillery.class.getResource("/rumfactory.png").toExternalForm())),
                2
        );

        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 5,
                Ressource.ResourceType.STONE, 5
        );

        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.RHUM, 10
        );

        // Consume 5 rhum for 5 people
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 5
        );

        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
