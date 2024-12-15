package game.view;

import game.controller.Automata;
import game.controller.Controller;
import game.model.ressources.Ressource;
import game.view.buildingViews.BuildingView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

// GameView is a class that represents the view of the game in its entirety
public class GameView {

    // Window dimensions
    private static final int WINDOW_WIDTH = 1600;
    private static final int WINDOW_HEIGHT = 900;

    // Booleans to check if the buttons are clicked
    public boolean removeBuildingButtonClicked = false;
    public boolean BuildingButtonClicked = false;

    private Stage stage;
    public Controller controller;


    // Map dimensions
    public Map map;
    public final int rows = 24;
    public final int cols = 24;
    public final int width = 30;
    private final int height = 30;
    private final double totalGridWidth = cols * width;
    private final double totalGridHeight = rows * height;

    // Margins to center the grid
    private final double marginX = (WINDOW_WIDTH - totalGridWidth) / 2;
    private final double marginY = (WINDOW_HEIGHT - totalGridHeight) / 2;

    // Pane to add the elements
    private Pane pane;

    // Board to store the images of the map
    Image[][] board;

    // Bottom menu to add the buttons
    HBox bottomMenu;

    // Timeline to update the resources
    private Timeline timeline;
    boolean isTimelineStarted;

    // Labels to display the resources
    private Label rhumLabel;
    private Label woodLabel;
    private Label stoneLabel;
    private Label coalLabel;
    private Label ironLabel;
    private Label steelLabel;
    private Label cementLabel;
    private Label toolsLabel;
    private Label lumberLabel;

    public GameView(Stage stage, Controller controller) {
        this.stage = stage;
        this.controller = controller;
        this.map = new Map(rows, cols, width, height, WINDOW_WIDTH, WINDOW_HEIGHT);

        rhumLabel = new Label();
        woodLabel = new Label();
        stoneLabel = new Label();
        coalLabel = new Label();
        ironLabel = new Label();
        steelLabel = new Label();
        cementLabel = new Label();
        toolsLabel = new Label();
        lumberLabel = new Label();


        // Update the labels every second, to display the resources
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            updateLabels();
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    // Getters and setters
    public Timeline getTimeline() {
        return this.timeline;
    }

    public GameView getInstance() {
        return this;
    }

    public Pane getPane() {
        return this.pane;
    }

    public HBox getBottomMenu() {
        return this.bottomMenu;
    }

    public Map getMap() {
        return this.map;
    }

    // This method updates the labels of the resources
    private void updateLabels() {
        controller.updateRessources();
        updateLabel(woodLabel, Ressource.ResourceType.WOOD);
        updateLabel(rhumLabel, Ressource.ResourceType.RHUM);
        updateLabel(stoneLabel, Ressource.ResourceType.STONE);
        updateLabel(coalLabel, Ressource.ResourceType.COAL);
        updateLabel(ironLabel, Ressource.ResourceType.IRON);
        updateLabel(steelLabel, Ressource.ResourceType.STEEL);
        updateLabel(cementLabel, Ressource.ResourceType.CEMENT);
        updateLabel(toolsLabel, Ressource.ResourceType.TOOLS);
        updateLabel(lumberLabel, Ressource.ResourceType.LUMBER);
    }

    // This method updates a label with the quantity, production and consumption of a resource
    private void updateLabel(Label label, Ressource.ResourceType type) {
        Ressource ressource = controller.getRessource(type);
        label.setText("\n" + type.name() + " : " + ressource.getQuantity() + " +" + ressource.getProduction() + " -" + ressource.getConsumption());
        label.setFont(new Font(13));
    }

    // This method shows the game
    public void showGame(Stage stage, boolean isRandom) {
        stage.setTitle("Out Pirates game !");

        this.pane = new Pane();
        Canvas canvas = createCanvas();
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // If the map is random, generate a random map, otherwise load the map from a file
        if (isRandom) {
            board = generateBoard(gc);
        } else {
            board = loadDecorsFromFile(gc, "src/main/resources/map.txt");
        }

        // Generate the Menu and the Inventory
        VBox menu = createMenu(pane, canvas);
        HBox topMenu = createInventory();

        pane.getChildren().addAll(topMenu, menu, canvas);

        // Set the background color
        pane.setBackground(new Background(new BackgroundFill(Paint.valueOf("#6BB7D7"), null, null)));
        Scene scene = new Scene(pane, WINDOW_WIDTH, WINDOW_HEIGHT);
        stage.setScene(scene);
        stage.show();


        // Start the timeline
        if (!isTimelineStarted) {
            timeline.play();
            isTimelineStarted = true;
        }
    }

    // This method creates a canvas
    private Canvas createCanvas() {
        Canvas canvas = new Canvas(totalGridWidth, totalGridHeight);

        // Center the grid
        canvas.setLayoutX(marginX);
        canvas.setLayoutY(marginY);
        return canvas;
    }

    // Load the decors from a file
    private Image[][] loadDecorsFromFile(GraphicsContext gc, String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            // Load the images and the decors associated
            String[] imagesPath = {"/textures/sand.png", "/textures/grass.png", "/textures/water.png"};
            Image[] images = new Image[imagesPath.length];
            String[] decors = {"sand", "grass", "water"};
            Image[][] board = new Image[rows][cols];

            for (int i = 0; i < imagesPath.length; i++) {
                images[i] = new Image(getClass().getResource(imagesPath[i]).toExternalForm());
            }

            String line;
            int i = 0;
            while ((line = br.readLine()) != null) {
                String[] decorsList = line.split(",");
                int j = 0; // Reset column index for each new row
                for (String decor : decorsList) {
                    // Assign the index of the image based on the decor
                    int index = switch (decor) {
                        // The decor is grass
                        case "g" -> 1;
                        // The decor is water
                        case "w" -> 2;
                        // The decor is sand
                        default -> 0;
                    };

                    // Draw the image on the canvas
                    gc.drawImage(images[index], j * width, i * height, width, height);
                    board[i][j] = images[index];
                    map.setDecor(i, j, decors[index]);
                    j++;
                }
                i++;
            }

            // Return the board
            return board;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    // Generate a random map
    private Image[][] generateBoard(GraphicsContext gc) {

        // Load the images and the decors associated
        String[] imagesPath = {"/textures/sand.png", "/textures/grass.png", "/textures/sand.png", "/textures/grass.png", "/textures/water.png"};
        String[] decors = {"sand", "grass", "sand", "grass", "water"};
        Image[] images = new Image[imagesPath.length];
        Image[][] board = new Image[rows][cols];
        Random rand = new Random();

        for (int i = 0; i < imagesPath.length; i++) {
            images[i] = new Image(getClass().getResource(imagesPath[i]).toExternalForm());
        }

        // Generate the random map
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                double x = j * width;
                double y = i * height;
                int index = rand.nextInt(images.length);

                // Draw the image on the canvas
                gc.drawImage(images[index], x, y, width, height);
                board[i][j] = images[index];
                map.setDecor(i, j, decors[index]);
            }
        }
        return board;
    }

