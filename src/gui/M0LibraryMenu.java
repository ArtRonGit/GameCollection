package gui;

import gamecollection.Game;
import gamecollection.GameCopy;
import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

import java.time.LocalDate;
import java.util.ArrayList;


public class M0LibraryMenu extends HBox
{
    public M0LibraryMenu()
    {
        FlowPane flowPaneforcards = new FlowPane(50,50);
        flowPaneforcards.setHgap(33);
        flowPaneforcards.setVgap(10);
        flowPaneforcards.setPadding(new Insets(25, 25, 25, 150));

        for (int i = 0; i < 17; i++)
        {
            final int cardNumber = i + 1;

            // TODO: make it read from the file and put it into the card here
            Game game = new Game("Game " + cardNumber, LocalDate.of(2020, 1, 1), "Genre");

            ArrayList<GameCopy> copies = new ArrayList<>();
            copies.add(new GameCopy("PC", "Digital"));

            M0GameCard card = new M0GameCard("file:src/images/gamecardouter.png", game, copies,
                    null, null, null,
                    LocalDate.of(2024, 1, 1));

            flowPaneforcards.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(flowPaneforcards);
        scrollPane.setFitToWidth(true);
        // these 2 make so only vertial scrollbar appears
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background: transparent;" + "-fx-background-color: transparent;");

        HBox.setHgrow(scrollPane, Priority.ALWAYS);
        this.getChildren().add(scrollPane);

    }

}
