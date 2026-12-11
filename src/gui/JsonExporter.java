package gui;

import gamecollection.GameCard;
import gamecollection.GameCopy;
import gamecollection.controller.GameController;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class JsonExporter
{
    // Opens a save dialog and writes the collection as JSON for json-viewer.html
    public static void export(GameController controller, Window owner)
    {
        if (controller == null || controller.getCurrentCollector() == null)
        {
            showAlert(Alert.AlertType.ERROR, "No collector selected!");
            return;
        }

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Export collection as JSON");
        chooser.setInitialFileName("games.json");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("JSON files", "*.json"));

        File file = chooser.showSaveDialog(owner);
        if (file == null)
        {
            return; // user cancelled
        }

        try
        {
            Files.writeString(file.toPath(), buildJson(controller), StandardCharsets.UTF_8);
            showAlert(Alert.AlertType.INFORMATION, "Exported to " + file.getName());
        }
        catch (IOException ex)
        {
            showAlert(Alert.AlertType.ERROR, "Could not export: " + ex.getMessage());
        }
    }

    private static String buildJson(GameController controller)
    {
        List<String> cards = new ArrayList<>();

        for (int i = 0; i < controller.getNumberOfGames(); i++)
        {
            GameCard card = controller.getGameCard(i);
            if (card == null || card.getGame() == null)
            {
                continue;
            }

            List<String> copies = new ArrayList<>();
            for (int c = 0; c < card.getNumberOfCopies(); c++)
            {
                GameCopy copy = card.getCopy(c);
                if (copy == null)
                {
                    continue;
                }
                copies.add("          { \"console\": " + quote(copy.getConsole())
                        + ", \"copyType\": " + quote(copy.getCopyType()) + " }");
            }

            String rating = card.getRating() == null
                    ? "null" : String.valueOf(card.getRating());

            cards.add(
                    "      {\n" +
                            "        \"game\": {\n" +
                            "          \"title\": " + quote(card.getGame().getTitle()) + ",\n" +
                            "          \"releaseDate\": " + quote(card.getGame().getReleaseDate()) + ",\n" +
                            "          \"genre\": " + quote(card.getGame().getGenre()) + "\n" +
                            "        },\n" +
                            "        \"copies\": [\n" + String.join(",\n", copies) + "\n        ],\n" +
                            "        \"rating\": " + rating + ",\n" +
                            "        \"review\": " + quote(card.getReview()) + ",\n" +
                            "        \"notes\": " + quote(card.getNotes()) + ",\n" +
                            "        \"playedDate\": " + quote(card.getPlayedDate()) + "\n" +
                            "      }");
        }

        return "{\n" +
                "  \"id\": " + controller.getCurrentCollector().getId() + ",\n" +
                "  \"username\": " + quote(controller.getCurrentCollector().getUsername()) + ",\n" +
                "  \"library\": {\n" +
                "    \"cards\": [\n" + String.join(",\n", cards) + "\n    ]\n" +
                "  }\n" +
                "}\n";
    }

    // Turns a value into a JSON string (or null), escaping quotes and line breaks
    private static String quote(Object value)
    {
        if (value == null)
        {
            return "null";
        }

        StringBuilder out = new StringBuilder("\"");
        for (char ch : value.toString().toCharArray())
        {
            switch (ch)
            {
                case '"':  out.append("\\\""); break;
                case '\\': out.append("\\\\"); break;
                case '\n': out.append("\\n");  break;
                case '\r': out.append("\\r");  break;
                case '\t': out.append("\\t");  break;
                default:
                    if (ch < 0x20)
                    {
                        out.append(String.format("\\u%04x", (int) ch));
                    }
                    else
                    {
                        out.append(ch);
                    }
            }
        }
        return out.append("\"").toString();
    }

    private static void showAlert(Alert.AlertType type, String message)
    {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}