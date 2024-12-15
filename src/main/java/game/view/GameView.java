package game.view;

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

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

public class GameView {

    private static final int WINDOW_WIDTH = 1920;
    private static final int WINDOW_HEIGHT = 1080;
    private final RessourceManager ressourceManager;
    public boolean BuildingPlaced;
    public boolean removeBuildingButtonClicked = false;

    private Stage stage;
    public Controller controller;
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
    boolean isTimelineStarted;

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

    public Timeline getTimeline() {
        return this.timeline;
    }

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

    private void updateLabel(Label label, Ressource.ResourceType type) {
        Ressource ressource = controller.getRessource(type);
        label.setText("\n" + type.name() + " : " + ressource.getQuantity() + " +" + ressource.getProduction() + " -" + ressource.getConsumption());
        label.setFont(new Font(15));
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
        stage.setTitle("Out Pirates game !");

        this.pane = new Pane();
        Canvas canvas = createCanvas();

        board = loadDecorsFromFile(canvas.getGraphicsContext2D(), "src/main/resources/map.txt");
//        board = generateBoard(canvas.getGraphicsContext2D());

        VBox menu = createMenu(pane, canvas);
        HBox topMenu = createTopMenu();

        pane.getChildren().addAll(topMenu, menu, canvas);

        pane.setBackground(new Background(new BackgroundFill(Color.LIGHTBLUE, null, null)));
        Scene scene = new Scene(pane, WINDOW_WIDTH, WINDOW_HEIGHT);
        stage.setScene(scene);
        stage.show();



        if (!isTimelineStarted) {
            timeline.play();
            isTimelineStarted = true;
        }
    }

    private Canvas createCanvas() {
        Canvas canvas = new Canvas(totalGridWidth, totalGridHeight);
        canvas.setLayoutX(marginX);
        canvas.setLayoutY(marginY);
        return canvas;
    }

    private Image[][] loadDecorsFromFile(GraphicsContext gc, String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String[] imagesPath = {"/sand.png", "/grass.png", "/water.png"};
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
                    int index = switch (decor) {
                        case "g" -> 1;
                        case "w" -> 2;
                        default -> 0;
                    };
                    gc.drawImage(images[index], j * width, i * height, width, height);
                    board[i][j] = images[index];
                    map.setDecor(i, j, decors[index]);
                    j++;
                }
                i++;
            }
            for (int k = 0; k < rows; k++) {
                for (int l = 0; l < cols; l++) {
                    System.out.print(map.getDecor(k, l) + " ");
                }
                System.out.println();
            }
            return board;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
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

            // change mouse cursor
            canvas.setOnMouseEntered(ev -> {
                canvas.getScene().setCursor(javafx.scene.Cursor.DEFAULT);
            });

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

        BackButton.setOnAction(e -> {
            controller.setAutomataState(Automata.State.MAIN_MENU);
            MainMenuView mainMenuView = new MainMenuView(stage, controller);
            mainMenuView.showMainMenu(stage);
        });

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
    topMenu.setPrefSize(WINDOW_WIDTH - 100, 70);
    topMenu.setBackground(new Background(new BackgroundFill(Color.WHITE, null, null)));

    String[] imagePaths = {"/rhum.png", "/wood.png", "/stone.png", "/coal.png", "/iron.png", "/steel.png", "/cement.png", "/tools.png", "/lumber.png"};
    Label[] labels = {rhumLabel, woodLabel, stoneLabel, coalLabel, ironLabel, steelLabel, cementLabel, toolsLabel, lumberLabel};

    for (int i = 0; i < imagePaths.length; i++) {
        ImageView imageView = new ImageView(new Image(getClass().getResource(imagePaths[i]).toExternalForm()));
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(40);
        HBox hBox = new HBox(10, imageView, labels[i]);
        topMenu.getChildren().add(hBox);
    }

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

        // change mouse cursor
        canvas.setOnMouseEntered(e -> {
            canvas.getScene().setCursor(javafx.scene.Cursor.CROSSHAIR);
        });

        // crée un event pour toutes les images de batiments dans le pane
        for (int i = 0; i < pane.getChildren().size(); i++) {
            if (pane.getChildren().get(i) instanceof ImageView) {
                ImageView img = (ImageView) pane.getChildren().get(i);
                img.setOnMouseClicked(e -> {
                    int imgI = (int) (img.getLayoutY() - map.getMarginY()) / map.getHeight();
                    int imgJ = (int) (img.getLayoutX() - map.getMarginX()) / map.getWidth();
                    if (img.getOpacity() == 0.6)
                        showPopUp("Cannot destroy a building under construction");
                    else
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
            controller.removeBuilding(i, j);
        }

        // change mouse cursor
        canvas.setOnMouseEntered(e -> {
            canvas.getScene().setCursor(javafx.scene.Cursor.DEFAULT);
        });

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
        messageLabel.setFont(new Font(15));

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> {
            pane.getChildren().remove(insufficientResourcesMenu);
        });

        insufficientResourcesMenu.getChildren().addAll(messageLabel, closeButton);
        pane.getChildren().add(insufficientResourcesMenu);
    }
}