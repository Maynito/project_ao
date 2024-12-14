package game.model.ressources;

public class Ressource {


    public enum ResourceType {
        WOOD,
        RHUM,
        STONE,
        COAL,
        IRON,
        STEEL,
        CEMENT,
        TOOLS,
        LUMBER,
    }

    private ResourceType name;
    private int quantity;
    private int production;
    private int consumption;

    public Ressource(ResourceType name, int quantity, int production) {
        this.name = name;
        this.quantity = quantity;
        this.production = production;
    }

    public ResourceType getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }

    public int getProduction() {
        return production;
    }

    public void setProduction(int production) {
        this.production = production;
    }
    public void getConsumption(int consumption) {
        this.consumption = consumption;
    }

    public void increaseProduction(int production) {
        this.production += production;
    }

    public void increaseConsumption(int consumption) {
        this.consumption += consumption;
    }

    public void decreaseProduction(int production) {
        this.production -= production;
    }

    public void decreaseConsumption(int consumption) {
        this.consumption -= consumption;
    }

    public void setQuantity(int i) {
        this.quantity = i;
    }

    public void consume(int i) {
        this.quantity -= i;
    }

    public boolean hasEnough(int i) {
        return this.quantity >= i;
    }

    public void setRessourceQuantity(int i) {
        this.quantity = this.quantity + i;
    }

}
