package gui;

import gamecollection.controller.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import gamecollection.GameCard;

import java.io.IOException;

public class M1AddGameMenu extends BorderPane {
    private final TextField title = new TextField();
    private final DatePicker releaseDate = new DatePicker();
    private final TextField genre = new TextField();
    private final TextField console = new TextField();
    private final ComboBox<String> copyType = new ComboBox<>();
    private final DatePicker playedDate = new DatePicker();
    private final TextField rating = new TextField();
    private final TextArea review = new TextArea();
    private final TextArea notes = new TextArea();

    // CONSTRUCTOR FOR ADDING GAME

    public M1AddGameMenu(GameController controller, UiCode uiCode) {
        this(controller, uiCode, null);
    }

    // CONSTRUCTOR FOR EDITING GAME

    public M1AddGameMenu(GameController controller, UiCode uiCode,
            GameCard gameCard) {
        setBackground(new javafx.scene.layout.Background(
                new BackgroundFill(Color.WHITE,
                        CornerRadii.EMPTY, Insets.EMPTY)));

        setPadding(new Insets(30));

        // NAVIGATION

        Label heading = createLabel("+ ADD", 32);

        Button back = new Button("< Library");
        back.setOnAction(e -> uiCode.updateMenu(0));

        String username = controller != null &&
                controller.getCurrentCollector() != null
                        ? controller.getCurrentCollector().getUsername()
                        : "Guest";

        Label profile = createLabel("Profile: " + username, 22);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox navigation = new HBox(
                20, heading, back, spacer, profile);

        navigation.setAlignment(Pos.CENTER_LEFT);

        setTop(navigation);

        // PICTURE

        SketchGameView.Paper picture = new SketchGameView.Paper();

        picture.setPrefSize(180, 160);

        picture.getChildren().add(
                createLabel("PICTURE", 24));

        // GAME TITLE

        title.setPromptText("Game title");
        title.setFont(Font.font("Segoe Print", 30));

        SketchGameView.Paper titleBox = new SketchGameView.Paper();

        titleBox.getChildren().add(title);

        HBox.setHgrow(titleBox, Priority.ALWAYS);

        HBox header = new HBox(20, picture, titleBox);

        // GAME INFORMATION

        genre.setPromptText("Genre");
        console.setPromptText("PC, PS5, Xbox...");
        rating.setPromptText("0 - 10");

        copyType.getItems().addAll(
                "Digital", "Physical");

        review.setWrapText(true);
        review.setPrefRowCount(2);

        GridPane fields = new GridPane();

        fields.setHgap(20);
        fields.setVgap(12);

        fields.add(createLabel("Release date", 22), 0, 0);
        fields.add(releaseDate, 1, 0);

        fields.add(createLabel("Genre", 22), 0, 1);
        fields.add(genre, 1, 1);

        fields.add(createLabel("Console", 22), 0, 2);
        fields.add(console, 1, 2);

        fields.add(createLabel("Copy type", 22), 0, 3);
        fields.add(copyType, 1, 3);

        fields.add(createLabel("Played date", 22), 0, 4);
        fields.add(playedDate, 1, 4);

        fields.add(createLabel("Rating", 22), 0, 5);
        fields.add(rating, 1, 5);

        fields.add(createLabel("Review", 22), 0, 6);
        fields.add(review, 1, 6);

        SketchGameView.Paper details = new SketchGameView.Paper();

        details.getChildren().add(fields);

        HBox.setHgrow(details, Priority.ALWAYS);

        // NOTES

        notes.setPromptText("Write your notes...");
        notes.setWrapText(true);
        notes.setPrefRowCount(8);

        VBox notesContent = new VBox(
                15, createLabel("Notes", 28), notes);

        SketchGameView.Paper notesBox = new SketchGameView.Paper();

        notesBox.getChildren().add(notesContent);

        notesBox.setPrefWidth(280);
        notesBox.setMaxHeight(350);
        notesBox.setRotate(-4);

        HBox body = new HBox(30, details, notesBox);

        // SAVE BUTTON

        Button save = new Button("SAVE GAME");

        save.setFont(Font.font("Segoe Print", 24));
        save.setCursor(javafx.scene.Cursor.HAND);

        // CHECKING IF WE ARE ADDING OR EDITING A GAME

        if (gameCard == null) {
            // ADDING NEW GAME

            save.setOnAction(e -> saveGame(controller, uiCode));
        } else {
            // EDITING EXISTING GAME

            heading.setText("EDIT GAME");

            save.setText("SAVE CHANGES");

            // TEMPORARILY DISABLE SAVING

            save.setOnAction(e -> editGame(controller, uiCode, gameCard));

            // LOADING GAME INFORMATION

            title.setText(gameCard.getGame().getTitle());

            releaseDate.setValue(gameCard.getGame().getReleaseDate());

            genre.setText(gameCard.getGame().getGenre());

            playedDate.setValue(gameCard.getPlayedDate());

            review.setText(gameCard.getReview());

            notes.setText(gameCard.getNotes());

            // CHECKING IF GAME HAS A RATING

            if (gameCard.getRating() != null) {
                rating.setText(gameCard.getRating().toString());
            }

            // GAME COPIES WILL BE MANAGED SEPARATELY

            console.setDisable(true);

            copyType.setDisable(true);
        }

        // MAIN LAYOUT

        VBox content = new VBox(
                25, header, body, save);

        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(25));

