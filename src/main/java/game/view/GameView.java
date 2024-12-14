package game.view;

import game.Manager;
import game.RealTimeSystem;
import game.controller.Automata;
import game.controller.Controller;
import game.model.ressources.Ressource;
import game.model.ressources.RessourceManager;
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
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Random;

public class GameView {

    private static final int WINDOW_WIDTH = 1920;
    private static final int WINDOW_HEIGHT = 1080;
    private final RessourceManager ressourceManager;
    public boolean BuildingPlaced;
    public boolean removeBuildingButtonClicked = false;

    private Stage stage;
    private Automata automata;
    Ressource rhum;
    public boolean BuildingButtonClicked = false;
    public final int rows = 24;
    public final int cols = 24;
    public final int width = 30;
    private final int height = 30;
    private final double totalGridWidth = cols * width;
    private final double totalGridHeight = rows * height;
    private final double marginX = (WINDOW_WIDTH - totalGridWidth) / 2;
    private final double marginY = (WINDOW_HEIGHT - totalGridHeight) / 2;
    private Pane pane;
    Image[][] board;
    HBox bottomMenu;

    Ressource[] ressources = new Ressource[1];
    public Map map;

    private Timeline timeline;

    private Label rhumLabel;
    private Label woodLabel;
    private Label stoneLabel;
    private Label coalLabel;
    private Label ironLabel;
    private Label steelLabel;
    private Label cementLabel;
    private Label toolsLabel;
    private Label lumberLabel;

    public GameView(Stage stage, Automata automata) {
        this.stage = stage;
        this.automata = automata;
        this.map = new Map(rows, cols, width, height);
        this.ressourceManager = new RessourceManager();

        rhumLabel = new Label();
        woodLabel = new Label();
        stoneLabel = new Label();
        coalLabel = new Label();
        ironLabel = new Label();
        steelLabel = new Label();
        cementLabel = new Label();
        toolsLabel = new Label();
        lumberLabel = new Label();

        // ajouter a timeline pour update le wood et rhum
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            updateLabels();
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    private void updateLabels() {
        Ressource wood = this.ressourceManager.getRessource(Ressource.ResourceType.WOOD);
        Ressource rhum = this.ressourceManager.getRessource(Ressource.ResourceType.RHUM);
        Ressource stone = this.ressourceManager.getRessource(Ressource.ResourceType.STONE);
        Ressource coal = this.ressourceManager.getRessource(Ressource.ResourceType.COAL);
        Ressource iron = this.ressourceManager.getRessource(Ressource.ResourceType.IRON);
        Ressource steel = this.ressourceManager.getRessource(Ressource.ResourceType.STEEL);
        Ressource cement = this.ressourceManager.getRessource(Ressource.ResourceType.CEMENT);
        Ressource tools = this.ressourceManager.getRessource(Ressource.ResourceType.TOOLS);
        Ressource lumber = this.ressourceManager.getRessource(Ressource.ResourceType.LUMBER);

        wood.setQuantity(wood.getQuantity() + wood.getProduction());
        rhum.setQuantity(rhum.getQuantity() + rhum.getProduction());
        stone.setQuantity(stone.getQuantity() + stone.getProduction());
        coal.setQuantity(coal.getQuantity() + coal.getProduction());
        iron.setQuantity(iron.getQuantity() + iron.getProduction());
        steel.setQuantity(steel.getQuantity() + steel.getProduction());
        cement.setQuantity(cement.getQuantity() + cement.getProduction());
        tools.setQuantity(tools.getQuantity() + tools.getProduction());
        lumber.setQuantity(lumber.getQuantity() + lumber.getProduction());

        woodLabel.setText("Wood : " + wood.getQuantity() + " (+" + wood.getProduction() + ")");
        rhumLabel.setText("Rhum : " + rhum.getQuantity() + " (+" + rhum.getProduction() + ")");
        stoneLabel.setText("Stone : " + stone.getQuantity() + " (+" + stone.getProduction() + ")");
        coalLabel.setText("Coal : " + coal.getQuantity() + " (+" + coal.getProduction() + ")");
        ironLabel.setText("Iron : " + iron.getQuantity() + " (+" + iron.getProduction() + ")");
        steelLabel.setText("Steel : " + steel.getQuantity() + " (+" + steel.getProduction() + ")");
        cementLabel.setText("Cement : " + cement.getQuantity() + " (+" + cement.getProduction() + ")");
        toolsLabel.setText("Tools : " + tools.getQuantity() + " (+" + tools.getProduction() + ")");
        lumberLabel.setText("Lumber : " + lumber.getQuantity() + " (+" + lumber.getProduction() + ")");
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

    public void showGame(Stage stage) {
        stage.setTitle("Notre jeu de pirates");

        this.pane = new Pane();
        Canvas canvas = createCanvas();
        board = generateBoard(canvas.getGraphicsContext2D());

        VBox menu = createMenu(pane, canvas);
        HBox topMenu = createTopMenu();

        pane.getChildren().addAll(topMenu, menu, canvas);

        Scene scene = new Scene(pane, WINDOW_WIDTH, WINDOW_HEIGHT);
        stage.setScene(scene);
        stage.show();


        timeline.play();
    }

    private Canvas createCanvas() {
        Canvas canvas = new Canvas(totalGridWidth, totalGridHeight);
        canvas.setLayoutX(marginX);
        canvas.setLayoutY(marginY);
        return canvas;
    }

    private Image[][] generateBoard(GraphicsContext gc) {
        String[] imagesPath = {"/sand.png", "/grass.png", "/water.png"};
        String[] decors = {"sand", "grass", "water"};
        Image[] images = new Image[imagesPath.length];
        Image[][] board = new Image[rows][cols];
        Random rand = new Random();

        for (int i = 0; i < imagesPath.length; i++) {
            images[i] = new Image(getClass().getResource(imagesPath[i]).toExternalForm());
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                double x = j * width;
                double y = i * height;
                int index = rand.nextInt(images.length-1);
                gc.drawImage(images[index], x, y, width, height);
                board[i][j] = images[index];
                map.setDecor(i, j, decors[index]);
            }
        }
        return board;
    }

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

        constructHouseButton.setOnAction(e -> {
            removeBuildingButtonClicked = false;
            // remove the listener for the destroy button to avoid conflicts
            for (int n = 0; n < pane.getChildren().size(); n++) {
                if (pane.getChildren().get(n) instanceof ImageView) {
                    ImageView img = (ImageView) pane.getChildren().get(n);
                    img.setOnMouseClicked(null);
                }
            }
            showBottomMenu(pane, canvas);
        });

        quitButton.setOnAction(e -> System.exit(0));

        destroyBuildingButton.setOnAction(e -> {
            BuildingButtonClicked = false;
            removeBuildingButtonClicked = true;
            if (bottomMenu != null) {
                pane.getChildren().remove(bottomMenu);
            }
            setupDestroyInteractions(canvas, pane);
        });

        return menu;
    }

