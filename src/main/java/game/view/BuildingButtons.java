package game.view;

import game.view.buildingViews.buildings.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

public class BuildingButtons {
    public GameView gameView;
    public Pane pane;
    public Canvas canvas;
    public HBox bottomMenu;

    public BuildingButtons(GameView gameView, Pane pane, Canvas canvas, HBox bottomMenu) {
        this.gameView = gameView;
        createButtons(pane, canvas, bottomMenu);
    }

    void createButtons(Pane pane, Canvas canvas, HBox bottomMenu) {
        ImageView cabinImageView = new ImageView(new Image(getClass().getResource("/cabin.png").toExternalForm()));
        cabinImageView.setFitWidth(60);
        cabinImageView.setPreserveRatio(true);

        Button cabinButton = new Button();
        cabinButton.setGraphic(cabinImageView);
        cabinButton.setText("\nCabin");


        ImageView houseImageView = new ImageView(new Image(getClass().getResource("/house.png").toExternalForm()));
        houseImageView.setFitWidth(60);
        houseImageView.setPreserveRatio(true);

        Button houseButton = new Button();
        houseButton.setGraphic(houseImageView);
        houseButton.setText("\nHouse");


        ImageView aprtImageView = new ImageView(new Image(getClass().getResource("/appartment.png").toExternalForm()));
        aprtImageView.setFitWidth(60);
        aprtImageView.setPreserveRatio(true);

        Button aprtButton = new Button();
        aprtButton.setGraphic(aprtImageView);
        aprtButton.setText("\nApartment");


        ImageView RDView = new ImageView(new Image(getClass().getResource("/rumfactory.png").toExternalForm()));
        RDView.setFitWidth(60);
        RDView.setPreserveRatio(true);

        Button RDButton = new Button();
        RDButton.setGraphic(RDView);
        RDButton.setText("\nFarm");


        ImageView quarryImageView = new ImageView(new Image(getClass().getResource("/quarry.png").toExternalForm()));
        quarryImageView.setFitWidth(60);
        quarryImageView.setPreserveRatio(true);

        Button quarryButton = new Button();
        quarryButton.setGraphic(quarryImageView);
        quarryButton.setText("\nQuarry");


        ImageView lumberMillImageView = new ImageView(new Image(getClass().getResource("/lumbermill.png").toExternalForm()));
        lumberMillImageView.setFitWidth(60);
        lumberMillImageView.setPreserveRatio(true);

        Button lumberMillButton = new Button();
        lumberMillButton.setGraphic(lumberMillImageView);
        lumberMillButton.setText("\nLumber Mill");


        ImageView windMillImageView = new ImageView(new Image(getClass().getResource("/windmill.png").toExternalForm()));
        windMillImageView.setFitWidth(60);
        windMillImageView.setPreserveRatio(true);

        Button windMillButton = new Button();
        windMillButton.setGraphic(windMillImageView);
        windMillButton.setText("\nWind Mill");



        ImageView steelMillImageView = new ImageView(new Image(getClass().getResource("/steelmill.png").toExternalForm()));
        steelMillImageView.setFitWidth(60);
        steelMillImageView.setPreserveRatio(true);

        Button steelMillButton = new Button();
        steelMillButton.setGraphic(steelMillImageView);
        steelMillButton.setText("\nSteel Mill");


        ImageView toolFactoryImageView = new ImageView(new Image(getClass().getResource("/toolfactory.png").toExternalForm()));
        toolFactoryImageView.setFitWidth(60);
        toolFactoryImageView.setPreserveRatio(true);

        Button toolFactoryButton = new Button();
        toolFactoryButton.setGraphic(toolFactoryImageView);
        toolFactoryButton.setText("\nTool Factory");


        cabinButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new Cabin(canvas, gameView);
        });

        houseButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new House(canvas, gameView);
        });

        aprtButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new Appartment(canvas, gameView);
        });

        RDButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new RumDistillery(canvas, gameView);
        });

        quarryButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new Quarry(canvas, gameView);
        });

        lumberMillButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new LumberMill(canvas, gameView);
        });

        windMillButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new WindMill(canvas, gameView);
        });

        steelMillButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new SteelMill(canvas, gameView);
        });

        toolFactoryButton.setOnAction(e -> {
            gameView.BuildingButtonClicked = true;
            gameView.removeBuildingButtonClicked = false;
            new ToolFactory(canvas, gameView);
        });

        bottomMenu.getChildren().addAll(
                cabinButton,
                houseButton,
                aprtButton,
                RDButton,
                quarryButton,
                lumberMillButton,
                windMillButton,
                steelMillButton,
                toolFactoryButton
        );





        pane.getChildren().add(bottomMenu);


    }

}
