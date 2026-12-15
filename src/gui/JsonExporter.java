package gui;

import gamecollection.Collector;
import gamecollection.GameCard;
import gamecollection.GameCopy;
import gamecollection.GameLibrary;
import gamecollection.GameModelManager;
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
    // Opens a save dialog and writes every collector's collection as JSON
    public static void export(GameModelManager modelManager, Window owner)
    {
        if (modelManager == null)
        {
            showAlert(Alert.AlertType.ERROR, "No data to export!");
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
            Files.writeString(file.toPath(), buildJson(modelManager), StandardCharsets.UTF_8);
            showAlert(Alert.AlertType.INFORMATION, "Exported to " + file.getName());
        }
        catch (IOException ex)
        {
            showAlert(Alert.AlertType.ERROR, "Could not export: " + ex.getMessage());
        }
    }

    private static String buildJson(GameModelManager modelManager)
    {
        List<String> collectors = new ArrayList<>();

        for (int c = 0; c < modelManager.getNumberOfCollectors(); c++)
        {
            Collector collector = modelManager.getCollector(c);
            if (collector == null)
            {
                continue;
            }

            List<String> cards = new ArrayList<>();

            GameLibrary library = collector.getLibrary();
            if (library != null)
            {
                for (int g = 0; g < library.getNumberOfCards(); g++)
                {
                    GameCard card = library.getGameCard(g);
                    if (card == null || card.getGame() == null)
                    {
                        continue;
                    }
                    cards.add(buildCard(card));
                }
            }

            String cardsJson = cards.isEmpty()
                    ? "[]"
                    : "[\n" + String.join(",\n", cards) + "\n        ]";

            collectors.add(
                    "    {\n" +
                            "      \"id\": " + collector.getId() + ",\n" +
                            "      \"username\": " + quote(collector.getUsername()) + ",\n" +
                            "      \"library\": {\n" +
                            "        \"cards\": " + cardsJson + "\n" +
                            "      }\n" +
                            "    }");
        }

        String collectorsJson = collectors.isEmpty()
                ? "[]"
                : "[\n" + String.join(",\n", collectors) + "\n  ]";

        return "{\n" +
                "  \"collectors\": " + collectorsJson + "\n" +
                "}\n";
    }

    private static String buildCard(GameCard card)
    {
        List<String> copies = new ArrayList<>();

        for (int c = 0; c < card.getNumberOfCopies(); c++)
        {
            GameCopy copy = card.getCopy(c);
            if (copy == null)
            {
                continue;
            }
            copies.add("            { \"console\": " + quote(copy.getConsole())
                    + ", \"copyType\": " + quote(copy.getCopyType()) + " }");
        }

        String copiesJson = copies.isEmpty()
                ? "[]"
                : "[\n" + String.join(",\n", copies) + "\n          ]";

        String rating = card.getRating() == null
                ? "null" : String.valueOf(card.getRating());

        return "        {\n" +
                "          \"game\": {\n" +
                "            \"title\": " + quote(card.getGame().getTitle()) + ",\n" +
                "            \"releaseDate\": " + quote(card.getGame().getReleaseDate()) + ",\n" +
                "            \"genre\": " + quote(card.getGame().getGenre()) + "\n" +
                "          },\n" +
                "          \"imagePath\": " + quote(card.getImagePath()) + ",\n" +
                "          \"copies\": " + copiesJson + ",\n" +
                "          \"rating\": " + rating + ",\n" +
                "          \"review\": " + quote(card.getReview()) + ",\n" +
                "          \"notes\": " + quote(card.getNotes()) + ",\n" +
                "          \"playedDate\": " + quote(card.getPlayedDate()) + "\n" +
                "        }";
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
