package game.model.buildings;

import game.model.ressources.Ressource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BuildingManager {
    private List<Building> buildings;

    public BuildingManager() {
        this.buildings = new ArrayList<>();
    }

    public void addBuilding(Map<Ressource.ResourceType, Integer> requiredResources, Map<Ressource.ResourceType, Integer> production, Map<Ressource.ResourceType, Integer> consumption, int i, int j) {

        // If the building has no production or consumption, we create a building with only required resources
        if (production == null && consumption == null) {
            buildings.add(new Building.Builder()
                    .requiredResources(requiredResources)
                    .positionInGrid(i, j)
                    .build());

        // If the building has no production, we create a building with only required resources and consumption
        } else if (production == null && consumption != null) {
            buildings.add(new Building.Builder()
                    .requiredResources(requiredResources)
                    .positionInGrid(i, j)
                    .consumption(consumption)
                    .build());

        // If the building has no consumption, we create a building with only required resources and production
        } else if (consumption == null && production != null) {
            buildings.add(new Building.Builder()
                    .requiredResources(requiredResources)
                    .positionInGrid(i, j)
                    .production(production)
                    .build());

        // If the building has production and consumption, we create a building with all the parameters
        } else {
            buildings.add(new Building.Builder()
                    .requiredResources(requiredResources)
                    .positionInGrid(i, j)
                    .production(production)
                    .consumption(consumption)
                    .build());
        }
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    // The only way to get a building is by its position in the grid
    public Building getBuilding(int i, int j) {
        for (Building building : buildings) {
            if (building.getI() == i && building.getJ() == j) {
                // We return the building if it is found
                return building;
            }
        }
        return null;
    }

    // The only way to remove a building is by its position in the grid
    public void removeBuilding(int i, int j) {
        Building building = getBuilding(i, j);
        buildings.remove(building);
    }
}