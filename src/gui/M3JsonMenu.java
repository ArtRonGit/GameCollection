package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class M3JsonMenu extends VBox
{
    private static final String WEBSITE_URL = "https://jakubmacinsky.github.io/GameCollectionWebsiteViewerJakub/";

    public M3JsonMenu(UiCode uiCode)
    {
        setSpacing(25);
        setPadding(new Insets(40, 40, 40, 150));
        setAlignment(Pos.TOP_LEFT);

        Label heading = new Label("Export");
        heading.setStyle("-fx-text-fill: white; -fx-font-size: 32px; -fx-font-weight: bold;");

        Button exportJson = createButton("Export to JSON", "#2b2b2b");
        exportJson.setOnAction(e -> uiCode.exportToJson());

        Button openWebsite = createButton("Open website", "#2b2b2b");
        openWebsite.setOnAction(e -> uiCode.openWebsite(WEBSITE_URL));

        HBox buttons = new HBox(20, exportJson, openWebsite);
        buttons.setAlignment(Pos.CENTER);
        buttons.setMaxWidth(Double.MAX_VALUE);

        getChildren().addAll(heading, buttons);
    }

    private Button createButton(String text, String color)
    {
        Button button = new Button(text);
        button.setPrefSize(220, 90);
        button.setCursor(javafx.scene.Cursor.HAND);
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 14;");
        return button;
    }
}
