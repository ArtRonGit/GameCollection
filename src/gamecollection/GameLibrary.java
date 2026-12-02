package gamecollection;

import java.io.Serializable;
import java.util.ArrayList;
import java.time.LocalDate;

public class GameLibrary implements Serializable
{
  private ArrayList<GameCard> cards;

  public GameLibrary()
  {
    cards = new ArrayList<>();
  }

  public void addGameCard(GameCard card)
  {
    if(containsGameCard(card) != true )
    {
    cards.add(card);
    }
  }

  public int getNumberOfCards()
  {
    return cards.size();
  }

  public GameCard getGameCard(int index)
  {
    if(index >= 0 && index < cards.size())
    {
      return cards.get(index);
    }
    return null;
  }

  public GameCard findGameCard(String title)
  {
    for(int i = 0; i < cards.size(); i++)
    {
      if(title.equalsIgnoreCase(cards.get(i).getGame().getTitle()))
      {
        return cards.get(i);
      }
    }
    return null;
  }

  public void removeGameCard(int index)
  {
    if(index >= 0 && index < cards.size())
    {
      cards.remove(index);
    }
  }
  public boolean containsGameCard(GameCard card)
  {
    for(int i = 0; i < cards.size(); i++)
    {
      if(card.getGame().getTitle().equalsIgnoreCase(cards.get(i).getGame().getTitle()))
      {
        return true;
      }
    }
    return false;
  }

  // SORTING !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! 
  //Sorting method  BUBLE SORT METHOD. W W PYTHON COURSE OF ALGORITHMS
  //SORTING BY TITLE 
  public void sortByTitle()
  {
    for (int t = 0; t < cards.size() - 1; t++) 
    {
      for (int i = 0; i < cards.size() - 1 - t; i++) // -t cause the last t elements are already sorted
      {
        String title1 = cards.get(i).getGame().getTitle();
        String title2 = cards.get(i + 1).getGame().getTitle();
        if(title1.compareToIgnoreCase(title2) > 0)
        {
          GameCard savedCard = cards.get(i);
          cards.set(i, cards.get(i + 1));
          cards.set(i + 1, savedCard);
        }
      }
    }
  }

  //SORTING BY RELEASE DATE

  public void sortByReleaseDate()
  {
    for (int t = 0; t < cards.size() - 1; t++)
    {
      for(int i = 0; i < cards.size() - 1 - t; i++)
      {
        LocalDate date1 = cards.get(i).getGame().getReleaseDate(); // WE ARE TAKING THE FIRST GAME ( FOR EXAMPLE 0 )
        LocalDate date2 = cards.get(i + 1).getGame().getReleaseDate(); // WE ARE TAKING THE GAME AFTER IT ( FOR EXAMPLE 0 --- > 1!!!)
        if(date1.isAfter(date2))
        {
          GameCard savedCard = cards.get(i);
          cards.set(i, cards.get(i + 1));
          cards.set(i + 1, savedCard);      
        }
      }
    }
  }

  //SORTING BY GENRE 

  public void sortByGenre()
  {
    for (int t = 0; t < cards.size() - 1; t++)
    {
      for(int i = 0; i < cards.size() - 1 - t; i++)
      {
        String genre1 = cards.get(i).getGame().getGenre();
        String genre2 = cards.get(i + 1).getGame().getGenre();
        if(genre1.compareToIgnoreCase(genre2) > 0)
        {
          GameCard savedCard = cards.get(i);
          cards.set(i, cards.get(i + 1));
          cards.set(i + 1, savedCard);
        }
      }
    }
  }

  
  //FILTERING !!! NOT SORTING !!!! IMPORTANT !!! ++++++++++++  BY CONSOLE

  public ArrayList<GameCard> filterByConsole(String console)
  {
    ArrayList<GameCard> filteredCards = new ArrayList<>();

    for(int i = 0; i < cards.size(); i++)
    {
      if(cards.get(i).hasConsole(console))
      {
        filteredCards.add(cards.get(i));
      }
    }
    return filteredCards;
  }

  // FILTERING BY GENRE !!! 

  public ArrayList<GameCard> findGamesByGenre(String genre)
  {
    ArrayList<GameCard> genreGames = new ArrayList<>();
    
    for(int i = 0; i < cards.size(); i++)
    {
      if(cards.get(i).getGame().getGenre().equalsIgnoreCase(genre))
      {
        genreGames.add(cards.get(i));
      }
    }
    return genreGames;
  }

  public ArrayList<GameCard> getTop10Games()
  {
    ArrayList<GameCard> ratedGames = new ArrayList<>();
    
    for(int i = 0; i < cards.size(); i++)
    {
      if(cards.get(i).getRating() != null)
      {
        ratedGames.add(cards.get(i));
      }
    }
    for(int t = 0; t < ratedGames.size() - 1; t++)
    {
      for(int i = 0; i < ratedGames.size() - 1 - t; i++)
      {
        double rating1 = ratedGames.get(i).getRating();
        double rating2 = ratedGames.get(i + 1).getRating();

        if(rating1 < rating2)
        {
        GameCard savedCard = ratedGames.get(i);
        ratedGames.set(i, ratedGames.get(i + 1));
        ratedGames.set(i + 1, savedCard);
        }
      }
    }
    //Deleting all after 10. 11,12 etd.
    while(ratedGames.size() > 10)
    {
      ratedGames.remove(ratedGames.size() - 1);
    }
    
    return ratedGames;
  }
}