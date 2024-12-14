package game.view;

import game.controller.Automata;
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
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Random;

public class GameView {

    private static final int WINDOW_WIDTH = 1920;
    private static final int WINDOW_HEIGHT = 1080;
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

    public GameView(Stage stage, Automata automata) {
        this.stage = stage;
        this.automata = automata;
        this.map = new Map(rows, cols, width, height);
        this.rhum = new Ressource("Rhum", 10);
        rhum.setProduction(2);

        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> updateRhumQuantity(rhum.getProduction())));
        timeline.setCycleCount(Timeline.INDEFINITE);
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
        VBox topMenu = createTopMenu();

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
        Button getRhumButton = new Button("Get Rhum");
        Button restartButton = new Button("Restart");
        Button constructHouseButton = new Button("Construct House");
        Button destroyBuildingButton = new Button("Destroy Building");

        menu.getChildren().addAll(menuLabel, quitButton, getRhumButton, restartButton, constructHouseButton, destroyBuildingButton);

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

        getRhumButton.setOnAction(e -> updateRhumQuantity(1));
        quitButton.setOnAction(e -> System.exit(0));
        restartButton.setOnAction(e -> automata.setCurrentState(Automata.State.MAIN_MENU));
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

    private void updateRhumQuantity(int i) {
        this.rhum.setQuantity(this.rhum.getQuantity() + i);
        rhumLabel.setText("Rhum : " + this.rhum.getQuantity() + " (+" + this.rhum.getProduction() + ")");
    }

    private VBox createTopMenu() {
        VBox topMenu = new VBox(10);
        topMenu.setLayoutX(100);
        topMenu.setLayoutY(0);
        topMenu.setPrefWidth(WINDOW_WIDTH - 100);
        topMenu.setPrefHeight(100);

        ImageView rhumImageView = new ImageView(new Image(getClass().getResource("/rhum.png").toExternalForm()));
        rhumImageView.setFitWidth(50);
        rhumImageView.setFitHeight(50);

        // afficher la quantité ajouté chaque seconde
        rhumLabel = new Label("Rhum : " + this.rhum.getQuantity() + " (+" + this.rhum.getProduction() + ")");
        rhumLabel.setFont(new Font(20));

        topMenu.getChildren().addAll(rhumImageView, rhumLabel);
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



//    void updateRessources() {
//        for (Ressource ressource : ressources) {
//            ressource.update();
//        }
//    }


}