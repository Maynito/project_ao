package game.view.buildingViews;

import javafx.scene.image.ImageView;

public interface BuildingView {
    public void showBuilding();
    public void hideBuilding();
    public void moveBuilding(int x, int y);

    ImageView getImageView();
//    public void addBuilding();
//    public void updateBuilding();
//    public void getBuilding();
//    public void setBuilding();
}
