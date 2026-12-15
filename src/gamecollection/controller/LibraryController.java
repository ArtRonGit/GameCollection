package gamecollection.controller;

import gamecollection.*;
import java.util.ArrayList;

public class LibraryController {
    private final CollectorController collectors;

    public LibraryController(CollectorController collectors) {
        this.collectors = collectors;
    }

    // GET LIBRARY OF THE CURRENT COLLECTOR

    private GameLibrary getLibrary() {
        Collector collector = collectors.getCurrentCollector();

        if (collector == null) {
            return null;
        }

        return collector.getLibrary();
    }

    // SEARCHING GAME BY TITLE

    public GameCard findGameCard(String title) {
        GameLibrary library = getLibrary();

        if (library == null || title == null) {
            return null;
        }

        return library.findGameCard(title);
    }

    // SORTING BY TITLE

    public void sortByTitle() {
        GameLibrary library = getLibrary();

        if (library != null) {
            library.sortByTitle();
        }
    }

    // SORTING BY RELEASE DATE

    public void sortByReleaseDate() {
        GameLibrary library = getLibrary();

        if (library != null) {
            library.sortByReleaseDate();
        }
    }

    // SORTING BY GENRE

    public void sortByGenre() {
        GameLibrary library = getLibrary();

        if (library != null) {
            library.sortByGenre();
        }
    }

    // FILTERING BY CONSOLE

    public ArrayList<GameCard> filterByConsole(String console) {
        GameLibrary library = getLibrary();

        if (library == null) {
            return new ArrayList<>();
        }

        return library.filterByConsole(console);
    }

    // FILTERING BY GENRE

    public ArrayList<GameCard> findGamesByGenre(String genre) {
        GameLibrary library = getLibrary();

        if (library == null) {
            return new ArrayList<>();
        }

        return library.findGamesByGenre(genre);
    }

    // TOP 10 GAMES

    public ArrayList<GameCard> getTop10Games() {
        GameLibrary library = getLibrary();

        if (library == null) {
            return new ArrayList<>();
        }

        return library.getTop10Games();
    }

    // COMPARING COLLECTIONS

    // CHECKING WHICH GAMES BOTH COLLECTORS HAVE

    public ArrayList<GameCard> getCommonGames(int index) {
        return compareGames(collectors.getCurrentCollector(),
                collectors.getCollector(index), true);
    }

    // CHECKING WHICH GAMES ONLY CURRENT COLLECTOR HAS

    public ArrayList<GameCard> getUniqueGames(int index) {
        return compareGames(collectors.getCurrentCollector(),
                collectors.getCollector(index), false);
    }

    // CHECKING WHICH GAMES CURRENT COLLECTOR DOES NOT HAVE

    public ArrayList<GameCard> getMissingGames(int index) {
        return compareGames(collectors.getCollector(index),
                collectors.getCurrentCollector(), false);
    }

    // TRUE = IN BOTH LIBRARIES
    // FALSE = ONLY IN THE FIRST LIBRARY

    private ArrayList<GameCard> compareGames(Collector first,
            Collector second, boolean common) {
        ArrayList<GameCard> result = new ArrayList<>();

        if (first == null || second == null) {
            return result;
        }

        GameLibrary firstLibrary = first.getLibrary();
        GameLibrary secondLibrary = second.getLibrary();

        for (int i = 0; i < firstLibrary.getNumberOfCards(); i++) {
            GameCard card = firstLibrary.getGameCard(i);

            String title = card.getGame().getTitle();

            boolean found = secondLibrary.findGameCard(title) != null;

            if (found == common) {
                result.add(card);
            }
        }

        return result;
    }
}