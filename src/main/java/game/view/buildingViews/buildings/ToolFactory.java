package game.view.buildingViews.buildings;

import game.model.ressources.Ressource;
import game.view.GameView;
import game.view.buildingViews.BuildingView;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class ToolFactory extends BuildingView {

    // ToolFactory is a building of size 3x3 that takes 8 seconds to build
    public ToolFactory(Canvas canvas, GameView gameView) {
        super(canvas,
                gameView,
                new int[]{3, 3},
                new ImageView(new Image(ToolFactory.class.getResource("/buildings/toolfactory.png").toExternalForm())),
                8
        );

        // It costs 50 wood and 50 stone
        Map<Ressource.ResourceType, Integer> cost = Map.of(
                Ressource.ResourceType.WOOD, 50,
                Ressource.ResourceType.STONE, 50
        );

        // It produces 4 tools
        Map<Ressource.ResourceType, Integer> production = Map.of(
                Ressource.ResourceType.TOOLS, 4
        );

        // And consumes 4 steel and 4 coal
        Map<Ressource.ResourceType, Integer> consumption = Map.of(
                Ressource.ResourceType.STEEL, 4,
                Ressource.ResourceType.COAL, 4
        );

        this.setConsumption(consumption);
        this.setProduction(production);
        this.setConstructionCost(cost);
    }
}
