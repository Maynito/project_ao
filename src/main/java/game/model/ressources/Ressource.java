package game.model.ressources;

// Class that represents a ressource
public class Ressource {

    // Enum for the different types of ressources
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

    // Each ressource has a name, a quantity, a production amount and a consumption amount
    private ResourceType name;
    private int quantity;
    private int production;
    private int consumption;

    public Ressource(ResourceType name, int quantity, int production) {
        this.name = name;
        this.quantity = quantity;
        this.production = production;
    }

    // Getters
    public ResourceType getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getProduction() {
        return production;
    }

    public int getConsumption() {
        return consumption;
    }


    // Setters
    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }

    public void consume(int i) {
        this.quantity -= i;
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

    // Check if the ressource has enough quantity
    public boolean hasEnough(int i) {
        return this.quantity >= i;
    }

    // Update the quantity of the ressource according to the production and consumption.
    public void updateRessourceQuantity() throws IllegalArgumentException, OutOfMemoryError
    {
        this.quantity += this.production - this.consumption;
        // If the quantity is negative, throw an exception that will be caught by the controller because the player has lost
        if (this.quantity < 0) {
            throw new IllegalArgumentException("Not enough ressources");
        }

        // If the ressource is tools and the quantity is over 100, throw an exception that will be caught by the controller because the player has won
        if (this.getName() == ResourceType.TOOLS && this.quantity > 100) {
            throw new OutOfMemoryError("You won");
        }
    }
}
