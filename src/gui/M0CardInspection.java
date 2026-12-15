package gui;

import gamecollection.GameCard;
import gamecollection.GameCopy;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.scene.control.Alert; // dialog window
import javafx.scene.control.ButtonType; // Types of buttons in window
import javafx.scene.layout.Region;

import java.time.LocalDate;

public class M0CardInspection extends StackPane {
    private static final String BOX_ART = "file:src/images/application/missing.png";

    private static final String PANEL_STYLE = "-fx-background-color: #f7f7f7;" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #c9c9c9;" +
            "-fx-border-radius: 16;" +
            "-fx-border-width: 1;";

    private static final String HEADING_STYLE = "-fx-text-fill: #1a1a1a;" +
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;";

    private static final String FIELD_STYLE = "-fx-text-fill: #5a5a5a;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;";

    private static final String VALUE_STYLE = "-fx-text-fill: #202020;" +
            "-fx-font-size: 16px;";

    public M0CardInspection(GameCard gameCard, String username,
            Runnable onBack, Runnable onDelete, Runnable onEdit,
            Runnable onAddCopy, Runnable onRemoveCopy) {
        setPadding(new Insets(30, 100, 30, 100));

        VBox content = new VBox(20);
        content.setMaxWidth(Double.MAX_VALUE);
        content.setMaxHeight(Double.MAX_VALUE);

        Button backButton = new Button("<  Back");
        backButton.setStyle(
                "-fx-background-color: #2b2b2b;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 8 18 8 18;" +
                        "-fx-cursor: hand;");
        backButton.setOnAction(e -> {
            if (onBack != null) {
                onBack.run();
            }
        });

        ImageView boxArt = new ImageView(loadBoxArt(gameCard));
        boxArt.setPreserveRatio(true);

        StackPane picturePanel = new StackPane(boxArt);
        picturePanel.setMinWidth(0);
        picturePanel.setPrefWidth(320);
        picturePanel.setMaxWidth(Double.MAX_VALUE);
        picturePanel.setMinHeight(0);
        picturePanel.setPrefHeight(320);
        picturePanel.setPadding(new Insets(2));

        // Keep the picture square and let it scale with its grid column.
        boxArt.fitWidthProperty().bind(picturePanel.widthProperty().subtract(4));
        boxArt.fitHeightProperty().bind(picturePanel.heightProperty().subtract(4));
        picturePanel.widthProperty().addListener((obs, oldWidth, newWidth) -> {
            if (newWidth.doubleValue() > 0) {
                picturePanel.setPrefHeight(newWidth.doubleValue());
            }
        });

        Label title = new Label(titleText(gameCard));
        title.setWrapText(true);
        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);
        title.setTextAlignment(TextAlignment.CENTER);
        title.setStyle(
                "-fx-text-fill: #1a1a1a;" +
                        "-fx-font-size: 40px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-color: #f7f7f7;" +
                        "-fx-background-radius: 14;" +
                        "-fx-padding: 10 20 10 20;");

        Label profile = new Label("Profile\n" + orDefault(username, "Unknown"));
        profile.setTextAlignment(TextAlignment.CENTER);
        profile.setAlignment(Pos.CENTER);
        profile.setStyle(
                "-fx-text-fill: #1a1a1a;" +
                        "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-color: #f7f7f7;" +
                        "-fx-background-radius: 14;" +
                        "-fx-padding: 10 20 10 20;");

        GridPane topRow = new GridPane();
        topRow.setHgap(18);
        topRow.setAlignment(Pos.CENTER);
        topRow.setMaxWidth(Double.MAX_VALUE);

        ColumnConstraints backColumn = new ColumnConstraints();
        backColumn.setPercentWidth(20);
        ColumnConstraints pictureColumn = new ColumnConstraints();
        pictureColumn.setPercentWidth(20);
        ColumnConstraints titleColumn = new ColumnConstraints();
        titleColumn.setPercentWidth(40);
        ColumnConstraints profileColumn = new ColumnConstraints();
        profileColumn.setPercentWidth(20);
        topRow.getColumnConstraints().addAll(
                backColumn, pictureColumn, titleColumn, profileColumn);

