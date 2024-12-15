package game.view.buildingViews.buildings;


import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class Appartment extends BuildingView {

    // Appartment is a building of size 3x3 that takes 6 seconds to build
    public Appartment(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 3},
                new ImageView(new Image(Appartment.class.getResource("/buildings/appartment.png").toExternalForm())),
                6 // construction time
        );

        // It costs 50 wood and 50 stone
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 50,
                Ressource.ResourceType.STONE, 50
        );

        // And consumes 60 rhum for 60 people living in the building
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.RHUM, 60
        );

        // Setters from the parent class
        this.setConstructionCost(cost);
        this.setConsumption(consumption);
    }
}