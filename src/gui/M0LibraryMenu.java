package gui;

import gamecollection.GameCard;
import gamecollection.controller.GameController;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import java.util.ArrayList;

import java.util.function.Consumer;

public class M0LibraryMenu extends VBox {
    public M0LibraryMenu(GameController controller, Consumer<GameCard> onCardSelected) {
        // SEARCH FIELD

        TextField searchField = new TextField();

        searchField.setPromptText("Search game...");

        searchField.setPrefWidth(300);

        searchField.setPrefHeight(45);

        searchField.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10;");

        // TOP MENU FOR SEARCHING, SORTING AND FILTERING

        HBox topMenu = new HBox(15);

        topMenu.setPadding(new Insets(25, 25, 0, 150));

        topMenu.getChildren().add(searchField);

        // LIST OF GAME CARDS

        ArrayList<M0GameCard> gameCards = new ArrayList<>();

        FlowPane flowPaneforcards = new FlowPane(50, 50);
        flowPaneforcards.setHgap(33);
        flowPaneforcards.setVgap(10);
        flowPaneforcards.setPadding(new Insets(25, 25, 25, 150));

        if (controller == null || controller.getNumberOfGames() == 0) {
            Label emptyLabel = new Label("No games found");
            emptyLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");
            flowPaneforcards.getChildren().add(emptyLabel);
        } else {
            for (int i = 0; i < controller.getNumberOfGames(); i++) {
                GameCard model = controller.getGameCard(i);

                M0GameCard card = new M0GameCard(
                        model,
                        "file:src/images/missing.png");

                if (onCardSelected != null) {
                    card.setOnMouseClicked(event -> {
                        if (event.getButton() == MouseButton.PRIMARY) {
                            onCardSelected.accept(model);
                        }
                    });
                }

                gameCards.add(card);
                flowPaneforcards.getChildren().add(card);
            }
        }

        // MESSAGE IF NO GAMES MATCH THE SEARCH

        Label noResults = new Label("No games found");

        noResults.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;");

        noResults.setVisible(false);
        noResults.setManaged(false);

        flowPaneforcards.getChildren().add(noResults);

        // SEARCHING GAMES BY TITLE

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            String searchText = newValue.trim().toLowerCase();

            int foundGames = 0;

            for (int i = 0; i < gameCards.size(); i++) {
                GameCard gameCard = controller.getGameCard(i);

                String title = gameCard.getGame().getTitle().toLowerCase();

                // CHECKING IF GAME TITLE CONTAINS SEARCH TEXT

                if (title.contains(searchText)) {
                    gameCards.get(i).setVisible(true);
                    gameCards.get(i).setManaged(true);

                    foundGames++;
                } else {
                    gameCards.get(i).setVisible(false);
                    gameCards.get(i).setManaged(false);
                }
            }

            // SHOW MESSAGE IF NO GAMES WERE FOUND

            if (foundGames == 0 && gameCards.size() > 0) {
                noResults.setVisible(true);
                noResults.setManaged(true);
            } else {
                noResults.setVisible(false);
                noResults.setManaged(false);
            }
        });
        ScrollPane scrollPane = new ScrollPane(flowPaneforcards);
        scrollPane.setFitToWidth(true);
        // these 2 make so only vertial scrollbar appears
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background: transparent;" + "-fx-background-color: transparent;");

        // ADDING TOP MENU AND GAME LIBRARY

        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        this.getChildren().addAll(topMenu, scrollPane);
    }
}