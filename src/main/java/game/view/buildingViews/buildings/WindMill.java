package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class WindMill extends BuildingView {
    public WindMill(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{2, 3},
                new ImageView(new Image(WindMill.class.getResource("/windmill.png").toExternalForm())),
                4
        );

        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 50,
                Ressource.ResourceType.STONE, 50
        );

        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.CEMENT, 4
        );

        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.STONE, 4,
                Ressource.ResourceType.COAL, 4
        );

        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
