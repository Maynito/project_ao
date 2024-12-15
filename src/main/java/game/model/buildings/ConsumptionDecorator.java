package game.model.buildings;

import game.model.ressources.Ressource;
import java.util.Map;

public class ConsumptionDecorator extends BuildingDecorator {
    private Map<Ressource.ResourceType, Integer> additionalConsumption;

    public ConsumptionDecorator(Building decoratedBuilding, Map<Ressource.ResourceType, Integer> additionalConsumption) {
        super(decoratedBuilding);
        this.additionalConsumption = additionalConsumption;
    }

    @Override
    public Map<Ressource.ResourceType, Integer> getConsumption() {
        Map<Ressource.ResourceType, Integer> totalConsumption = super.getConsumption();
        additionalConsumption.forEach((key, value) ->
            totalConsumption.merge(key, value, Integer::sum));
        return totalConsumption;
    }
}
