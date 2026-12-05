package gui;

import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;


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
            CustomImageScalingButton card = new CustomImageScalingButton(
                    "images/gamecardouter.png", 400, 700, 0, 0, 400, 700,
                    () -> System.out.println("I am button " + cardNumber));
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
