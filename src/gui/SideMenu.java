package gui;

import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

import java.awt.*;

public class SideMenu extends HBox
{
    private boolean menuopened = false;

    public int menuState = 0;

    private UiCode uiCode;

    public SideMenu(UiCode uiCode)
    {
        this.uiCode = uiCode;
        // VBox containing buttons
        VBox side_menu_buttons = new VBox(100);
        side_menu_buttons.setAlignment(Pos.CENTER);
        this.setMaxWidth(300);
        this.setStyle(
          "-fx-border-color: red;" +
              "-fx-border-width: 2px;"
      );
        this.setPickOnBounds(false);

        CustomImageScalingButton button1 = new CustomImageScalingButton(
                "", 128, 128, 128, 0, 128, 128,
                () -> {
                    menuState = 0;
                    uiCode.updateMenu(menuState);
                    System.out.println("Menu state: " + menuState);
                });

        CustomImageScalingButton button2 = new CustomImageScalingButton(
                "", 128, 128, 128, 0, 128, 128,
                () -> {
                    menuState = 1;
                    uiCode.updateMenu(menuState);
                    System.out.println("Menu state: " + menuState);
                });

        CustomImageScalingButton button3 = new CustomImageScalingButton(
                "", 128, 128, 128, 0, 128, 128,
                () -> {
                    menuState = 2;
                    uiCode.updateMenu(menuState);
                    System.out.println("Menu state: " + menuState);
                });

        CustomImageScalingButton button4 = new CustomImageScalingButton(
                "", 128, 128, 128, 0, 128, 128,
                () -> {
                    menuState = 3;
                    uiCode.updateMenu(menuState);
                    System.out.println("Menu state: " + menuState);
                });

        side_menu_buttons.getChildren().addAll(
                button1, button2, button3, button4
        );

        // Add VBox to HBox
        this.getChildren().add(side_menu_buttons);
        this.setAlignment(Pos.CENTER_LEFT);
        side_menu_buttons.setPadding(new Insets(0, 50, 0, 50));

        // Toggle button
        CustomImageScalingButton MenuOpenButton =
                new CustomImageScalingButton(
                        "file:src/images/buttonOnTheSide.png",
                        100, 100,
                        0, 0,
                        125, 1000,
                        () ->
                                {
                                    if (menuopened)
                                    {
                                        menuopened = false;
                                        this.setTranslateX(-900);
                                    }
                                    else
                                    {
                                        menuopened = true;
                                        this.setTranslateX(-700);
                                    }
                                }
                );
        MenuOpenButton.setAlignment(Pos.CENTER);

        VBox OpenMenuButton = new VBox();
        OpenMenuButton.getChildren().add(MenuOpenButton);

      OpenMenuButton.setStyle(
          "-fx-border-color: red;" +
              "-fx-border-width: 2px;"
      );
        this.getChildren().addAll(OpenMenuButton);
        this.setTranslateX(-900);
        this.setAlignment(Pos.CENTER_LEFT);
    }
}