    // Create the menu
    private VBox createMenu(Pane pane, Canvas canvas) {
        VBox menu = new VBox(10);
        menu.setLayoutX(0);
        menu.setLayoutY(0);
        menu.setPrefWidth(100);
        menu.setPrefHeight(WINDOW_HEIGHT);
        menu.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, null, null)));

        Label menuLabel = new Label("Menu");
        menuLabel.setFont(new Font(20));

        Button quitButton = new Button("Quit");
        Button BackButton = new Button("Back");
        Button constructHouseButton = new Button("Construct House");
        Button destroyBuildingButton = new Button("Destroy Building");

        menu.getChildren().addAll(menuLabel, quitButton, BackButton, constructHouseButton, destroyBuildingButton);

        // Construct a house
        constructHouseButton.setOnAction(e -> {
            removeBuildingButtonClicked = false;

            // change mouse cursor
            canvas.setOnMouseEntered(ev -> {
                canvas.getScene().setCursor(javafx.scene.Cursor.DEFAULT);
            });

            // remove the listener for the destroy button from each buildings to avoid conflicts
            for (int n = 0; n < pane.getChildren().size(); n++) {
                if (pane.getChildren().get(n) instanceof ImageView) {
                    ImageView img = (ImageView) pane.getChildren().get(n);
                    img.setOnMouseClicked(null);
                }
            }
            showBottomMenu(pane, canvas);
        });

        // Quit the game
        quitButton.setOnAction(e -> System.exit(0));

        // Go back to the main menu via the controller
        BackButton.setOnAction(e -> {
            controller.setAutomataState(Automata.State.MAIN_MENU);
            MainMenuView mainMenuView = new MainMenuView(stage, controller);
            mainMenuView.showMainMenu(stage);
        });

        // Destroy a building
        destroyBuildingButton.setOnAction(e -> {
            BuildingButtonClicked = false;
            removeBuildingButtonClicked = true;
            if (bottomMenu != null) {
                pane.getChildren().remove(bottomMenu);
            }

            // Setup the interactions to destroy a building
            setupDestroyInteractions(canvas, pane);
        });

        return menu;
    }

    // Create the top menu
    private HBox createInventory() {
        HBox Inventory = new HBox(10);
        Inventory.setLayoutX(100);
        Inventory.setLayoutY(0);
        Inventory.setPrefSize(WINDOW_WIDTH - 100, 70);
        Inventory.setBackground(new Background(new BackgroundFill(Color.WHITE, null, null)));

        // Create the labels for the resources
        String[] imagePaths = {"/ressources/rhum.png", "/ressources/wood.png", "/ressources/stone.png", "/ressources/coal.png", "/ressources/iron.png", "/ressources/steel.png", "/ressources/cement.png", "/ressources/tools.png", "/ressources/lumber.png"};
        Label[] labels = {rhumLabel, woodLabel, stoneLabel, coalLabel, ironLabel, steelLabel, cementLabel, toolsLabel, lumberLabel};

        // Add the images and the labels to the inventory
        for (int i = 0; i < imagePaths.length; i++) {
            ImageView imageView = new ImageView(new Image(getClass().getResource(imagePaths[i]).toExternalForm()));
            imageView.setPreserveRatio(true);
            imageView.setFitWidth(40);
            HBox hBox = new HBox(10, imageView, labels[i]);
            Inventory.getChildren().add(hBox);
        }

        return Inventory;
    }

    // Create the bottom menu with the buttons to build buildings
    private void showBottomMenu(Pane pane, Canvas canvas) {
        bottomMenu = new HBox(10);
        bottomMenu.setLayoutX(100);
        bottomMenu.setLayoutY(WINDOW_HEIGHT - 80);
        bottomMenu.setPrefWidth(WINDOW_WIDTH - 100);
        bottomMenu.setPrefHeight(100);
        bottomMenu.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, null, null)));

        // Create the buttons to build buildings
        new BuildingButtons(this, pane, canvas, bottomMenu);
    }

    // Setup the interactions to destroy a building
    private void setupDestroyInteractions(Canvas canvas, Pane pane) {
        // change mouse cursor
        canvas.setOnMouseEntered(e -> {
            canvas.getScene().setCursor(javafx.scene.Cursor.CROSSHAIR);
        });

        // Add a listener to each building to destroy it when clicked on its image
        for (int i = 0; i < pane.getChildren().size(); i++) {
            if (pane.getChildren().get(i) instanceof ImageView) {
                ImageView img = (ImageView) pane.getChildren().get(i);
                img.setOnMouseClicked(e -> {
                    int imgI = (int) (img.getLayoutY() - map.getMarginY()) / map.getHeight();
                    int imgJ = (int) (img.getLayoutX() - map.getMarginX()) / map.getWidth();

                    // Check if the building is under construction
                    if (img.getOpacity() == 0.6)
                        showPopUp("Cannot destroy a building under construction");
                    // If not, delete the building
                    else
                        deleteBuilding(imgI, imgJ, canvas);
                });
            }
        }
    }


    // This method deletes a building
    public void deleteBuilding(int i, int j, Canvas canvas) {

        // Get the building at the given coordinates in the grid and remove it from the model and the canvas
        BuildingView building = this.map.getBuilding(i, j);
        if (building != null) {
            building.hideBuilding();
            this.map.removeBuilding(i, j);
            controller.removeBuilding(i, j);
        }

        // change mouse cursor
        canvas.setOnMouseEntered(e -> {
            canvas.getScene().setCursor(javafx.scene.Cursor.DEFAULT);
        });

        // remove the listener for the destroy button from each buildings to avoid conflicts
        for (int n = 0; n < pane.getChildren().size(); n++) {
            if (pane.getChildren().get(n) instanceof ImageView) {
                ImageView img = (ImageView) pane.getChildren().get(n);
                img.setOnMouseClicked(null);
            }
        }
    }

    // This method shows a popup with a message
    public void showPopUp(String message) {
        VBox insufficientResourcesMenu = new VBox(10);
        insufficientResourcesMenu.setLayoutX((WINDOW_WIDTH - 400) / 2);
        insufficientResourcesMenu.setLayoutY((WINDOW_HEIGHT - 100) / 2);
        insufficientResourcesMenu.setPrefWidth(400);
        insufficientResourcesMenu.setPrefHeight(100);
        insufficientResourcesMenu.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, null, null)));

        Label messageLabel = new Label(message);
        messageLabel.setFont(new Font(15));

        // Close the popup
        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> {
            pane.getChildren().remove(insufficientResourcesMenu);
        });

        insufficientResourcesMenu.getChildren().addAll(messageLabel, closeButton);
        pane.getChildren().add(insufficientResourcesMenu);
    }
}