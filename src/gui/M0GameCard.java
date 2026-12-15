package gui;

import gamecollection.GameCard;
import gamecollection.GameCopy;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.time.LocalDate;

public class M0GameCard extends StackPane
{
    private static final double CARD_WIDTH = 400;
    private static final double CARD_HEIGHT = 700;

    // The transparent opening in gamecardouter.png is 320x320 at (40, 40)
    private static final double BOX_ART_SIZE = 320;
    private static final double BOX_ART_X = 40;
    private static final double BOX_ART_Y = 40;

    private static final String DEFAULT_OUTER_CARD = "file:src/images/application/gamecardouter.png";
    private static final String DEFAULT_BOX_ART = "file:src/images/application/missing.png";

    private final GameCard gameCard;

    private final ImageView boxArtView = new ImageView();
    private final ImageView outerCardView = new ImageView();

    private final Label gametxt = new Label();
    private final Label ratingtxt = new Label();
    private final Label genretxt = new Label();
    private final Label releasedatetxt = new Label();
    private final Label copiestxt = new Label();

    public M0GameCard(GameCard gameCard, String boxArtPath)
    {
        this(gameCard, boxArtPath, DEFAULT_OUTER_CARD);
    }

    public M0GameCard(GameCard gameCard, String boxArtPath, String outerCardPath)
    {
        this.gameCard = gameCard;

        setMinSize(CARD_WIDTH, CARD_HEIGHT);
        setPrefSize(CARD_WIDTH, CARD_HEIGHT);
        setMaxSize(CARD_WIDTH, CARD_HEIGHT);
        setCursor(Cursor.HAND);

        // Hover scaling, like CustomImageScalingButton
        hoverProperty().addListener((obs, wasHovered, isHovered) ->
        {
            double scale = isHovered ? 1.03 : 1.0;
            setScaleX(scale);
            setScaleY(scale);
        });

        // Game box art, visible through the transparent window of the outer card
        boxArtView.setImage(loadImage(boxArtPath, DEFAULT_BOX_ART));
        boxArtView.setFitWidth(BOX_ART_SIZE);
        boxArtView.setFitHeight(BOX_ART_SIZE);
        boxArtView.setPreserveRatio(true);
        boxArtView.setMouseTransparent(true);

        StackPane boxArtPane = new StackPane(boxArtView);
        boxArtPane.setMinSize(BOX_ART_SIZE, BOX_ART_SIZE);
        boxArtPane.setPrefSize(BOX_ART_SIZE, BOX_ART_SIZE);
        boxArtPane.setMaxSize(BOX_ART_SIZE, BOX_ART_SIZE);
        boxArtPane.setStyle("-fx-background-color: #101010;");
        StackPane.setAlignment(boxArtPane, Pos.TOP_LEFT);
        StackPane.setMargin(boxArtPane, new Insets(BOX_ART_Y, 0, 0, BOX_ART_X));

        // Outer card frame drawn over the box art
        outerCardView.setImage(loadImage(outerCardPath, DEFAULT_OUTER_CARD));
        outerCardView.setFitWidth(CARD_WIDTH);
        outerCardView.setFitHeight(CARD_HEIGHT);
        outerCardView.setPreserveRatio(true);
        outerCardView.setMouseTransparent(true);

        for (Label label : labels())
        {
            label.setStyle("-fx-text-fill: #202020;");
        }
        gametxt.setStyle(
                "-fx-text-fill: #202020;" +
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;");

        // Labels in the light strip at the bottom of the card
        VBox labelsBox = new VBox(5,
                gametxt, ratingtxt, genretxt, releasedatetxt, copiestxt);
        labelsBox.setAlignment(Pos.BOTTOM_CENTER);
        labelsBox.setPadding(new Insets(0, 0, 100, 0));
        labelsBox.setMouseTransparent(true);
        StackPane.setAlignment(labelsBox, Pos.BOTTOM_CENTER);

        getChildren().addAll(boxArtPane, outerCardView, labelsBox);

        refresh();
    }

    public GameCard getGameCard()
    {
        return gameCard;
    }

    // Re-reads the GameCard values; call this after the model is edited.
    public void refresh()
    {
        gametxt.setText(titleText());
        ratingtxt.setText(ratingText());
        genretxt.setText(genreText());
        releasedatetxt.setText(releaseDateText());
        copiestxt.setText(copiesText());
    }

    private Label[] labels()
    {
        return new Label[]{
                gametxt, ratingtxt, genretxt, releasedatetxt, copiestxt};
    }

    private String titleText()
    {
        if (gameCard == null || gameCard.getGame() == null)
        {
            return "Unknown game";
        }
        return orDefault(gameCard.getGame().getTitle(), "Unknown game");
    }

    private String copiesText()
    {
        if (gameCard == null || gameCard.getNumberOfCopies() == 0)
        {
            return "No copies";
        }

        StringBuilder text = new StringBuilder();
        for (int i = 0; i < gameCard.getNumberOfCopies(); i++)
        {
            GameCopy copy = gameCard.getCopy(i);
            if (copy == null)
            {
                continue;
            }
            if (text.length() > 0)
            {
                text.append(", ");
            }
            text.append(orDefault(copy.getConsole(), "?"));
            text.append(" - ");
            text.append(orDefault(copy.getCopyType(), "?"));
        }
        return text.length() == 0 ? "No copies" : text.toString();
    }

    private String ratingText()
    {
        if (gameCard == null || gameCard.getRating() == null)
        {
            return "No rating";
        }
        return String.valueOf(gameCard.getRating());
    }

    private String genreText()
    {
        if (gameCard == null || gameCard.getGame() == null)
        {
            return "Unknown genre";
        }
        return orDefault(gameCard.getGame().getGenre(), "Unknown genre");
    }

    private String releaseDateText()
    {
        if (gameCard == null || gameCard.getGame() == null)
        {
            return "Unknown release date";
        }

        LocalDate date = gameCard.getGame().getReleaseDate();
        return date != null ? date.toString() : "Unknown release date";
    }

    private static String orDefault(String value, String fallback)
    {
        return value == null || value.isBlank() ? fallback : value;
    }

    private static Image loadImage(String preferred, String fallback)
    {
        String path = (preferred == null || preferred.isBlank()) ? fallback : preferred;

        try
        {
            Image image = new Image(path);
            if (!image.isError())
            {
                return image;
            }
        }
        catch (IllegalArgumentException ignored)
        {
            // Malformed URL: fall back to the placeholder below
        }

        return new Image(fallback);
    }
}
