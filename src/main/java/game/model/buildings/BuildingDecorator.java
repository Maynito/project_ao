package game.model.buildings;

import game.model.buildings.Building;
import game.model.ressources.Ressource;
import java.util.Map;

// For the moment we don't really use Decorators but they could be useful in the future if we need to add new functionalities to the Building class
public abstract class BuildingDecorator extends Building {
    protected Building decoratedBuilding;

    public BuildingDecorator(Building decoratedBuilding) {
        super(new Builder()
                .requiredResources(decoratedBuilding.getRequiredResources())
                .production(decoratedBuilding.getProduction())
                .consumption(decoratedBuilding.getConsumption()));
        this.decoratedBuilding = decoratedBuilding;
    }

    @Override
    public Map<Ressource.ResourceType, Integer> getRequiredResources() {
        return decoratedBuilding.getRequiredResources();
    }

    @Override
    public Map<Ressource.ResourceType, Integer> getProduction() {
        return decoratedBuilding.getProduction();
    }

    @Override
    public Map<Ressource.ResourceType, Integer> getConsumption() {
        return decoratedBuilding.getConsumption();
    }
}