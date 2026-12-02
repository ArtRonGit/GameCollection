package gamecollection;

import gamecollection.utils.FileHandler;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Main
{
  public static void main(String[] args)
  {
    ArrayList<Game> games = new ArrayList<>();

    Game game1 = new Game("Minecraft", LocalDate.of(2011,11,18), "Sandbox");
    Game game2 = new Game("Dota2", LocalDate.of(2013,7,9), "Moba");
    Game game3 = new Game("Cyberpunk 2077", LocalDate.of(2020, 12, 10), "RPG");

    games.add(game1);
    games.add(game2);
    games.add(game3);
    for(int i = 0;i < games.size(); i++)
    {
      System.out.println("Game: " + games.get(i).getTitle() + "|  Genre: " + games.get(i).getGenre() + "|  ReleaseDate: " +  games.get(i).getReleaseDate());
    }
    Collector collector1 = new Collector(1, "Artur");
    Collector collector2 = new Collector(2, "Lukash");

    GameCard card1 = new GameCard(game1);
    GameCard card2 = new GameCard(game2);
    GameCard card3 = new GameCard(game3);
    
    card1.addCopy(new GameCopy("PC", "Digital"));
    card2.addCopy(new GameCopy("PS", "Digital"));
    card1.setRating(8.92);
    card2.setRating(8.1);
    card1.addCopy(new GameCopy("PS5", "Physical"));
    card3.addCopy(new GameCopy("PS5", "Digital"));

    collector1.getLibrary().addGameCard(card1);
    collector1.getLibrary().addGameCard(card2);
    collector1.getLibrary().addGameCard(card3);

    // Lukash library
    GameCard card2ForLukash = new GameCard(game2);
    card2ForLukash.setRating(7.5);

    
    collector2.getLibrary().addGameCard(card2ForLukash);
    card1.setRating(9.99);

    System.out.println(collector1.getUsername() + " :" + collector1.getLibrary().getNumberOfCards() + "|  Card Rating: " + card1.getRating());
    System.out.println(collector2.getUsername() + " :" + collector2.getLibrary().getNumberOfCards() + "|  Card Rating: " + card2ForLukash.getRating());

    GameCard minecraft = new GameCard(game1);

    minecraft.addCopy(new GameCopy("PC", "Digital"));
    minecraft.addCopy(new GameCopy("PS5", "Physical"));
    minecraft.addCopy(new GameCopy("Switch", "Physical"));

    minecraft.removeCopy(1);

    System.out.println(minecraft.getCopy(1).getConsole());
    System.out.println(collector1.getLibrary().getNumberOfCards());

    
    System.out.println("++++++++++ SORTING BY TITLE +++++++++++");

    collector1.getLibrary().sortByTitle();
    
    for(int i = 0; i < collector1.getLibrary().getNumberOfCards(); i++)
    {
      System.out.println(collector1.getLibrary().getGameCard(i).getGame().getTitle());
    }

    System.out.println("++++++++++ SORTING BY RELEASE DATE +++++++++++");

    collector1.getLibrary().sortByReleaseDate();

    for(int i = 0; i < collector1.getLibrary().getNumberOfCards(); i++)
    {
      System.out.println(collector1.getLibrary().getGameCard(i).getGame().getReleaseDate());
    }

    System.out.println("+++++++++++++ SORTING BY GENRE +++++++++++++");

    collector1.getLibrary().sortByGenre();

    for(int i = 0; i < collector1.getLibrary().getNumberOfCards(); i++)
    {
      System.out.println(collector1.getLibrary().getGameCard(i).getGame().getGenre());
    }

    System.out.println("+++++++++++++ FILTERING BY CONSOLE ++++++++++++++");

    ArrayList<GameCard> ps5Games =  collector1.getLibrary().filterByConsole("PS5");
    ArrayList<GameCard> PCGames =  collector1.getLibrary().filterByConsole("PC");

    System.out.println("++++++++++++ PS5 GAMES +++++++++++++");
    for(int i = 0; i < ps5Games.size(); i++)
    {
      System.out.println(ps5Games.get(i).getGame().getTitle());
    }
    System.out.println("++++++++++++ PC GAMES +++++++++++++");
    for(int i = 0;i < PCGames.size(); i++)
    {
      System.out.println(PCGames.get(i).getGame().getTitle());
    }
    
    System.out.println(collector1.getLibrary().getNumberOfCards());
    System.out.println(collector2.getLibrary().getNumberOfCards());


    System.out.println("+++++++++++++++ SEARCH BY GENRE ++++++++++++++");
    
    ArrayList<GameCard> rpgGames = collector1.getLibrary().findGamesByGenre("RPG");
    for(int i = 0; i < rpgGames.size(); i++)
    {
      System.out.println(rpgGames.get(i).getGame().getTitle());
    }

    System.out.println("+++++++++++++++++ TOP 10 GAMES ++++++++++++");

    ArrayList<GameCard> topGames = collector1.getLibrary().getTop10Games();

    for(int i = 0; i < topGames.size(); i++)
    {
      System.out.println(topGames.get(i).getGame().getTitle() + " | Rating " + topGames.get(i).getRating());
    }



    // SAVING 

    ArrayList<Collector> collectors = new ArrayList<>();

    collectors.add(collector1);
    collectors.add(collector2);

    try
    {
        // SAVE
        FileHandler.writeToBinaryFile("collectors.dat", collectors);
        System.out.println("Collectors saved successfully!");

        // LOAD
        ArrayList<Collector> loadedCollectors =
            (ArrayList<Collector>) FileHandler.readFromBinaryFile("collectors.dat");

        System.out.println("Collectors loaded successfully!");

        for(int i = 0; i < loadedCollectors.size(); i++)
        {
            Collector collector = loadedCollectors.get(i);

            System.out.println(
                collector.getUsername() + " | Games: " +
                collector.getLibrary().getNumberOfCards()
            );
        }
    }
    catch(IOException | ClassNotFoundException e)
    {
        System.out.println("File error: " + e.getMessage());
    }

  }
}