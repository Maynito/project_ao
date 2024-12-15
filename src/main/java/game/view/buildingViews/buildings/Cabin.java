package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class Cabin extends BuildingView {
    public Cabin(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{1, 1},
                new ImageView(new Image(Cabin.class.getResource("/cabin.png").toExternalForm())),
                2
        );
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 1
        );

        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.RHUM, 2,
                Ressource.ResourceType.WOOD, 2
        );

        // 2 inhabitants consume 2 rhum
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 2
        );

        this.setConstructionCost(cost);
        this.setConsumption(consumption);
        this.setProduction(production);

    }
}
