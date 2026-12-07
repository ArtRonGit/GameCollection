package gui;

import gamecollection.Game;
import gamecollection.GameCopy;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.util.ArrayList;

public class M0GameCard extends CustomImageScalingButton
{
    private final Game game;
    private final ArrayList<GameCopy> copies;
    private final Double rating;
    private final String review;
    private final String notes;
    private final LocalDate playedDate;

    private final Label gametxt = new Label();
    private final Label copiestxt = new Label();
    private final Label ratingtxt = new Label();
    private final Label reviewtxt = new Label();
    private final Label notestxt = new Label();
    private final Label playedDatetxt = new Label();

    public M0GameCard(String imagePath, Game game, ArrayList<GameCopy> copies,
                      Double rating, String review, String notes, LocalDate playedDate)
    {
        super(imagePath,
                400, 700,
                0, 0,
                400, 700,
                () -> System.out.println("Clicked"));

        this.game = game;
        this.copies = copies;
        this.rating = rating;
        this.review = review;
        this.notes = notes;
        this.playedDate = playedDate;

        gametxt.setText(game != null ? game.getTitle() : "Unknown game");
        copiestxt.setText(formatCopies(copies));
        ratingtxt.setText(rating != null ? rating.toString() : "No rating");
        reviewtxt.setText(review != null ? review : "No review");
        notestxt.setText(notes != null ? notes : "No notes");
        playedDatetxt.setText(playedDate != null ? playedDate.toString() : "Never played");

        for (Label label : new Label[]{
                gametxt, copiestxt, ratingtxt, reviewtxt, notestxt, playedDatetxt})
        {
            label.setStyle("-fx-text-fill: #202020;");
        }
        // this is to make the game name bigger and bold
        gametxt.setStyle(
                "-fx-text-fill: #202020;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;");

        VBox cardBox = new VBox(5, gametxt, copiestxt, ratingtxt, reviewtxt, notestxt, playedDatetxt);
        cardBox.setAlignment(Pos.BOTTOM_CENTER);
        cardBox.setPadding(new Insets(0, 10, 20, 10));
        cardBox.setMouseTransparent(true); // clicks still reach the button underneath
        getChildren().add(cardBox);
    }

    private static String formatCopies(ArrayList<GameCopy> copies)
    {
        if (copies == null || copies.isEmpty())
        {
            return "No copies";
        }

        StringBuilder text = new StringBuilder();
        for (GameCopy copy : copies)
        {
            if (text.length() > 0)
            {
                text.append(", ");
            }
            text.append(copy.getConsole()).append(" - ").append(copy.getCopyType());
        }
        return text.toString();
    }
}