        topRow.add(backButton, 0, 0);
        topRow.add(picturePanel, 1, 0);
        topRow.add(title, 2, 0);
        topRow.add(profile, 3, 0);

        GridPane.setHalignment(backButton, HPos.CENTER);
        GridPane.setValignment(backButton, VPos.CENTER);
        GridPane.setFillWidth(backButton, false);
        GridPane.setHalignment(picturePanel, HPos.CENTER);
        GridPane.setValignment(picturePanel, VPos.CENTER);
        GridPane.setFillWidth(picturePanel, true);
        GridPane.setFillHeight(picturePanel, false);
        GridPane.setHalignment(title, HPos.CENTER);
        GridPane.setValignment(title, VPos.CENTER);
        GridPane.setFillWidth(title, true);
        GridPane.setHalignment(profile, HPos.CENTER);
        GridPane.setValignment(profile, VPos.CENTER);
        GridPane.setFillWidth(profile, false);

        VBox infoBox = buildInfoBox(gameCard, onDelete, onEdit, onAddCopy, onRemoveCopy);
        HBox.setHgrow(infoBox, Priority.ALWAYS);

        VBox notesBox = buildNotesBox(gameCard);

        HBox detailsRow = new HBox(20, infoBox, notesBox);
        detailsRow.setAlignment(Pos.TOP_LEFT);
        VBox.setVgrow(detailsRow, Priority.ALWAYS);

