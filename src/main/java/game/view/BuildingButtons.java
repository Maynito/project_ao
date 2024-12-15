package game.view;

import game.view.buildingViews.buildings.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

// This class is responsible for creating the buttons that allow the player to build buildings
public class BuildingButtons {
    private final GameView gameView;

    public BuildingButtons(GameView gameView, Pane pane, Canvas canvas, HBox bottomMenu) {
        this.gameView = gameView;
        createButtons(pane, canvas, bottomMenu);
    }

    // This method creates the buttons for the buildings
    private void createButtons(Pane pane, Canvas canvas, HBox bottomMenu) {

        // The names of the buildings, the labels of the buttons and the classes of the buildings
        String[] buildingNames = {"cabin", "house", "appartment", "rumfactory", "quarry", "lumbermill", "windmill", "steelmill", "toolfactory"};
        String[] buttonLabels = {"Cabin", "House", "Apartment", "Rhum Distillery", "Quarry", "Lumber Mill", "Wind Mill", "Steel Mill", "Tool Factory"};
        Class<?>[] buildingClasses = {Cabin.class, House.class, Appartment.class, RumDistillery.class, Quarry.class, LumberMill.class, WindMill.class, SteelMill.class, ToolFactory.class};

        // For each building, we create a button with the corresponding image and label
        for (int i = 0; i < buildingNames.length; i++) {
            ImageView imageView = new ImageView(new Image(getClass().getResource("/buildings/" + buildingNames[i] + ".png").toExternalForm()));
            imageView.setFitHeight(60);
            imageView.setPreserveRatio(true);

            Button button = new Button("\n" + buttonLabels[i], imageView);
            int index = i;

            // When the button is clicked, we create an instance of the building that the button represents
            button.setOnAction(e -> {
                gameView.BuildingButtonClicked = true;
                try {
                    buildingClasses[index].getConstructor(Canvas.class, GameView.class).newInstance(canvas, gameView);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
            bottomMenu.getChildren().add(button);
        }
        pane.getChildren().add(bottomMenu);
    }
}