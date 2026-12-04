package gamecollection;

import gamecollection.controller.GameController;
import java.time.LocalDate;
import java.io.IOException;

public class GameControllerTest
{
    public static void main(String[] args)
        throws IOException, ClassNotFoundException
    {
        GameModelManager manager =
            new GameModelManager("controllerTest.dat");

        if(manager.getNumberOfCollectors() == 0)
        {
            manager.addCollector(new Collector(1, "Artur"));
            manager.addCollector(new Collector(2, "Lukasz"));
        }

        GameController controller =
            new GameController(manager, manager.getCollector(0));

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

        // Switching to Lukasz
        controller.selectCollector(1);

        controller.addGame("Cyberpunk 2077",
            LocalDate.of(2020, 12, 10), "RPG");

        System.out.println(controller.getCurrentCollector().getUsername());
        System.out.println("Games: " + controller.getNumberOfGames());

        // Saving all collectors
        controller.save();

        System.out.println("Successfully saved!");
    }

}