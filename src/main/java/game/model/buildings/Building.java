package game.model.buildings;

import game.model.ressources.Ressource;
import java.util.Map;

public class Building {
    private Map<Ressource.ResourceType, Integer> requiredResources;
    private Map<Ressource.ResourceType, Integer> production;
    private Map<Ressource.ResourceType, Integer> consumption;
    private int i;
    private int j;

    Building(Builder builder) {
        this.requiredResources = builder.requiredResources;
        this.production = builder.production;
        this.consumption = builder.consumption;
        this.i = builder.i;
        this.j = builder.j;
    }

    public Map<Ressource.ResourceType, Integer> getRequiredResources() {
        return requiredResources;
    }

    public Map<Ressource.ResourceType, Integer> getProduction() {
        return production;
    }

    public Map<Ressource.ResourceType, Integer> getConsumption() {
        return consumption;
    }

    public int getI() {
        return i;
    }

    public int getJ() {
        return j;
    }

    public static class Builder {
        private int i;
        private int j;
        private Map<Ressource.ResourceType, Integer> requiredResources;
        private Map<Ressource.ResourceType, Integer> production;
        private Map<Ressource.ResourceType, Integer> consumption;

        public Builder() {
        }

        public Builder positionInGrid(int i, int j) {
            this.i = i;
            this.j = j;
            return this;
        }

        public Builder requiredResources(Map<Ressource.ResourceType, Integer> requiredResources) {
            this.requiredResources = requiredResources;
            return this;
        }

        public Builder production(Map<Ressource.ResourceType, Integer> production) {
            this.production = production;
            return this;
        }

        public Builder consumption(Map<Ressource.ResourceType, Integer> consumption) {
            this.consumption = consumption;
            return this;
        }

        public Building build() {
            return new Building(this);
        }

        public Builder setI(int i) {
            this.i = i;
            return this;
        }

        public Builder setJ(int j) {
            this.j = j;
            return this;
        }
    }
}