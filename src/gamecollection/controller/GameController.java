package gamecollection.controller;

import gamecollection.*;
import java.time.LocalDate;
import java.io.IOException;
import java.util.ArrayList;

public class GameController {
    private GameModelManager manager;
    private Collector currentCollector;

    public GameController(GameModelManager manager, Collector currentCollector) {
        this.manager = manager;
        this.currentCollector = currentCollector;
    }

    public boolean addGame(String title, LocalDate releaseDate, String genre) {
        if (currentCollector == null || title == null || title.isBlank()
                || releaseDate == null || genre == null || genre.isBlank()) {
            return false;
        }

        if (findGameCard(title.trim()) != null) {
            return false;
        }

        Game game = new Game(title.trim(), releaseDate, genre.trim());
        GameCard card = new GameCard(game);

        currentCollector.getLibrary().addGameCard(card);

        return true;
    }

    public void removeGame(int index) {
        currentCollector.getLibrary().removeGameCard(index);
    }

    public int getNumberOfGames() {
        return currentCollector.getLibrary().getNumberOfCards();
    }

    public GameCard getGameCard(int index) {
        return currentCollector.getLibrary().getGameCard(index);
    }

    public void selectCollector(int index) {
        Collector collector = manager.getCollector(index);

        if (collector != null) {
            currentCollector = collector;
        }
    }

    public Collector getCurrentCollector() {
        return currentCollector;
    }

    public void save() throws IOException {
        manager.save();
    }

    // SETTING RATING, REVIEW, NOTES AND PLAYED DATE

    public void setGameRating(int index, double rating) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setRating(rating);
        }
    }

    public void setGameReview(int index, String review) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setReview(review);
        }
    }

    public void setGameNotes(int index, String notes) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setNotes(notes);
        }
    }

    public void setGamePlayedDate(int index, LocalDate playedDate) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setPlayedDate(playedDate);
        }
    }

    // COLLECTORS !!!!!!!!!!!!!!!!!!!!!!!!!!!!

    public boolean addCollector(int id, String username) {
        if (id <= 0 || username == null || username.isBlank()) {
            return false;
        }

        // CHECKING FOR DUPLICATE ID

        for (int i = 0; i < manager.getNumberOfCollectors(); i++) {
            Collector collector = manager.getCollector(i);

            if (collector.getId() == id) {
                return false;
            }
        }

        Collector collector = new Collector(id, username.trim());
        manager.addCollector(collector);

        return true;
    }

    public int getNumberOfCollectors() {
        return manager.getNumberOfCollectors();
    }

    public Collector getCollector(int index) {
        return manager.getCollector(index);
    }

    public boolean changeUsername(String username) {
        if (currentCollector == null || username == null || username.isBlank()) {
            return false;
        }

        currentCollector.setUsername(username.trim());
        return true;

    }

    // SEARCHING GAME BY TITLE

    public GameCard findGameCard(String title) {
        return currentCollector.getLibrary().findGameCard(title);
    }

    // ADDING AND REMOVING GAME COPIES

    public void addGameCopy(int index, String console, String copyType) {
        GameCard card = getGameCard(index);

        if (card != null) {
            GameCopy copy = new GameCopy(console, copyType);
            card.addCopy(copy);
        }
    }

    public void removeGameCopy(int gameIndex, int copyIndex) {
        GameCard card = getGameCard(gameIndex);

        if (card != null) {
            card.removeCopy(copyIndex);
        }
    }

    // SORTING !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

    // SORTING BY TITLE

    public void sortByTitle() {
        currentCollector.getLibrary().sortByTitle();
    }

    // SORTING BY RELEASE DATE

    public void sortByReleaseDate() {
        currentCollector.getLibrary().sortByReleaseDate();
    }

    // SORTING BY GENRE

    public void sortByGenre() {
        currentCollector.getLibrary().sortByGenre();
    }

    // FILTERING !!! NOT SORTING !!!

    // FILTERING BY CONSOLE

    public ArrayList<GameCard> filterByConsole(String console) {
        return currentCollector.getLibrary().filterByConsole(console);
    }

    // FILTERING BY GENRE

    public ArrayList<GameCard> findGamesByGenre(String genre) {
        return currentCollector.getLibrary().findGamesByGenre(genre);
    }

    // TOP 10 GAMES

    public ArrayList<GameCard> getTop10Games() {
        return currentCollector.getLibrary().getTop10Games();
    }

    // EDITING GAME INFORMATION

    public boolean editGame(int index, String title, LocalDate releaseDate, String genre) {
        GameCard card = getGameCard(index);

        if (card == null || title == null || title.isBlank()
                || releaseDate == null || genre == null || genre.isBlank()) {
            return false;
        }

        // .TRIM - REMOVING SPACES IN THE START AND IN THE END

        GameCard existingCard = findGameCard(title.trim());

        if (existingCard != null && existingCard != card) {
            return false;
        }

        Game game = card.getGame();

        game.setTitle(title.trim());
        game.setReleaseDate(releaseDate);
        game.setGenre(genre.trim());

        return true;
    }

    // COMPARING COLLECTIONS !!!!!!!!!!!!!!!!!!!!!!!!!!!!!

    // CHECKING WHICH GAMES BOTH COLLECTORS HAVE

    public ArrayList<GameCard> getCommonGames(int collectorIndex) {
        ArrayList<GameCard> commonGames = new ArrayList<>();

        Collector otherCollector = manager.getCollector(collectorIndex);

        if (otherCollector == null || currentCollector == null) {
            return commonGames;
        }

        GameLibrary myLibrary = currentCollector.getLibrary();
        GameLibrary otherLibrary = otherCollector.getLibrary();

        for (int i = 0; i < myLibrary.getNumberOfCards(); i++) {
            GameCard card = myLibrary.getGameCard(i);

            String title = card.getGame().getTitle();

            if (otherLibrary.findGameCard(title) != null) {
                commonGames.add(card);
            }
        }

        return commonGames;
    }

    // CHECKING WHICH GAMES ONLY CURRENT COLLECTOR HAS

    public ArrayList<GameCard> getUniqueGames(int collectorIndex) {
        ArrayList<GameCard> uniqueGames = new ArrayList<>();

        Collector otherCollector = manager.getCollector(collectorIndex);

        if (otherCollector == null || currentCollector == null) {
            return uniqueGames;
        }

        GameLibrary myLibrary = currentCollector.getLibrary();
        GameLibrary otherLibrary = otherCollector.getLibrary();

        for (int i = 0; i < myLibrary.getNumberOfCards(); i++) {
            GameCard card = myLibrary.getGameCard(i);

            String title = card.getGame().getTitle();

            if (otherLibrary.findGameCard(title) == null) {
                uniqueGames.add(card);
            }
        }

        return uniqueGames;
    }

    // CHECKING WHICH GAMES CURRENT COLLECTOR DOES NOT HAVE

    public ArrayList<GameCard> getMissingGames(int collectorIndex) {
        ArrayList<GameCard> missingGames = new ArrayList<>();

        Collector otherCollector = manager.getCollector(collectorIndex);

        if (otherCollector == null || currentCollector == null) {
            return missingGames;
        }

        GameLibrary myLibrary = currentCollector.getLibrary();
        GameLibrary otherLibrary = otherCollector.getLibrary();

        for (int i = 0; i < otherLibrary.getNumberOfCards(); i++) {
            GameCard card = otherLibrary.getGameCard(i);

            String title = card.getGame().getTitle();

            if (myLibrary.findGameCard(title) == null) {
                missingGames.add(card);
            }
        }

        return missingGames;
    }
}