        ScrollPane scroll = new ScrollPane(content);

        scroll.setFitToWidth(true);

        setCenter(scroll);
    }

    // CREATE LABEL

    private Label createLabel(String text, int size) {
        Label label = new Label(text);

        label.setFont(Font.font("Segoe Print", size));
        label.setTextFill(Color.BLACK);

        return label;
    }

    // SAVE GAME

    private void saveGame(GameController controller, UiCode uiCode) {
        if (controller == null ||
                controller.getCurrentCollector() == null) {
            showError("No collector selected!");
            return;
        }

        // Check required fields

        if (title.getText().isBlank() ||
                genre.getText().isBlank() ||
                releaseDate.getValue() == null) {
            showError("Enter title, genre and release date!");
            return;
        }

        // Validate rating

        Double gameRating = null;

        if (!rating.getText().isBlank()) {
            try {
                gameRating = Double.parseDouble(
                        rating.getText().trim().replace(',', '.'));

                if (!Double.isFinite(gameRating) ||
                        gameRating < 0 || gameRating > 10) {
                    showError("Rating must be between 0 and 10!");
                    return;
                }
            } catch (NumberFormatException e) {
                showError("Invalid rating!");
                return;
            }
        }

        // Validate copy information

        if (console.getText().isBlank() != (copyType.getValue() == null)) {
            showError("Enter both console and copy type!");
            return;
        }

        // Add game to the library

        boolean success = controller.addGame(
                title.getText(),
                releaseDate.getValue(),
                genre.getText());

        if (!success) {
            showError("Game already exists or data is invalid!");
            return;
        }

        int index = controller.getNumberOfGames() - 1;

        // Set review

        controller.setGameReview(
                index, review.getText());

        // Set notes

        controller.setGameNotes(
                index, notes.getText());

        // Set played date

        if (playedDate.getValue() != null) {
            controller.setGamePlayedDate(
                    index, playedDate.getValue());
        }

        // Set rating

        if (gameRating != null) {
            controller.setGameRating(index, gameRating);
        }

        // Add game copy

        if (!console.getText().isBlank() &&
                copyType.getValue() != null) {
            controller.addGameCopy(
                    index,
                    console.getText().trim(),
                    copyType.getValue());
        }

        // Save collection to binary file

        try {
            controller.save();
        } catch (IOException e) {
            controller.removeGame(index);

            showError("Could not save game: " + e.getMessage());
            return;
        }

        // Successfully saved

        showSuccess("Game successfully added!");

        // Return to the library

        uiCode.updateMenu(0);
    }
    // EDITING EXISTING GAME

    private void editGame(GameController controller, UiCode uiCode,
            GameCard gameCard) {
        // CHECKING REQUIRED FIELDS

        if (title.getText().isBlank() || genre.getText().isBlank()
                || releaseDate.getValue() == null) {
            showError("Enter title, genre and release date!");
            return;
        }

        // CHECKING RATING

        Double gameRating = null;

        if (!rating.getText().isBlank()) {
            try {
                gameRating = Double.parseDouble(
                        rating.getText().trim().replace(',', '.'));

                if (!Double.isFinite(gameRating)
                        || gameRating < 0 || gameRating > 10) {
                    showError("Rating must be between 0 and 10!");
                    return;
                }
            } catch (NumberFormatException e) {
                showError("Invalid rating!");
                return;
            }
        }

        // SEARCHING FOR THE SELECTED GAME

        for (int i = 0; i < controller.getNumberOfGames(); i++) {
            if (controller.getGameCard(i) == gameCard) {
                // EDITING GAME INFORMATION

                boolean success = controller.editGame(
                        i,
                        title.getText(),
                        releaseDate.getValue(),
                        genre.getText());

                if (!success) {
                    showError("Game already exists or data is invalid!");
                    return;
                }

                // EDITING REVIEW, NOTES AND PLAYED DATE

                controller.setGameReview(i, review.getText());

                controller.setGameNotes(i, notes.getText());

                controller.setGamePlayedDate(i, playedDate.getValue());

                // EDITING RATING

                if (gameRating != null) {
                    controller.setGameRating(i, gameRating);
                }

                // SAVING CHANGES

                try {
                    controller.save();

                    showSuccess("Game successfully edited!");

                    uiCode.updateMenu(0);
                } catch (IOException e) {
                    showError("Could not save changes!");
                }

                return;
            }
        }

        showError("Game not found!");
    }

    // ERROR MESSAGE

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    // SUCCESS MESSAGE

    private void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}