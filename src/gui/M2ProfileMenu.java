package gui;

import gamecollection.Collector;
import gamecollection.GameModelManager;
import gamecollection.controller.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.Optional;

public class M2ProfileMenu extends VBox
{
    public M2ProfileMenu(UiCode uiCode, GameModelManager modelManager, GameController controller)
    {
        setSpacing(25);
        setPadding(new Insets(40, 40, 40, 150));
        setAlignment(Pos.TOP_LEFT);

        Label heading = new Label("Select profile");
        heading.setStyle("-fx-text-fill: white; -fx-font-size: 32px; -fx-font-weight: bold;");

        FlowPane profiles = new FlowPane(20, 20);

        String currentName = controller != null && controller.getCurrentCollector() != null
                ? controller.getCurrentCollector().getUsername()
                : null;

        for (int i = 0; i < modelManager.getNumberOfCollectors(); i++)
        {
            Collector collector = modelManager.getCollector(i);
            if (collector == null)
            {
                continue;
            }

            boolean isCurrent = collector.getUsername().equals(currentName);

            Button button = createButton(collector.getUsername(), isCurrent ? "#4a90d9" : "#2b2b2b");
            button.setOnAction(e -> uiCode.switchCollector(collector));
            profiles.getChildren().add(button);
        }

        Button newProfile = createButton("+ New profile", "#3a7d44");
        newProfile.setOnAction(e -> createProfile(uiCode, modelManager));
        profiles.getChildren().add(newProfile);

        getChildren().addAll(heading, profiles);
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

    private void createProfile(UiCode uiCode, GameModelManager modelManager)
    {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("New profile");
        dialog.setHeaderText(null);
        dialog.setContentText("Username:");

        Optional<String> result = dialog.showAndWait();
        if (result.isEmpty())
        {
            return; // cancelled
        }

        String name = result.get().trim();
        if (name.isBlank())
        {
            showError("Enter a username!");
            return;
        }

        // Check for duplicate names and find the highest id
        int maxId = 0;
        for (int i = 0; i < modelManager.getNumberOfCollectors(); i++)
        {
            Collector existing = modelManager.getCollector(i);
            if (existing == null)
            {
                continue;
            }
            if (existing.getUsername().equalsIgnoreCase(name))
            {
                showError("That username already exists!");
                return;
            }
            maxId = Math.max(maxId, existing.getId());
        }

        Collector newCollector = new Collector(maxId + 1, name);
        modelManager.addCollector(newCollector);

        try
        {
            modelManager.save();
        }
        catch (IOException ex)
        {
            modelManager.removeCollector(newCollector);
            showError("Could not save profile: " + ex.getMessage());
            return;
        }

        // Switch to the new profile (goes to its empty library)
        uiCode.switchCollector(newCollector);
    }

    private void showError(String message)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}