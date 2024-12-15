package game.model.buildings;

import game.model.ressources.Ressource;
import java.util.Map;

// For the moment, we don't need it but it could be useful in the future if we need to add new functionalities to the Building class
public class ProductionDecorator extends BuildingDecorator {
    private Map<Ressource.ResourceType, Integer> additionalProduction;

    public ProductionDecorator(Building decoratedBuilding, Map<Ressource.ResourceType, Integer> additionalProduction) {
        super(decoratedBuilding);
        this.additionalProduction = additionalProduction;
    }

    // We add the additional production to the production of the decorated building
    @Override
    public Map<Ressource.ResourceType, Integer> getProduction() {
        Map<Ressource.ResourceType, Integer> totalProduction = super.getProduction();
        additionalProduction.forEach((key, value) ->
            totalProduction.merge(key, value, Integer::sum));
        return totalProduction;
    }
}