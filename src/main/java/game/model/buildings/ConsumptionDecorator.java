package game.model.buildings;

import game.model.ressources.Ressource;

public class ConsumptionDecorator extends BuildingDecorator {
    private int additionalConsumption;

    public ConsumptionDecorator(Building decoratedBuilding, int additionalConsumption) {
        super(decoratedBuilding);
        this.additionalConsumption = additionalConsumption;
    }

    @Override
    public int getConsumption() {
        return super.getConsumption() + additionalConsumption;
    }
}
