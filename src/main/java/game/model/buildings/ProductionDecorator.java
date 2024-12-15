package game.model.buildings;

import game.model.ressources.Ressource;
import java.util.Map;

public class ProductionDecorator extends BuildingDecorator {
    private Map<Ressource.ResourceType, Integer> additionalProduction;

    public ProductionDecorator(Building decoratedBuilding, Map<Ressource.ResourceType, Integer> additionalProduction) {
        super(decoratedBuilding);
        this.additionalProduction = additionalProduction;
    }

    @Override
    public Map<Ressource.ResourceType, Integer> getProduction() {
        Map<Ressource.ResourceType, Integer> totalProduction = super.getProduction();
        additionalProduction.forEach((key, value) ->
            totalProduction.merge(key, value, Integer::sum));
        return totalProduction;
    }
}