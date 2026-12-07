package gamecollection;

import gamecollection.controller.GameController;
import java.time.LocalDate;
import java.io.IOException;

public class GameControllerTest {
    public static void main(String[] args)
            throws IOException, ClassNotFoundException {
        GameModelManager manager = new GameModelManager("controllerTest.dat");

        if (manager.getNumberOfCollectors() == 0) {
            manager.addCollector(new Collector(1, "Artur"));
            manager.addCollector(new Collector(2, "Lukasz"));
        }

        GameController controller = new GameController(manager, manager.getCollector(0));

        // Adding games to Artur's library
        controller.addGame("Minecraft",
                LocalDate.of(2011, 11, 18), "Sandbox");

        controller.addGame("Dota 2",
                LocalDate.of(2013, 7, 9), "MOBA");

        controller.setGameRating(0, 9.5);
        controller.setGameReview(0, "Amazing game!");
        controller.setGameNotes(0, "Play with friends");
        controller.setGamePlayedDate(0, LocalDate.now());

        controller.addGameCopy(0, "PC", "Digital");
        controller.addGameCopy(0, "PS5", "Physical");

        GameCard card = controller.getGameCard(0);

        System.out.println("Title: " + card.getGame().getTitle());
        System.out.println("Rating: " + card.getRating());
        System.out.println("Review: " + card.getReview());
        System.out.println("Notes: " + card.getNotes());
        System.out.println("Played date: " + card.getPlayedDate());
        System.out.println("Copies: " + card.getNumberOfCopies());

        System.out.println(controller.getCurrentCollector().getUsername());
        System.out.println("Games: " + controller.getNumberOfGames());

        System.out.println("===== EDIT GAME TEST =====");

        boolean edited = controller.editGame(
                0,
                "Minecraft Java Edition",
                LocalDate.of(2011, 11, 18),
                "Survival");

        System.out.println("Edited: " + edited);

        GameCard editedCard = controller.getGameCard(0);

        System.out.println("Title: " + editedCard.getGame().getTitle());
        System.out.println("Genre: " + editedCard.getGame().getGenre());
        System.out.println("Rating: " + editedCard.getRating());
        System.out.println("Copies: " + editedCard.getNumberOfCopies());

        // Switching to Lukasz
        controller.selectCollector(1);

        controller.addGame("Cyberpunk 2077",
                LocalDate.of(2020, 12, 10), "RPG");

        System.out.println(controller.getCurrentCollector().getUsername());
        System.out.println("Games: " + controller.getNumberOfGames());

        System.out.println("===== COMPARE COLLECTIONS TEST =====");

        // Adding common and unique games
        controller.selectCollector(0);

        controller.addGame("CS2", LocalDate.of(2023, 9, 27), "FPS");
        controller.addGame("Rust", LocalDate.of(2018, 2, 8), "Survival");

        controller.selectCollector(1);

        controller.addGame("CS2", LocalDate.of(2023, 9, 27), "FPS");
        controller.addGame("GTA V", LocalDate.of(2013, 9, 17), "Action");

        // Switching back to Artur
        controller.selectCollector(0);

        // COMMON GAMES
        System.out.println("===== COMMON GAMES =====");

        for (GameCard game : controller.getCommonGames(1)) {
            System.out.println(game.getGame().getTitle());
        }

        // UNIQUE GAMES
        System.out.println("===== UNIQUE GAMES =====");

        for (GameCard game : controller.getUniqueGames(1)) {
            System.out.println(game.getGame().getTitle());
        }

        // MISSING GAMES
        System.out.println("===== MISSING GAMES =====");

        for (GameCard game : controller.getMissingGames(1)) {
            System.out.println(game.getGame().getTitle());
        }

        // Saving all collectors
        controller.save();

        System.out.println("Successfully saved!");
    }

}