    private HBox createTopMenu() {
        HBox topMenu = new HBox(10);
        topMenu.setLayoutX(100);
        topMenu.setLayoutY(0);
        topMenu.setPrefWidth(WINDOW_WIDTH - 100);
        topMenu.setPrefHeight(70);
        topMenu.setBackground(new Background(new BackgroundFill(Color.GRAY, null, null)));

        ImageView rhumImageView = new ImageView(new Image(getClass().getResource("/rhum.png").toExternalForm()));
        rhumImageView.setFitWidth(40);
        rhumImageView.setFitHeight(40);

        ImageView woodImageView = new ImageView(new Image(getClass().getResource("/wood.png").toExternalForm()));
        woodImageView.setFitWidth(40);
        woodImageView.setFitHeight(40);

        ImageView stoneImageView = new ImageView(new Image(getClass().getResource("/stone.png").toExternalForm()));
        stoneImageView.setFitWidth(40);
        stoneImageView.setFitHeight(40);

        ImageView coalImageView = new ImageView(new Image(getClass().getResource("/coal.png").toExternalForm()));
        coalImageView.setFitWidth(40);
        coalImageView.setFitHeight(40);

        ImageView ironImageView = new ImageView(new Image(getClass().getResource("/iron.png").toExternalForm()));
        ironImageView.setFitWidth(40);
        ironImageView.setFitHeight(40);

        ImageView steelImageView = new ImageView(new Image(getClass().getResource("/steel.png").toExternalForm()));
        steelImageView.setFitWidth(40);
        steelImageView.setFitHeight(40);

        ImageView cementImageView = new ImageView(new Image(getClass().getResource("/cement.png").toExternalForm()));
        cementImageView.setFitWidth(40);
        cementImageView.setFitHeight(40);

        ImageView toolsImageView = new ImageView(new Image(getClass().getResource("/tools.png").toExternalForm()));
        toolsImageView.setFitWidth(40);
        toolsImageView.setFitHeight(40);

        ImageView lumberImageView = new ImageView(new Image(getClass().getResource("/lumber.png").toExternalForm()));
        lumberImageView.setFitWidth(40);
        lumberImageView.setFitHeight(40);

        rhumLabel = new Label("Rhum : " + this.ressourceManager.getRessource(Ressource.ResourceType.RHUM).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.RHUM).getProduction() + ")");
        rhumLabel.setFont(new Font(20));