        content.getChildren().addAll(topRow, detailsRow);
        getChildren().add(content);
    }

    private static Image loadBoxArt(GameCard gameCard) {
        String path = gameCard != null ? gameCard.getImagePath() : null;

        if (path != null && !path.isBlank()) {
            try {
                Image image = new Image(path);
                if (!image.isError()) {
                    return image;
                }
            } catch (IllegalArgumentException ignored) {
            }
        }

        return new Image(BOX_ART);
    }

    private VBox buildInfoBox(GameCard gameCard, Runnable onDelete,
            Runnable onEdit, Runnable onAddCopy, Runnable onRemoveCopy) {
        Label heading = new Label("Details");
        heading.setStyle(HEADING_STYLE);

        VBox infoBox = new VBox(12);
        infoBox.setPadding(new Insets(22));
        infoBox.setFillWidth(true);
        infoBox.setStyle(PANEL_STYLE);

        infoBox.getChildren().addAll(
                heading,
                createInfoRow("Release date", releaseDateText(gameCard)),
                createInfoRow("Genres", genreText(gameCard)),
                createInfoRow("Copies", copiesText(gameCard)),
                createInfoRow("Played date", playedDateText(gameCard)),
                createInfoRow("Rating", ratingText(gameCard)),
                createInfoBlock("Review", reviewText(gameCard)));

        // DELETE GAME BUTTON

        Button deleteButton = new Button("Delete Game");

        deleteButton.setStyle(
                "-fx-background-color: #c0392b;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10 20;");

        deleteButton.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

            alert.setTitle("Delete Game");
            alert.setHeaderText("Delete " + gameCard.getGame().getTitle() + "?");
            alert.setContentText("This action cannot be undone.");

            alert.getButtonTypes().setAll(ButtonType.YES, ButtonType.NO);

            ButtonType result = alert.showAndWait().orElse(ButtonType.NO);

            if (result == ButtonType.YES) {
                onDelete.run();
            }
        });

        // BUTTON POSITION

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        // EDIT GAME BUTTON

        Button editButton = new Button("Edit Game");

        editButton.setStyle(
                "-fx-background-color: #2563a6;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10 20;");

        editButton.setCursor(javafx.scene.Cursor.HAND);

        editButton.setOnAction(e -> onEdit.run());

        // REMOVE COPY BUTTON

        Button removeCopyButton = new Button("Remove Copy");

        removeCopyButton.setStyle(
                "-fx-background-color: #d97706;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10 20;");

        removeCopyButton.setCursor(javafx.scene.Cursor.HAND);

        removeCopyButton.setOnAction(e -> onRemoveCopy.run());

        // DISABLE BUTTON IF GAME HAS NO COPIES

        if (gameCard.getNumberOfCopies() == 0) {
            removeCopyButton.setDisable(true);
        }

        // ADDING BUTTONS

        // ADD COPY BUTTON

        Button addCopyButton = new Button("Add Copy");

        addCopyButton.setStyle(
                "-fx-background-color: #27864a;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10 20;");

        addCopyButton.setCursor(javafx.scene.Cursor.HAND);

        addCopyButton.setOnAction(e -> onAddCopy.run());

        // ADDING BUTTONS

        buttonBox.getChildren().addAll(
                editButton,
                addCopyButton,
                removeCopyButton,
                deleteButton);
        infoBox.getChildren().addAll(spacer, buttonBox);

        deleteButton.setCursor(javafx.scene.Cursor.HAND);
        return infoBox;
    }

    private VBox buildNotesBox(GameCard gameCard) {
        Label heading = new Label("Notes");
        heading.setStyle(HEADING_STYLE);

        Label notes = new Label(notesText(gameCard));
        notes.setWrapText(true);
        notes.setMaxWidth(250);
        notes.setStyle(VALUE_STYLE);

        VBox notesBox = new VBox(12, heading, notes);
        notesBox.setPadding(new Insets(22));
        notesBox.setPrefWidth(300);
        notesBox.setMinWidth(300);
        notesBox.setMaxWidth(300);
        notesBox.setStyle(PANEL_STYLE);

        return notesBox;
    }

    private HBox createInfoRow(String field, String value) {
        Label name = new Label(field);
        name.setStyle(FIELD_STYLE);
        name.setPrefWidth(130);
        name.setMinWidth(130);

        Label text = new Label(value);
        text.setStyle(VALUE_STYLE);
        text.setWrapText(true);
        text.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(text, Priority.ALWAYS);

        HBox row = new HBox(15, name, text);
        row.setAlignment(Pos.TOP_LEFT);
        row.setMaxWidth(Double.MAX_VALUE);
        return row;
    }

    private VBox createInfoBlock(String field, String value) {
        Label name = new Label(field);
        name.setStyle(FIELD_STYLE);

        Label text = new Label(value);
        text.setStyle(VALUE_STYLE);
        text.setWrapText(true);
        text.setMaxWidth(600);

        VBox block = new VBox(6, name, text);
        return block;
    }

    private static String titleText(GameCard gameCard) {
        if (gameCard == null || gameCard.getGame() == null) {
            return "Unknown game";
        }
        return orDefault(gameCard.getGame().getTitle(), "Unknown game");
    }

    private static String releaseDateText(GameCard gameCard) {
        if (gameCard == null || gameCard.getGame() == null) {
            return "Unknown release date";
        }

        LocalDate date = gameCard.getGame().getReleaseDate();
        return date != null ? date.toString() : "Unknown release date";
    }

    private static String genreText(GameCard gameCard) {
        if (gameCard == null || gameCard.getGame() == null) {
            return "Unknown genre";
        }
        return orDefault(gameCard.getGame().getGenre(), "Unknown genre");
    }

    private static String copiesText(GameCard gameCard) {
        if (gameCard == null || gameCard.getNumberOfCopies() == 0) {
            return "No copies";
        }

        StringBuilder text = new StringBuilder();
        for (int i = 0; i < gameCard.getNumberOfCopies(); i++) {
            GameCopy copy = gameCard.getCopy(i);
            if (copy == null) {
                continue;
            }

            if (text.length() > 0) {
                text.append(", ");
            }
            text.append(orDefault(copy.getConsole(), "?"));
            text.append(" - ");
            text.append(orDefault(copy.getCopyType(), "?"));
        }

        return text.length() == 0 ? "No copies" : text.toString();
    }

    private static String playedDateText(GameCard gameCard) {
        LocalDate date = gameCard != null ? gameCard.getPlayedDate() : null;
        return date != null ? date.toString() : "Never played";
    }

    private static String ratingText(GameCard gameCard) {
        if (gameCard == null || gameCard.getRating() == null) {
            return "No rating";
        }
        return String.valueOf(gameCard.getRating());
    }

    private static String reviewText(GameCard gameCard) {
        return orDefault(gameCard != null ? gameCard.getReview() : null, "No review");
    }

    private static String notesText(GameCard gameCard) {
        return orDefault(gameCard != null ? gameCard.getNotes() : null, "No notes");
    }

    private static String orDefault(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }

}
