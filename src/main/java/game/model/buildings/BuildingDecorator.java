package game.model.buildings;
import game.model.ressources.Ressource;

public abstract class BuildingDecorator extends Building {
    protected Building decoratedBuilding;

    public BuildingDecorator(Building decoratedBuilding) {
        super(new Builder(decoratedBuilding.getName())
                .requiredRessource(decoratedBuilding.getRequiredRessource(), decoratedBuilding.getRequiredQuantity())
                .production(decoratedBuilding.getProduction())
                .consumption(decoratedBuilding.getConsumption()));
        this.decoratedBuilding = decoratedBuilding;
    }

    @Override
    public String getName() {
        return decoratedBuilding.getName();
    }

    @Override
    public Ressource getRequiredRessource() {
        return decoratedBuilding.getRequiredRessource();
    }

    @Override
    public int getRequiredQuantity() {
        return decoratedBuilding.getRequiredQuantity();
    }

    @Override
    public int getProduction() {
        return decoratedBuilding.getProduction();
    }

    @Override
    public int getConsumption() {
        return decoratedBuilding.getConsumption();
    }
}