        woodLabel = new Label("Wood : " + this.ressourceManager.getRessource(Ressource.ResourceType.WOOD).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.WOOD).getProduction() + ")");
        woodLabel.setFont(new Font(20));

        stoneLabel = new Label("Stone : " + this.ressourceManager.getRessource(Ressource.ResourceType.STONE).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.STONE).getProduction() + ")");
        stoneLabel.setFont(new Font(20));

        coalLabel = new Label("Coal : " + this.ressourceManager.getRessource(Ressource.ResourceType.COAL).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.COAL).getProduction() + ")");
        coalLabel.setFont(new Font(20));

        ironLabel = new Label("Iron : " + this.ressourceManager.getRessource(Ressource.ResourceType.IRON).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.IRON).getProduction() + ")");
        ironLabel.setFont(new Font(20));

        steelLabel = new Label("Steel : " + this.ressourceManager.getRessource(Ressource.ResourceType.STEEL).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.STEEL).getProduction() + ")");
        steelLabel.setFont(new Font(20));

        cementLabel = new Label("Cement : " + this.ressourceManager.getRessource(Ressource.ResourceType.CEMENT).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.CEMENT).getProduction() + ")");
        cementLabel.setFont(new Font(20));

        toolsLabel = new Label("Tools : " + this.ressourceManager.getRessource(Ressource.ResourceType.TOOLS).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.TOOLS).getProduction() + ")");
        toolsLabel.setFont(new Font(20));

        lumberLabel = new Label("Lumber : " + this.ressourceManager.getRessource(Ressource.ResourceType.LUMBER).getQuantity() + " (+" + this.ressourceManager.getRessource(Ressource.ResourceType.LUMBER).getProduction() + ")");
        lumberLabel.setFont(new Font(20));

        HBox rhumHBox = new HBox(10, rhumImageView, rhumLabel);
        HBox woodHBox = new HBox(10, woodImageView, woodLabel);
        HBox stoneHBox = new HBox(10, stoneImageView, stoneLabel);
        HBox coalHBox = new HBox(10, coalImageView, coalLabel);
        HBox ironHBox = new HBox(10, ironImageView, ironLabel);
        HBox steelHBox = new HBox(10, steelImageView, steelLabel);
        HBox cementHBox = new HBox(10, cementImageView, cementLabel);
        HBox toolsHBox = new HBox(10, toolsImageView, toolsLabel);
        HBox lumberHBox = new HBox(10, lumberImageView, lumberLabel);

        topMenu.getChildren().addAll(rhumHBox, woodHBox, stoneHBox, coalHBox, ironHBox, steelHBox, cementHBox, toolsHBox, lumberHBox);
        return topMenu;
    }

    private void showBottomMenu(Pane pane, Canvas canvas) {
        bottomMenu = new HBox(10);
        bottomMenu.setLayoutX(100);
        bottomMenu.setLayoutY(WINDOW_HEIGHT - 180);
        bottomMenu.setPrefWidth(WINDOW_WIDTH - 100);
        bottomMenu.setPrefHeight(100);
        bottomMenu.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, null, null)));

        new BuildingButtons(this, pane, canvas, bottomMenu);
    }

    private void setupDestroyInteractions(Canvas canvas, Pane pane) {
        canvas.setOnMouseClicked(e -> {
            int j = (int) (e.getX() / map.getWidth());
            int i = (int) (e.getY() / map.getHeight());
        });

        // crée un event pour toutes les images de batiments dans le pane
        for (int i = 0; i < pane.getChildren().size(); i++) {
            if (pane.getChildren().get(i) instanceof ImageView) {
                ImageView img = (ImageView) pane.getChildren().get(i);
                img.setOnMouseClicked(e -> {
                    int imgI = (int) (img.getLayoutY() - map.getMarginY()) / map.getHeight();
                    int imgJ = (int) (img.getLayoutX() - map.getMarginX()) / map.getWidth();
                    deleteBuilding(imgI, imgJ, canvas);
                });
            }
        }
    }

    public Map getMap() {
        return this.map;
    }

    public void deleteBuilding(int i, int j, Canvas canvas) {
        BuildingView building = this.map.getBuilding(i, j);
        if (building != null) {
            building.hideBuilding();
            this.map.removeBuilding(i, j);
        }

        // remove the listener for the destroy button to avoid conflicts
        for (int n = 0; n < pane.getChildren().size(); n++) {
            if (pane.getChildren().get(n) instanceof ImageView) {
                ImageView img = (ImageView) pane.getChildren().get(n);
                img.setOnMouseClicked(null);
            }
        }
    }

        public void showPopUp(String message) {
        VBox insufficientResourcesMenu = new VBox(10);
        insufficientResourcesMenu.setLayoutX((WINDOW_WIDTH - 400) / 2);
        insufficientResourcesMenu.setLayoutY((WINDOW_HEIGHT - 100) / 2);
        insufficientResourcesMenu.setPrefWidth(400);
        insufficientResourcesMenu.setPrefHeight(100);
        insufficientResourcesMenu.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, null, null)));

        Label messageLabel = new Label(message);
        messageLabel.setFont(new Font(20));

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> {
            pane.getChildren().remove(insufficientResourcesMenu);
        });

        insufficientResourcesMenu.getChildren().addAll(messageLabel, closeButton);
        pane.getChildren().add(insufficientResourcesMenu);



    }


}