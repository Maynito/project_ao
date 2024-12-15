package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class LumberMill extends BuildingView {
    public LumberMill(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 2},
                new ImageView(new Image(LumberMill.class.getResource("/lumbermill.png").toExternalForm())),
                4
        );

        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 50,
                Ressource.ResourceType.STONE, 50
        );

        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.LUMBER, 4
        );

        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.WOOD, 4
        );

        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
