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
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.ChoiceDialog;
import java.util.Optional;
import gamecollection.GameCopy;
import java.util.ArrayList;

import java.io.IOException;

public class UiCode extends Application {
    private static final String DATA_FILE = "gamesinfo.dat";
    private static final String DEFAULT_COLLECTOR = "Artur";

    private Scene scene;
    private HBox middlebox = new HBox();
    private GameModelManager modelManager;
    private GameController controller;

    public void start(Stage window) {
        SideMenu side_menu = new SideMenu(this);

        initializeData();

        // Start on the profile selection screen
        updateMenu(2);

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

                HBox.setHgrow(addGameMenu, Priority.ALWAYS);

                middlebox.getChildren().add(addGameMenu);
                break;
            }

            case 2: {
                M2ProfileMenu profileMenu = new M2ProfileMenu(this, modelManager, controller);

                HBox.setHgrow(profileMenu, Priority.ALWAYS);
                middlebox.getChildren().add(profileMenu);
                break;
            }

            case 3: {
                M3JsonMenu jsonMenu = new M3JsonMenu(this);

                HBox.setHgrow(jsonMenu, Priority.ALWAYS);
                middlebox.getChildren().add(jsonMenu);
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
                () -> showEditGame(gameCard),
                () -> addCopy(gameCard),
                () -> removeCopy(gameCard));

        HBox.setHgrow(inspection, Priority.ALWAYS);
        middlebox.getChildren().add(inspection);
    }
    // OPEN EDIT GAME MENU

    private void showEditGame(GameCard gameCard) {
        M1AddGameMenu editMenu = new M1AddGameMenu(
                controller, this, gameCard);

        middlebox.getChildren().clear();

        HBox.setHgrow(editMenu, Priority.ALWAYS);

        middlebox.getChildren().add(editMenu);
    }

    // ADDING NEW GAME COPY

    private void addCopy(GameCard gameCard) {
        // ENTER CONSOLE

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Add Copy");
        dialog.setHeaderText("Add copy to " + gameCard.getGame().getTitle());
        dialog.setContentText("Enter console:");

        Optional<String> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        String console = result.get().trim();

        // CHECKING IF CONSOLE IS EMPTY

        if (console.isBlank()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setContentText("Enter console!");

            alert.showAndWait();

            return;
        }

        // SELECT COPY TYPE

        ChoiceDialog<String> copyDialog = new ChoiceDialog<>(
                "Digital", "Digital", "Physical");

        copyDialog.setTitle("Copy Type");
        copyDialog.setHeaderText("Select copy type");
        copyDialog.setContentText("Copy type:");

        Optional<String> copyResult = copyDialog.showAndWait();

        if (copyResult.isEmpty()) {
            return;
        }

        String copyType = copyResult.get();

        // SEARCHING FOR THE SELECTED GAME

        for (int i = 0; i < controller.getNumberOfGames(); i++) {
            if (controller.getGameCard(i) == gameCard) {
                int oldNumberOfCopies = gameCard.getNumberOfCopies();

                controller.addGameCopy(i, console, copyType);

                // CHECKING FOR DUPLICATE COPY

                if (oldNumberOfCopies == gameCard.getNumberOfCopies()) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);

                    alert.setContentText("This copy already exists!");

                    alert.showAndWait();

                    return;
                }

                // SAVING NEW COPY

                try {
                    controller.save();

                    showCardInspection(gameCard);
                } catch (IOException e) {
                    controller.removeGameCopy(i, oldNumberOfCopies);

                    Alert alert = new Alert(Alert.AlertType.ERROR);

                    alert.setContentText("Could not save copy!");

                    alert.showAndWait();
                }

                return;
            }
        }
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

    // REMOVING GAME COPY

    private void removeCopy(GameCard gameCard) {
        if (gameCard.getNumberOfCopies() == 0) {
            return;
        }

        // CREATING LIST OF COPIES

        ArrayList<String> copies = new ArrayList<>();

        for (int i = 0; i < gameCard.getNumberOfCopies(); i++) {
            GameCopy copy = gameCard.getCopy(i);

            String copyName = copy.getConsole() + " - "
                    + copy.getCopyType();

            copies.add(copyName);
        }

        // SELECTING COPY TO REMOVE

        ChoiceDialog<String> dialog = new ChoiceDialog<>(
                copies.get(0), copies);

        dialog.setTitle("Remove Copy");

        dialog.setHeaderText("Remove copy from "
                + gameCard.getGame().getTitle());

        dialog.setContentText("Select copy:");

        Optional<String> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        // GETTING SELECTED COPY INDEX

        int copyIndex = copies.indexOf(result.get());

        if (copyIndex == -1) {
            return;
        }

        // SEARCHING FOR THE GAME

        for (int i = 0; i < controller.getNumberOfGames(); i++) {
            if (controller.getGameCard(i) == gameCard) {
                GameCopy removedCopy = gameCard.getCopy(copyIndex);

                controller.removeGameCopy(i, copyIndex);

                // SAVING CHANGES

                try {
                    controller.save();

                    showCardInspection(gameCard);
                } catch (IOException e) {
                    gameCard.addCopy(removedCopy);

                    Alert alert = new Alert(Alert.AlertType.ERROR);

                    alert.setContentText("Could not remove copy!");

                    alert.showAndWait();
                }

                return;
            }
        }
    }

    // Called by the side menu's export button
    public void exportToJson() {
        JsonExporter.export(modelManager, scene.getWindow());
    }

    // Called by the JSON menu's website button
    public void openWebsite(String url) {
        getHostServices().showDocument(url);
    }
}