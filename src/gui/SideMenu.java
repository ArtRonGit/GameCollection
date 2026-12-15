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
        VBox side_menu_buttons = new VBox(25);
        side_menu_buttons.setAlignment(Pos.CENTER_LEFT);
        this.setPickOnBounds(false);

        CustomImageScalingButton button1 = new CustomImageScalingButton(
                "file:src/images/application/librarymenu.png", 200, 200, 100, 0, 200, 200,
                () -> {
                    menuState = 0;
                    uiCode.updateMenu(menuState);
                    System.out.println("Menu state: " + menuState);
                });

        CustomImageScalingButton button2 = new CustomImageScalingButton(
                "file:src/images/application/addgame.png", 200, 200, 100, 0, 200, 200,
                () -> {
                    menuState = 1;
                    uiCode.updateMenu(menuState);
                    System.out.println("Menu state: " + menuState);
                });

        CustomImageScalingButton button3 = new CustomImageScalingButton(
                "file:src/images/application/profile.png", 200, 200, 100, 0, 200, 200,
                () -> {
                    menuState = 2;
                    uiCode.updateMenu(menuState);
                    System.out.println("Menu state: " + menuState);
                });

        CustomImageScalingButton button4 = new CustomImageScalingButton(
                "file:src/images/application/export.png", 200, 200, 100, 0, 200, 200,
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
        side_menu_buttons.setPadding(new Insets(0, 25, 0, 25));

        // Toggle button
        CustomImageScalingButton MenuOpenButton =
                new CustomImageScalingButton(
                        "file:src/images/application/buttonOnTheSide.png",
                        150, 350,
                        0, 0,
                        150, 1080,
                        () ->
                                {
                                    if (menuopened)
                                    {
                                        menuopened = false;
                                        this.setTranslateX(-250);
                                    }
                                    else
                                    {
                                        menuopened = true;
                                        this.setTranslateX(0);
                                    }
                                }
                );
        this.setTranslateX(-250);
        VBox OpenMenuButton = new VBox();
        OpenMenuButton.getChildren().add(MenuOpenButton);
        this.getChildren().addAll(OpenMenuButton);

    }
}