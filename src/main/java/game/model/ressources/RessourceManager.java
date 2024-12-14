package game.model.ressources;

public class RessourceManager {

    private Ressource[] ressources;

    public RessourceManager() {
        ressources = new Ressource[9];
        ressources[0] = new Ressource(Ressource.ResourceType.RHUM, 50, 0);
        ressources[1] = new Ressource(Ressource.ResourceType.WOOD, 20,0);
        ressources[2] = new Ressource(Ressource.ResourceType.STONE, 20,0);
        ressources[3] = new Ressource(Ressource.ResourceType.COAL, 20,0);
        ressources[4] = new Ressource(Ressource.ResourceType.IRON, 20,0);
        ressources[5] = new Ressource(Ressource.ResourceType.STEEL, 20,0);
        ressources[6] = new Ressource(Ressource.ResourceType.CEMENT, 20,0);
        ressources[7] = new Ressource(Ressource.ResourceType.TOOLS, 20,0);
        ressources[8] = new Ressource(Ressource.ResourceType.LUMBER, 20,0);
    }

    public void addProduction(String name, int quantity) {
        for (Ressource ressource : ressources) {
            if (ressource.getName().equals(name)) {
                ressource.increaseProduction(quantity);
            }
        }
    }


    public void setRessourceQuantity(String name, int quantity) {
        for (Ressource ressource : ressources) {
            if (ressource.getName().equals(name)) {
                ressource.setQuantity(quantity);
            }
        }
    }

    public Ressource getRessource(Ressource.ResourceType ressource) {
        for (Ressource r : ressources) {
            if (r.getName().equals(ressource)) {
                return r;
            }
        }
        return null;
    }

}
