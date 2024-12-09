package game.model.buildings;
import game.model.ressources.Ressource;

public class ProductionDecorator extends BuildingDecorator {
    private int additionalProduction;

    public ProductionDecorator(Building decoratedBuilding, int additionalProduction) {
        super(decoratedBuilding);
        this.additionalProduction = additionalProduction;
    }

    @Override
    public int getProduction() {
        return super.getProduction() + additionalProduction;
    }
}
