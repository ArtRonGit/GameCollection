package gui;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

public class SideMenu extends HBox
{
    private boolean menuopened = false;

    public int menuState = 0;

    private UiCode uiCode;

    public SideMenu(UiCode uiCode)
    {
        this.uiCode = uiCode;
        // VBox containing buttons
        VBox side_menu_buttons = new VBox(70);
        side_menu_buttons.setAlignment(Pos.CENTER_LEFT);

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

        // Add VBox to StackPane
        this.getChildren().add(side_menu_buttons);
        this.setAlignment(Pos.CENTER_LEFT);

        // Toggle button
        CustomImageScalingButton MenuOpenButton =
                new CustomImageScalingButton(
                        "file:src/images/buttonOnTheSide.png",
                        100, 100,
                        50, 0,
                        300, 1000,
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
                                        this.setTranslateX(100);
                                    }
                                }
                );

        this.getChildren().add(MenuOpenButton);
        this.setTranslateX(-250);
    }
}