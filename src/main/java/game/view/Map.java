package game.view;

import game.view.buildingViews.BuildingView;
import javafx.scene.image.Image;

public class Map {

    private int rows;
    private int cols;
    private int width;
    private int height;
    private double totalGridWidth;
    private double totalGridHeight;
    private double marginX;
    private double marginY;

    private BuildingView buildings[][];
    private String[][] decors;
    private boolean[][] anyBuilding;

    public Map(int rows, int cols, int width, int height) {
        this.rows = rows;
        this.cols = cols;
        this.width = width;
        this.height = height;
        this.totalGridWidth = cols * width;
        this.totalGridHeight = rows * height;
        this.marginX = (1920 - totalGridWidth) / 2;
        this.marginY = (1080 - totalGridHeight) / 2;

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

    public double getTotalGridWidth() {
        return totalGridWidth;
    }

    public double getTotalGridHeight() {
        return totalGridHeight;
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

    public void setBuilding(int i, int j, BuildingView building) {
        buildings[i][j] = building;
    }

    public BuildingView getBuilding(int i, int j) {
        return buildings[i][j];
    }

    public void removeBuilding(int i, int j) {
        System.out.println("Removing building at " + i + " " + j);
        BuildingView building = buildings[i][j];
        if (building != null) {

            building.getImageView().setVisible(false);
        }
        buildings[i][j] = null;
    }

    public boolean isAnyBuilding(int i, int j) {
        return anyBuilding[i][j];
    }

    public void setAnyBuilding(int i, int j, boolean b) {
        anyBuilding[i][j] = b;
    }

    public void setDecor(int i, int j, String d) {
        decors[i][j] = d;
    }

    public String getDecor(int i, int j) {
        return decors[i][j];
    }

}
