package gui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;

public class UiCode extends Application
{
  private Scene scene;
  private HBox middlebox = new HBox();

  public void start(Stage window)
  {
    //Side menu
    SideMenu side_menu = new SideMenu(this);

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
    //this is a method for updating the contents of the middlebox using the java classes - Library/AddGame/Compair/Profile
    public void updateMenu(int menuState)
    {
        middlebox.getChildren().clear();
        M0LibraryMenu libraryMenu = new M0LibraryMenu();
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