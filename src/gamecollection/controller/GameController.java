package gamecollection.controller;

import gamecollection.*;
import java.time.LocalDate;
import java.io.IOException;
import java.util.ArrayList;

public class GameController
{
    private GameModelManager manager;
    private Collector currentCollector;

    public GameController(GameModelManager manager,Collector currentCollector)
    {
        this.manager = manager;
        this.currentCollector = currentCollector;
    }
    public void addGame(String title, LocalDate releasDate, String genre)
    {
        Game game = new Game(title, releasDate, genre);
        GameCard card = new GameCard(game);
        currentCollector.getLibrary().addGameCard(card);
    }
    public void removeGame(int index)
    {
        currentCollector.getLibrary().removeGameCard(index);
    }
    public int getNumberOfGames()
    {
        return currentCollector.getLibrary().getNumberOfCards();
    }
    public GameCard getGameCard(int index)
    {
        return currentCollector.getLibrary().getGameCard(index);
    }
    public void selectCollector(int index)
    {
        Collector collector = manager.getCollector(index);
        if(collector != null)
        {
            currentCollector = collector;
        }
    }
    public Collector getCurrentCollector()
    {
        return currentCollector;
    }
    public void save() throws IOException
    {
        manager.save();
    }
        public void setGameRating(int index, double rating)
    {
        GameCard card = getGameCard(index);

        if(card != null)
        {
            card.setRating(rating);
        }
    }
    public void setGameReview(int index, String review)
    {
        GameCard card = getGameCard(index);

        if(card != null)
        {
            card.setReview(review);
        }
    }

    public void setGameNotes(int index, String notes)
    {
        GameCard card = getGameCard(index);

        if(card != null)
        {
            card.setNotes(notes);
        }
    }

    public void setGamePlayedDate(int index,LocalDate playedDate)
    {
        GameCard card = getGameCard(index);

        if(card != null)
        {
            card.setPlayedDate(playedDate);
        }
    }

    public void addCollector(int id, String username)
    {
        Collector collector = new Collector(id, username);
        manager.addCollector(collector);
    }
    public int getNumberOfCollectors()
    {
        return manager.getNumberOfCollectors();
    }
    public Collector getCollector(int index)
    {
        return manager.getCollector(index);
    }
    
    public void changeUsername(String username)
    {
        currentCollector.setUsername(username);
    }
    
    public GameCard findGameCard(String title)
    {
        return currentCollector.getLibrary().findGameCard(title);
    }
    

    public void addGameCopy(int index,String console, String copyType)
    {
        GameCard card = getGameCard(index);

        if(card != null)
        {
            GameCopy copy = new GameCopy(console, copyType);
            card.addCopy(copy);
        }
    }
    public void removeGameCopy(int gameIndex, int copyIndex)
    {
        GameCard card = getGameCard(gameIndex);

        if(card != null)
        {
            card.removeCopy(copyIndex);
        }
    }

    public void sortByTitle()
    {
        currentCollector.getLibrary().sortByTitle();
    }

    public void sortByReleaseDate()
    {
        currentCollector.getLibrary().sortByReleaseDate();
    }

    public void sortByGenre()
    {
        currentCollector.getLibrary().sortByGenre();
    }

    public ArrayList<GameCard> filterByConsole(String console)
    {
        return currentCollector.getLibrary().filterByConsole(console);
    }

    public ArrayList<GameCard> findGamesByGenre(String genre)
    {
        return currentCollector.getLibrary().findGamesByGenre(genre);
    }
    public ArrayList<GameCard> getTop10Games()
    {
        return currentCollector.getLibrary().getTop10Games();
    }

}