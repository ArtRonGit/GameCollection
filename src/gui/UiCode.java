package gui;

import gamecollection.Collector;
import gamecollection.GameCard;
import gamecollection.GameModelManager;
import gamecollection.controller.GameController;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.Alert;

import java.io.IOException;

public class UiCode extends Application {
    private static final String DATA_FILE = "controllerTest.dat";
    private static final String DEFAULT_COLLECTOR = "Artur";

    private Scene scene;
    private HBox middlebox = new HBox();
    private GameModelManager modelManager;
    private GameController controller;

    public void start(Stage window) {
        SideMenu side_menu = new SideMenu(this);

        initializeData();

        updateMenu(0);

        Background background = new Background();

        StackPane mainPane = new StackPane();

        mainPane.setMinSize(1280, 720);
        mainPane.setMaxSize(1600, 900);

        mainPane.getChildren().addAll(
                background,
                middlebox,
                side_menu);

        StackPane.setAlignment(side_menu, Pos.CENTER_LEFT);

        scene = new Scene(mainPane);

        window.setScene(scene);
        window.setResizable(true);
        window.show();
    }

    private void initializeData() {
        try {
            modelManager = new GameModelManager(DATA_FILE);

            Collector defaultCollector = findCollector(DEFAULT_COLLECTOR);

            if (defaultCollector != null) {
                controller = new GameController(
                        modelManager, defaultCollector);

                System.out.println(
                        "Loaded " + controller.getNumberOfGames()
                                + " games for "
                                + defaultCollector.getUsername());
            } else {
                System.out.println(
                        "No collectors found in " + DATA_FILE);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(
                    "Could not load " + DATA_FILE
                            + ": " + e.getMessage());
        }
    }

    private Collector findCollector(String username) {
        for (int i = 0; i < modelManager.getNumberOfCollectors(); i++) {
            Collector collector = modelManager.getCollector(i);

            if (collector != null &&
                    username.equalsIgnoreCase(
                            collector.getUsername())) {
                return collector;
            }
        }

        return modelManager.getNumberOfCollectors() > 0
                ? modelManager.getCollector(0)
                : null;
    }

    public void updateMenu(int menuState) {
        if (scene != null) {
            StackPane root = (StackPane) scene.getRoot();

            root.getChildren().removeIf(
                    node -> node instanceof M1AddGameMenu);
        }

        middlebox.getChildren().clear();

        switch (menuState) {
            case 0: {
                M0LibraryMenu libraryMenu = new M0LibraryMenu(controller, this::showCardInspection);

                HBox.setHgrow(libraryMenu, Priority.ALWAYS);

                middlebox.getChildren().add(libraryMenu);
                break;
            }

            case 1: {
                M1AddGameMenu addGameMenu = new M1AddGameMenu(controller, this);

                StackPane root = (StackPane) scene.getRoot();

                root.getChildren().add(addGameMenu);
                break;
            }

            case 2: {
                M2ProfileMenu profileMenu = new M2ProfileMenu(this, modelManager, controller);

                HBox.setHgrow(profileMenu, Priority.ALWAYS);
                middlebox.getChildren().add(profileMenu);
                break;
            }
        }
    }

    // Called by the profile menu when the user picks a collector
    public void switchCollector(Collector collector) {
        controller = new GameController(modelManager, collector);
        updateMenu(0);
    }

    // Opens the detail screen for the card that was clicked.
    private void showCardInspection(GameCard gameCard) {
        String username = controller != null && controller.getCurrentCollector() != null
                ? controller.getCurrentCollector().getUsername()
                : "Unknown";

        middlebox.getChildren().clear();
        M0CardInspection inspection = new M0CardInspection(
                gameCard,
                username,
                () -> updateMenu(0),
                () -> deleteGame(gameCard),
                () -> showEditGame(gameCard));

        HBox.setHgrow(inspection, Priority.ALWAYS);
        middlebox.getChildren().add(inspection);
    }
    // OPEN EDIT GAME MENU

    private void showEditGame(GameCard gameCard) {
        StackPane root = (StackPane) scene.getRoot();

        M1AddGameMenu editMenu = new M1AddGameMenu(
                controller, this, gameCard);

        root.getChildren().add(editMenu);
    }

    // DELETE GAME AND RETURN TO THE LIBRARY

    private void deleteGame(GameCard gameCard) {
        try {
            if (controller.deleteGame(gameCard)) {
                updateMenu(0);
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);

                alert.setContentText("Game not found in this profile.");

                alert.showAndWait();
            }
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setContentText("Could not save changes: " + e.getMessage());

            alert.showAndWait();
        }
    }

    // Called by the side menu's export button
    public void exportToJson() {
        JsonExporter.export(controller, scene.getWindow());
    }
}