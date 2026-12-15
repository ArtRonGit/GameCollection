package gamecollection.controller;

import gamecollection.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class GameController {
    private final CollectorController collectors;
    private final LibraryController library;

    public GameController(GameModelManager manager, Collector currentCollector) {
        collectors = new CollectorController(manager, currentCollector);
        library = new LibraryController(collectors);
    }

    // CHECK GAME INFORMATION

    private boolean validGame(String title, LocalDate releaseDate, String genre) {
        return title != null && !title.isBlank()
                && releaseDate != null && genre != null && !genre.isBlank();
    }

    // ADDING GAME

    public boolean addGame(String title, LocalDate releaseDate, String genre) {
        Collector collector = getCurrentCollector();

        if (collector == null || !validGame(title, releaseDate, genre)) {
            return false;
        }

        // CHECKING FOR DUPLICATE TITLE

        if (findGameCard(title.trim()) != null) {
            return false;
        }

        Game game = new Game(title.trim(), releaseDate, genre.trim());

        GameCard card = new GameCard(game);

        collector.getLibrary().addGameCard(card);

        return true;
    }

    // EDITING GAME INFORMATION

    public boolean editGame(int index, String title,
            LocalDate releaseDate, String genre) {
        GameCard card = getGameCard(index);

        if (card == null || !validGame(title, releaseDate, genre)) {
            return false;
        }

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

    // REMOVING GAME

    public void removeGame(int index) {
        Collector collector = getCurrentCollector();

        if (collector != null) {
            collector.getLibrary().removeGameCard(index);
        }
    }

    // DELETE THE SELECTED GAME AND SAVE

    public boolean deleteGame(GameCard gameCard) throws IOException {
        Collector collector = getCurrentCollector();

        if (collector == null || gameCard == null) {
            return false;
        }

        // SEARCHING FOR THE SELECTED GAME CARD

        for (int i = 0; i < getNumberOfGames(); i++) {
            if (getGameCard(i) == gameCard) {
                removeGame(i);

                try {
                    save();
                    return true;
                } catch (IOException e) {
                    // RESTORE GAME IF SAVING FAILS

                    collector.getLibrary().addGameCard(gameCard);

                    throw e;
                }
            }
        }

        return false;
    }

    // GET NUMBER OF GAMES

    public int getNumberOfGames() {
        Collector collector = getCurrentCollector();

        if (collector == null) {
            return 0;
        }

        return collector.getLibrary().getNumberOfCards();
    }

    // GET GAME CARD BY INDEX

    public GameCard getGameCard(int index) {
        Collector collector = getCurrentCollector();

        if (collector == null) {
            return null;
        }

        return collector.getLibrary().getGameCard(index);
    }

    // SETTING GAME RATING

    public void setGameRating(int index, double rating) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setRating(rating);
        }
    }

    // SETTING GAME REVIEW

    public void setGameReview(int index, String review) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setReview(review);
        }
    }

    // SETTING GAME NOTES

    public void setGameNotes(int index, String notes) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setNotes(notes);
        }
    }

    // SETTING GAME PLAYED DATE

    public void setGamePlayedDate(int index, LocalDate playedDate) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setPlayedDate(playedDate);
        }
    }

    // SETTING GAME IMAGE

    public void setGameImage(int index, String imagePath) {
        GameCard card = getGameCard(index);

        if (card != null) {
            card.setImagePath(imagePath);
        }
    }

    // ADDING GAME COPY

    public void addGameCopy(int index, String console, String copyType) {
        GameCard card = getGameCard(index);

        if (card != null && console != null && !console.isBlank()
                && copyType != null && !copyType.isBlank()) {
            GameCopy copy = new GameCopy(console.trim(), copyType.trim());

            card.addCopy(copy);
        }
    }

    // REMOVING GAME COPY

    public void removeGameCopy(int gameIndex, int copyIndex) {
        GameCard card = getGameCard(gameIndex);

        if (card != null) {
            card.removeCopy(copyIndex);
        }
    }

    // COLLECTOR CONTROLLER

    public Collector getCurrentCollector() {
        return collectors.getCurrentCollector();
    }

    public void selectCollector(int index) {
        collectors.selectCollector(index);
    }

    public boolean addCollector(int id, String username) {
        return collectors.addCollector(id, username);
    }

    public Collector getCollector(int index) {
        return collectors.getCollector(index);
    }

    public int getNumberOfCollectors() {
        return collectors.getNumberOfCollectors();
    }

    public boolean changeUsername(String username) {
        return collectors.changeUsername(username);
    }

    public void save() throws IOException {
        collectors.save();
    }

    // LIBRARY CONTROLLER

    public GameCard findGameCard(String title) {
        return library.findGameCard(title);
    }

    public void sortByTitle() {
        library.sortByTitle();
    }

    public void sortByReleaseDate() {
        library.sortByReleaseDate();
    }

    public void sortByGenre() {
        library.sortByGenre();
    }

    public ArrayList<GameCard> filterByConsole(String console) {
        return library.filterByConsole(console);
    }

    public ArrayList<GameCard> findGamesByGenre(String genre) {
        return library.findGamesByGenre(genre);
    }

    public ArrayList<GameCard> getTop10Games() {
        return library.getTop10Games();
    }

    // COMPARING COLLECTIONS

    public ArrayList<GameCard> getCommonGames(int index) {
        return library.getCommonGames(index);
    }

    public ArrayList<GameCard> getUniqueGames(int index) {
        return library.getUniqueGames(index);
    }

    public ArrayList<GameCard> getMissingGames(int index) {
        return library.getMissingGames(index);
    }
}