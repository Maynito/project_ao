package game.model.buildings;
import game.model.ressources.Ressource;

public class Building {
    private String name;
    private Ressource requiredRessource;
    private int requiredQuantity;
    private int production;
    private int consumption;

    Building(Builder builder) {
        this.name = builder.name;
        this.requiredRessource = builder.requiredRessource;
        this.requiredQuantity = builder.requiredQuantity;
        this.production = builder.production;
        this.consumption = builder.consumption;
    }

    public String getName() {
        return name;
    }

    public Ressource getRequiredRessource() {
        return requiredRessource;
    }

    public int getRequiredQuantity() {
        return requiredQuantity;
    }

    public int getProduction() {
        return production;
    }

    public int getConsumption() {
        return consumption;
    }

    public static class Builder {
        private String name;
        private Ressource requiredRessource;
        private int requiredQuantity;
        private int production;
        private int consumption;

        public Builder(String name) {
            this.name = name;
        }

        public Builder requiredRessource(Ressource requiredRessource, int requiredQuantity) {
            this.requiredRessource = requiredRessource;
            this.requiredQuantity = requiredQuantity;
            return this;
        }

        public Builder production(int production) {
            this.production = production;
            return this;
        }

        public Builder consumption(int consumption) {
            this.consumption = consumption;
            return this;
        }

        public Building build() {
            return new Building(this);
        }
    }
}