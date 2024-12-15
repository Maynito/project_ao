package game.model;

import game.model.ressources.Ressource;
import game.model.ressources.RessourceManager;
import game.model.buildings.Building;
import game.model.buildings.BuildingManager;
import java.util.HashMap;
import java.util.Map;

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

    public void addBuilding(Map<Ressource.ResourceType, Integer> requiredResources, Map<Ressource.ResourceType, Integer> production, Map<Ressource.ResourceType, Integer> consumption, int i, int j) {
        buildingManager.addBuilding(requiredResources, production, consumption, i, j);
        Building building = buildingManager.getBuilding(i, j);

        if (building.getProduction() != null) {
            building.getProduction().forEach((type, amount) -> {
                ressourceManager.addProduction(type, amount);
            });
        }

        if (building.getConsumption() != null) {
            building.getConsumption().forEach((type, amount) -> {
                ressourceManager.addConsumption(type, amount);
            });
        }
    }

    public void removeBuilding(int i, int j) {
        Building building = buildingManager.getBuilding(i, j);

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

        buildingManager.removeBuilding(i, j);
    }

    public void checkRessources(Map<Ressource.ResourceType, Integer> requiredResources) throws IllegalArgumentException {
        requiredResources.forEach((type, amount) -> {
            if (!ressourceManager.getRessource(type).hasEnough(amount)) {
                throw new IllegalArgumentException("Not enough ressources");
            }
        });
    }

    public void removeRessources(Map<Ressource.ResourceType, Integer> requiredResources) {
        requiredResources.forEach((type, amount) -> {
            ressourceManager.decrease(type, amount);
        });
    }

    public Ressource getRessource(Ressource.ResourceType type) {
        return ressourceManager.getRessource(type);
    }

    public void updateRessources() throws IllegalArgumentException, OutOfMemoryError {
        ressourceManager.updateRessources();
    }
}