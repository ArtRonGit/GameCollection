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

import java.util.function.Consumer;


public class M0LibraryMenu extends HBox
{
    public M0LibraryMenu(GameController controller, Consumer<GameCard> onCardSelected)
    {
        FlowPane flowPaneforcards = new FlowPane(50,50);
        flowPaneforcards.setHgap(33);
        flowPaneforcards.setVgap(10);
        flowPaneforcards.setPadding(new Insets(25, 25, 25, 150));

        if (controller == null || controller.getNumberOfGames() == 0)
        {
            Label emptyLabel = new Label("No games found");
            emptyLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");
            flowPaneforcards.getChildren().add(emptyLabel);
        }
        else
        {
            for (int i = 0; i < controller.getNumberOfGames(); i++)
            {
                GameCard model = controller.getGameCard(i);

                M0GameCard card = new M0GameCard(
                        model,
                        "file:src/images/missing.png");

                if (onCardSelected != null)
                {
                    card.setOnMouseClicked(event ->
                    {
                        if (event.getButton() == MouseButton.PRIMARY)
                        {
                            onCardSelected.accept(model);
                        }
                    });
                }

                flowPaneforcards.getChildren().add(card);
            }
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
