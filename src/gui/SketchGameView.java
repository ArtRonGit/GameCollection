package gui;

import gamecollection.GameCard;
import gamecollection.GameCopy;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.text.Font;

import java.util.function.Consumer;

public class SketchGameView extends BorderPane {
    public SketchGameView(GameCard card, String imagePath,
            String username, Consumer<Integer> navigate) {
        setBackground(new javafx.scene.layout.Background(
                new BackgroundFill(Color.WHITE,
                        CornerRadii.EMPTY, Insets.EMPTY)));

        setPadding(new Insets(25));

        // Navigation
        Button add = createButton("+ ADD");
        Button back = createButton("< Library");
        Button profile = createButton("Profile: " + username);

        add.setOnAction(e -> navigate.accept(1));
        back.setOnAction(e -> navigate.accept(-1));
        profile.setOnAction(e -> navigate.accept(3));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox navigation = new HBox(
                20, add, back, spacer, profile);

        setTop(navigation);

        // Game picture
        Paper picture = new Paper();
        picture.setPrefSize(180, 160);

        if (imagePath != null &&
                !imagePath.endsWith("missing.png")) {
            ImageView image = new ImageView(
                    new Image(imagePath));

            image.setFitWidth(150);
            image.setFitHeight(130);
            image.setPreserveRatio(true);

            picture.getChildren().add(image);
        } else {
            picture.getChildren().add(
                    createLabel("PICTURE", 24));
        }

        // Game title
        Paper title = new Paper();

        Label gameTitle = createLabel(
                card.getGame().getTitle().toUpperCase(), 36);

        title.getChildren().add(gameTitle);
        HBox.setHgrow(title, Priority.ALWAYS);

        HBox header = new HBox(20, picture, title);

        // Game information
        VBox information = new VBox(14);

        information.getChildren().addAll(
                createLabel("RELEASE DATE: " +
                        card.getGame().getReleaseDate(), 24),

                createLabel("Genre: " +
                        card.getGame().getGenre(), 22),

                createLabel("Copies: " +
                        copiesText(card), 22),

                createLabel("Played date: " +
                        value(card.getPlayedDate()), 22),

                createLabel("Rating: " +
                        value(card.getRating()), 22),

                createLabel("Review: " +
                        value(card.getReview()), 22));

        Paper details = new Paper();
        details.getChildren().add(information);
        details.setAlignment(Pos.TOP_LEFT);

        HBox.setHgrow(details, Priority.ALWAYS);

        // Notes
        VBox notesContent = new VBox(15,
                createLabel("Notes", 28),
                createLabel(value(card.getNotes()), 20));

        Paper notes = new Paper();

        notes.getChildren().add(notesContent);
        notes.setAlignment(Pos.TOP_LEFT);
        notes.setPrefWidth(280);
        notes.setMaxHeight(300);
        notes.setRotate(-4);

        HBox body = new HBox(25, details, notes);

        VBox content = new VBox(25, header, body);
        content.setPadding(new Insets(30, 20, 20, 100));

        VBox.setVgrow(body, Priority.ALWAYS);

        setCenter(content);
    }

    private Label createLabel(String text, int size) {
        Label label = new Label(text);

        label.setFont(Font.font("Segoe Print", size));
        label.setTextFill(Color.BLACK);
        label.setWrapText(true);

        return label;
    }

    private Button createButton(String text) {
        Button button = new Button(text);

        button.setFont(Font.font("Segoe Print", 22));
        button.setTextFill(Color.BLACK);
        button.setBackground(
                javafx.scene.layout.Background.EMPTY);

        button.setCursor(javafx.scene.Cursor.HAND);

        return button;
    }

    private String value(Object object) {
        if (object == null ||
                object.toString().isBlank()) {
            return "—";
        }

        return object.toString();
    }

    private String copiesText(GameCard card) {
        StringBuilder text = new StringBuilder();

        for (int i = 0; i < card.getNumberOfCopies(); i++) {
            GameCopy copy = card.getCopy(i);

            if (copy == null)
                continue;

            if (text.length() > 0)
                text.append(", ");

            text.append(copy.getConsole())
                    .append(" - ")
                    .append(copy.getCopyType());
        }

        return text.length() == 0
                ? "No copies"
                : text.toString();
    }

    // Hand-drawn paper frame
    static class Paper extends StackPane {
        private final Path frame = new Path();

        public Paper() {
            setPadding(new Insets(25));

            frame.setFill(Color.WHITE);
            frame.setStroke(Color.BLACK);
            frame.setStrokeWidth(3);
            frame.setStrokeLineJoin(StrokeLineJoin.ROUND);

            frame.setManaged(false);
            frame.setMouseTransparent(true);

            getChildren().add(frame);
        }

        @Override
        protected void layoutChildren() {
            super.layoutChildren();

            double w = getWidth();
            double h = getHeight();

            frame.getElements().setAll(
                    new MoveTo(6, 8),
                    new QuadCurveTo(w / 2, 0, w - 8, 6),
                    new QuadCurveTo(w, h / 2, w - 6, h - 8),
                    new QuadCurveTo(w / 2, h, 8, h - 6),
                    new QuadCurveTo(0, h / 2, 6, 8),
                    new ClosePath());
        }
    }
}