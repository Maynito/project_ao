package game.view;

import javafx.scene.image.ImageView;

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
    private ImageView map[][];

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
        map = new ImageView[rows][cols];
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
        buildings[i][j] = null;
    }

    public ImageView[][] getMap() {
        return map;
    }

    public void setDecor(int i, int j, ImageView img) {
        map[i][j] = img;
    }
}
