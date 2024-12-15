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
        if (production == null && consumption == null) {
            buildings.add(new Building.Builder()
                    .requiredResources(requiredResources)
                    .positionInGrid(i, j)
                    .build());
        } else if (production == null && consumption != null) {
            buildings.add(new Building.Builder()
                    .requiredResources(requiredResources)
                    .positionInGrid(i, j)
                    .consumption(consumption)
                    .build());
        } else if (consumption == null && production != null) {
            buildings.add(new Building.Builder()
                    .requiredResources(requiredResources)
                    .positionInGrid(i, j)
                    .production(production)
                    .build());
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

    public Building getBuilding(int i, int j) {
        for (Building building : buildings) {
            if (building.getI() == i && building.getJ() == j) {
                return building;
            }
        }
        return null;
    }

    public void removeBuilding(int i, int j) {
        Building building = getBuilding(i, j);
        buildings.remove(building);
    }
}