package gui;

import gamecollection.GameCard;
import gamecollection.controller.GameController;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import java.util.function.Consumer;

public class M0LibraryMenu extends VBox {

    public M0LibraryMenu(GameController controller, Consumer<GameCard> onCardSelected) {

        // SEARCH FIELD

        TextField searchField = new TextField();

        searchField.setPromptText("Search game...");

        searchField.setPrefWidth(260);

        searchField.setPrefHeight(45);

        searchField.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10;");

        // TOP MENU FOR SEARCHING, SORTING AND FILTERING

        HBox topMenu = new HBox(15);

        topMenu.setPadding(new Insets(25, 25, 0, 150));

        String menuStyle = "-fx-font-size: 16px;" +
                "-fx-background-radius: 10;";

        // SORTING MENU

        ComboBox<String> sortBox = new ComboBox<>();

        sortBox.setPromptText("Sort by");

        sortBox.getItems().addAll(
                "Title",
                "Release Date",
                "Genre");

        sortBox.getSelectionModel().selectFirst();

        sortBox.setPrefSize(170, 45);

        sortBox.setStyle(menuStyle);

        // FILTERING BY GENRE

        ComboBox<String> genreBox = new ComboBox<>();

        genreBox.getItems().add("All genres");

        genreBox.getSelectionModel().selectFirst();

        genreBox.setPrefSize(165, 45);

        genreBox.setStyle(menuStyle);

        // FILTERING BY CONSOLE

        ComboBox<String> consoleBox = new ComboBox<>();

        consoleBox.getItems().add("All consoles");

        consoleBox.getSelectionModel().selectFirst();

        consoleBox.setPrefSize(165, 45);

        consoleBox.setStyle(menuStyle);

        // TOP 10 GAMES BUTTON

        ToggleButton top10Button = new ToggleButton("Top 10");

        top10Button.setPrefSize(95, 45);

        top10Button.setStyle(menuStyle);

        // RESET BUTTON

        Button resetButton = new Button("Reset");

        resetButton.setPrefSize(90, 45);

        resetButton.setStyle(menuStyle);

        // ADDING ELEMENTS TO TOP MENU

        topMenu.getChildren().addAll(
                searchField,
                sortBox,
                genreBox,
                consoleBox,
                top10Button,
                resetButton);

        // LIST OF GAME CARDS

        ArrayList<M0GameCard> gameCards = new ArrayList<>();

        FlowPane flowPaneforcards = new FlowPane(50, 50);

        flowPaneforcards.setHgap(33);
        flowPaneforcards.setVgap(10);
        flowPaneforcards.setPadding(new Insets(25, 25, 25, 150));

        // LOADING GAMES WHEN OPENING LIBRARY

        if (controller != null) {

            // Default sorting: by title
            controller.sortByTitle();

            for (int i = 0; i < controller.getNumberOfGames(); i++) {

                GameCard model = controller.getGameCard(i);

                // GETTING ALL GENRES

                addOption(genreBox, model.getGame().getGenre());

                // GETTING ALL CONSOLES

                for (int j = 0; j < model.getNumberOfCopies(); j++) {

                    addOption(consoleBox, model.getCopy(j).getConsole());
                }
            }
        }

        // MESSAGE IF NO GAMES MATCH THE SEARCH

        Label noResults = new Label("No games found");

        noResults.setStyle(
                "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;");

        // SCROLL PANE

        ScrollPane scrollPane = new ScrollPane(flowPaneforcards);

        scrollPane.setFitToWidth(true);

        // these 2 make so only vertial scrollbar appears

        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        scrollPane.setStyle(
                "-fx-background: transparent;" +
                        "-fx-background-color: transparent;");

        // SEARCHING AND FILTERING GAMES

        Runnable filterGames = () -> {

            String searchText = searchField.getText().trim().toLowerCase();

            int foundGames = 0;

            for (int i = 0; i < gameCards.size(); i++) {

                M0GameCard card = gameCards.get(i);

                GameCard gameCard = card.getGameCard();

                String title = gameCard.getGame().getTitle().toLowerCase();

                String genre = gameCard.getGame().getGenre();

                // CHECKING IF GAME TITLE CONTAINS SEARCH TEXT

                boolean matchesTitle = title.contains(searchText);

                // CHECKING SELECTED GENRE

                boolean matchesGenre = genreBox.getSelectionModel().getSelectedIndex() == 0
                        || genre.equalsIgnoreCase(genreBox.getValue());

                // CHECKING SELECTED CONSOLE

                boolean matchesConsole = consoleBox.getSelectionModel().getSelectedIndex() == 0
                        || gameCard.hasConsole(consoleBox.getValue());

                // SHOWING GAMES THAT MATCH ALL FILTERS

                if (matchesTitle && matchesGenre && matchesConsole) {

                    card.setVisible(true);
                    card.setManaged(true);

                    foundGames++;

                } else {

                    card.setVisible(false);
                    card.setManaged(false);
                }
            }

            // SHOW MESSAGE IF NO GAMES WERE FOUND

            noResults.setVisible(foundGames == 0);

            noResults.setManaged(foundGames == 0);

            scrollPane.setVvalue(0);
        };

        // REFRESHING GAME LIBRARY

        Runnable refreshLibrary = () -> {

            flowPaneforcards.getChildren().clear();

            gameCards.clear();

            ArrayList<GameCard> games = new ArrayList<>();

            if (controller != null) {

                // GETTING TOP 10 GAMES

                if (top10Button.isSelected()) {

                    games = controller.getTop10Games();

                } else {

                    // GETTING ALL GAMES

                    for (int i = 0; i < controller.getNumberOfGames(); i++) {

                        games.add(controller.getGameCard(i));
                    }
                }
            }

            // CREATING GAME CARDS

            for (int i = 0; i < games.size(); i++) {

                GameCard model = games.get(i);

                M0GameCard card = new M0GameCard(
                        model,
                        model.getImagePath());

                // OPENING SELECTED GAME CARD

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

            flowPaneforcards.getChildren().add(noResults);

            filterGames.run();
        };

        // SEARCHING GAMES BY TITLE

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {

            filterGames.run();
        });

        // FILTERING BY GENRE

        genreBox.setOnAction(e -> filterGames.run());

        // FILTERING BY CONSOLE

        consoleBox.setOnAction(e -> filterGames.run());

        // SORTING GAMES

        sortBox.setOnAction(e -> {

            if (controller == null || sortBox.getValue() == null) {
                return;
            }

            String selectedSort = sortBox.getValue();

            // SORT BY TITLE

            if (selectedSort.equals("Title")) {

                controller.sortByTitle();
            }

            // SORT BY RELEASE DATE

            else if (selectedSort.equals("Release Date")) {

                controller.sortByReleaseDate();
            }

            // SORT BY GENRE

            else if (selectedSort.equals("Genre")) {

                controller.sortByGenre();
            }

            // REFRESH GAME CARDS

            refreshLibrary.run();
        });

        // SHOWING TOP 10 GAMES BY RATING

        top10Button.setOnAction(e -> {

            sortBox.setDisable(top10Button.isSelected());

            refreshLibrary.run();
        });

        // RESETTING FILTERS

        resetButton.setOnAction(e -> {

            searchField.clear();

            genreBox.getSelectionModel().selectFirst();

            consoleBox.getSelectionModel().selectFirst();

            top10Button.setSelected(false);

            sortBox.setDisable(false);

            sortBox.getSelectionModel().selectFirst();

            if (controller != null) {
                controller.sortByTitle();
            }

            refreshLibrary.run();
        });

        // ADDING TOP MENU AND GAME LIBRARY

        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        this.getChildren().addAll(topMenu, scrollPane);

        // LOADING GAMES

        refreshLibrary.run();
    }

    // ADDING GENRES AND CONSOLES WITHOUT DUPLICATES

    private void addOption(ComboBox<String> box, String value) {

        if (value == null || value.isBlank()) {
            return;
        }

        for (int i = 1; i < box.getItems().size(); i++) {

            if (box.getItems().get(i).equalsIgnoreCase(value)) {
                return;
            }
        }

        box.getItems().add(value);
    }
}