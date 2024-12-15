package game.model.ressources;

// Class that represents all the resources in the game
public class RessourceManager {

    private Ressource[] ressources;

    // Initialize the resources array with the different types of resources
    public RessourceManager() {
        ressources = new Ressource[9];
        ressources[0] = new Ressource(Ressource.ResourceType.RHUM, 50, 0);
        ressources[1] = new Ressource(Ressource.ResourceType.WOOD, 20,0);
        ressources[2] = new Ressource(Ressource.ResourceType.STONE, 10,0);
        ressources[3] = new Ressource(Ressource.ResourceType.COAL, 0,0);
        ressources[4] = new Ressource(Ressource.ResourceType.IRON, 0,0);
        ressources[5] = new Ressource(Ressource.ResourceType.STEEL, 0,0);
        ressources[6] = new Ressource(Ressource.ResourceType.CEMENT, 0,0);
        ressources[7] = new Ressource(Ressource.ResourceType.TOOLS, 0,0);
        ressources[8] = new Ressource(Ressource.ResourceType.LUMBER, 0,0);
    }

    // Adds production to a resource
    public void addProduction(Ressource.ResourceType name, int quantity) {
        for (Ressource ressource : ressources) {
            if (ressource.getName().equals(name)) {
                ressource.increaseProduction(quantity);
            }
        }
    }

    // Adds consumption to a resource
    public void addConsumption(Ressource.ResourceType name, int quantity) {
        for (Ressource ressource : ressources) {
            if (ressource.getName().equals(name)) {
                ressource.increaseConsumption(quantity);
            }
        }
    }

    // Removes production from a resource
    public void removeProduction(Ressource.ResourceType name, int quantity) {
        for (Ressource ressource : ressources) {
            if (ressource.getName().equals(name)) {
                ressource.decreaseProduction(quantity);
            }
        }
    }

    // Removes consumption from a resource
    public void removeConsumption(Ressource.ResourceType name, int quantity) {
        for (Ressource ressource : ressources) {
            if (ressource.getName().equals(name)) {
                ressource.decreaseConsumption(quantity);
            }
        }
    }

    // Gets a resource by its type
    public Ressource getRessource(Ressource.ResourceType ressource) {
        for (Ressource r : ressources) {
            if (r.getName().equals(ressource)) {
                return r;
            }
        }
        return null;
    }

    // Increases the quantity of a resource
    public void increase(Ressource.ResourceType name, int quantity) {
        for (Ressource ressource : ressources) {
            if (ressource.getName().equals(name)) {
                ressource.addQuantity(quantity);
            }
        }
    }

    // Decreases the quantity of a resource
    public void decrease(Ressource.ResourceType name, int quantity) {
        for (Ressource ressource : ressources) {
            if (ressource.getName().equals(name)) {
                ressource.consume(quantity);
            }
        }
    }

    // Updates the quantity of all resources according to the production and consumption
    public void updateRessources() throws IllegalArgumentException, OutOfMemoryError {
        for (Ressource ressource : ressources) {
            ressource.updateRessourceQuantity();
        }
    }
}
