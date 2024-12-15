package game.model;

import game.model.ressources.Ressource;
import game.model.ressources.RessourceManager;
import game.model.buildings.Building;
import game.model.buildings.BuildingManager;
import java.util.Map;

// The Model class is the core of the application. It contains the RessourceManager and the BuildingManager.
public class Model {
    private RessourceManager ressourceManager;
    private BuildingManager buildingManager;

    public Model() {
        this.ressourceManager = new RessourceManager();
        this.buildingManager = new BuildingManager();
    }

    public RessourceManager getRessourceManager() {
        return ressourceManager;
    }

    public BuildingManager getBuildingManager() {
        return buildingManager;
    }

    // Add a building to the buildingManager and update the ressourceManager accordingly
    public void addBuilding(Map<Ressource.ResourceType, Integer> requiredResources, Map<Ressource.ResourceType, Integer> production, Map<Ressource.ResourceType, Integer> consumption, int i, int j) {
        buildingManager.addBuilding(requiredResources, production, consumption, i, j);
        Building building = buildingManager.getBuilding(i, j);

        // We remove the required resources from the ressourceManager for each ressources
        if (building.getProduction() != null) {
            building.getProduction().forEach((type, amount) -> {
                ressourceManager.addProduction(type, amount);
            });
        }

        // We add the required resources to the ressourceManager for each ressources
        if (building.getConsumption() != null) {
            building.getConsumption().forEach((type, amount) -> {
                ressourceManager.addConsumption(type, amount);
            });
        }
    }

    // Removes a building from the buildingManager and update the ressourceManager accordingly
    public void removeBuilding(int i, int j) {
        Building building = buildingManager.getBuilding(i, j);

        // We add the required resources back to the ressourceManager for each ressources
        building.getRequiredResources().forEach((type, amount) -> {
            ressourceManager.increase(type, amount);
        });

        // We remove the production and consumption from the ressourceManager for each ressources
        if (building.getProduction() != null) {
            building.getProduction().forEach((type, amount) -> {
                ressourceManager.removeProduction(type, amount);
            });
        }

        if (building.getConsumption() != null) {
            building.getConsumption().forEach((type, amount) -> {
                ressourceManager.removeConsumption(type, amount);
            });
        }

        // We remove the building from the buildingManager
        buildingManager.removeBuilding(i, j);
    }

    // Check if the ressources are available to build a building, if not, we throw an exception and catch it in the view to display a message to the user
    public void checkRessources(Map<Ressource.ResourceType, Integer> requiredResources) throws IllegalArgumentException {
        requiredResources.forEach((type, amount) -> {
            if (!ressourceManager.getRessource(type).hasEnough(amount)) {
                throw new IllegalArgumentException("Not enough ressources");
            }
        });
    }

    // Removes the required resources from the ressourceManager for each ressources
    public void removeRessources(Map<Ressource.ResourceType, Integer> requiredResources) {
        requiredResources.forEach((type, amount) -> {
            ressourceManager.decrease(type, amount);
        });
    }

    // Gets a ressource from the ressourceManager
    public Ressource getRessource(Ressource.ResourceType type) {
        return ressourceManager.getRessource(type);
    }


    public void updateRessources() throws IllegalArgumentException, OutOfMemoryError {
        ressourceManager.updateRessources();
    }
}