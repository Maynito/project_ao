package game.model.buildings;

import game.model.ressources.Ressource;
import java.util.Map;

// For the moment, we don't need it but it could be useful in the future if we need to add new functionalities to the Building class
public class ConsumptionDecorator extends BuildingDecorator {
    private Map<Ressource.ResourceType, Integer> additionalConsumption;

    public ConsumptionDecorator(Building decoratedBuilding, Map<Ressource.ResourceType, Integer> additionalConsumption) {
        super(decoratedBuilding);
        this.additionalConsumption = additionalConsumption;
    }

    // We add the additional consumption to the consumption of the decorated building
    @Override
    public Map<Ressource.ResourceType, Integer> getConsumption() {
        Map<Ressource.ResourceType, Integer> totalConsumption = super.getConsumption();
        additionalConsumption.forEach((key, value) ->
            totalConsumption.merge(key, value, Integer::sum));
        return totalConsumption;
    }
}
