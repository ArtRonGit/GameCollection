package gui;

import gamecollection.Collector;
import gamecollection.GameModelManager;
import gamecollection.controller.GameController;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;

import java.io.IOException;

public class UiCode extends Application
{
  private static final String DATA_FILE = "controllerTest.dat";
  private static final String DEFAULT_COLLECTOR = "Artur";

  private Scene scene;
  private HBox middlebox = new HBox();
  private GameModelManager modelManager;
  private GameController controller;

  public void start(Stage window)
  {
    //Side menu
    SideMenu side_menu = new SideMenu(this);

    initializeData();

    updateMenu(0);

    // You won't believe what is this...
    Background background = new Background();

    // Everything box
    StackPane mainPane = new StackPane();
    mainPane.setMinSize(1280, 720);
    mainPane.setMaxSize(1600, 900);
    mainPane.getChildren().addAll(
            background,
            middlebox,
            side_menu
    );
    StackPane.setAlignment(side_menu, Pos.CENTER_LEFT);

    scene = new Scene(mainPane);

    window.setScene(scene);
    window.setResizable(true);
    window.show();
    }

    // Loads the saved collectors and selects Artur as the default collector.
    private void initializeData()
    {
        try
        {
            modelManager = new GameModelManager(DATA_FILE);

            Collector defaultCollector = findCollector(DEFAULT_COLLECTOR);
            if (defaultCollector != null)
            {
                controller = new GameController(modelManager, defaultCollector);
                System.out.println("Loaded " + controller.getNumberOfGames()
                        + " games for " + defaultCollector.getUsername());
            }
            else
            {
                System.out.println("No collectors found in " + DATA_FILE);
            }
        }
        catch (IOException | ClassNotFoundException e)
        {
            System.out.println("Could not load " + DATA_FILE + ": " + e.getMessage());
        }
    }

    // Finds a collector by username, falling back to the first one.
    private Collector findCollector(String username)
    {
        for (int i = 0; i < modelManager.getNumberOfCollectors(); i++)
        {
            Collector collector = modelManager.getCollector(i);
            if (collector != null
                    && username.equalsIgnoreCase(collector.getUsername()))
            {
                return collector;
            }
        }

        return modelManager.getNumberOfCollectors() > 0
                ? modelManager.getCollector(0)
                : null;
    }

    //this is a method for updating the contents of the middlebox using the java classes - Library/AddGame/Compair/Profile
    public void updateMenu(int menuState)
    {
        middlebox.getChildren().clear();
        M0LibraryMenu libraryMenu = new M0LibraryMenu(controller);
        M1AddGameMenu addGameMenu = new M1AddGameMenu();
        M2CompairMenu compairMenu = new M2CompairMenu();
        M3ProfileMenu profileMenu = new M3ProfileMenu();

        switch (menuState)
        {
            case 0:
                // library menu sets its own window width
                HBox.setHgrow(libraryMenu, Priority.ALWAYS);
                middlebox.getChildren().add(libraryMenu);
                break;

            case 1:
                middlebox.getChildren().add(addGameMenu);
                break;

            case 2:
                middlebox.getChildren().add(compairMenu);
                break;

            case 3:
                middlebox.getChildren().add(profileMenu);
                break;
        }
    }
}