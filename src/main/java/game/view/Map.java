package game.view;

import game.view.buildingViews.BuildingView;

// This class represents the map of the game and contains all the buildings and decors
public class Map {

    // All the informations about the map
    private int rows;
    private int cols;
    private int width;
    private int height;
    private double totalGridWidth;
    private double totalGridHeight;
    private double marginX;
    private double marginY;

    // The buildings, their zone representation and the decors
    private BuildingView buildings[][];
    private String[][] decors;

    // Boolean double array to represent the zones where the buildings are
    private boolean[][] anyBuilding;

    public Map(int rows, int cols, int width, int height, int windowWidth, int windowHeight) {
        this.rows = rows;
        this.cols = cols;
        this.width = width;
        this.height = height;
        this.totalGridWidth = cols * width;
        this.totalGridHeight = rows * height;
        this.marginX = (windowWidth - totalGridWidth) / 2;
        this.marginY = (windowHeight - totalGridHeight) / 2;

        // Initialize the buildings and decors
        buildings = new BuildingView[rows][cols];
        decors = new String[rows][cols];
        anyBuilding = new boolean[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                buildings[i][j] = null;
                decors[i][j] = null;
                anyBuilding[i][j] = false;
            }
        }
    }

    // Getters
    public Map getInstance() {
        return this;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public double getMarginX() {
        return marginX;
    }

    public double getMarginY() {
        return marginY;
    }

    public BuildingView[][] getBuildings() {
        return buildings;
    }

    public BuildingView getBuilding(int i, int j) {
        return buildings[i][j];
    }

    public String getDecor(int i, int j) {
        return decors[i][j];
    }

    // Setters
    public void setBuilding(int i, int j, BuildingView building) {
        buildings[i][j] = building;
    }

    public void setAnyBuilding(int i, int j, boolean b) {
        anyBuilding[i][j] = b;
    }

    public void setDecor(int i, int j, String d) {
        decors[i][j] = d;
    }

    // Remove a building from the map
    public void removeBuilding(int i, int j) {
        System.out.println("Removing building at " + i + " " + j);
        BuildingView building = buildings[i][j];
        if (building != null) {

            building.getImageView().setVisible(false);
        }
        buildings[i][j] = null;
    }

    // Check if there is a building at the given coordinates
    public boolean isAnyBuilding(int i, int j) {
        return anyBuilding[i][j];
    }




}
