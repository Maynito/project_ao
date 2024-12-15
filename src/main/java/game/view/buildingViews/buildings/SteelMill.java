package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class SteelMill extends BuildingView {
    public SteelMill(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{2, 2},
                new ImageView(new Image(SteelMill.class.getResource("/steelmill.png").toExternalForm())),
                6
        );

        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 100,
                Ressource.ResourceType.STONE, 50
        );

        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.STEEL, 4
        );

        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.IRON, 4,
                Ressource.ResourceType.COAL, 2
        );

        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
