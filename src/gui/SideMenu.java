package gui;

import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

import java.awt.*;

public class SideMenu extends HBox
{
    private boolean menuopened = false;
    public SideMenu()
    {
        // VBox containing buttons
        VBox side_menu_buttons = new VBox(50);
        side_menu_buttons.setAlignment(Pos.CENTER_LEFT);

        CustomImageScalingButton button1 = new CustomImageScalingButton(
                "", 128, 128, 128, 0, 128, 128,
                () -> System.out.println("Button 1 pressed"));

        CustomImageScalingButton button2 = new CustomImageScalingButton(
                "", 128, 128, 128, 0, 128, 128,
                () -> System.out.println("Button 2 pressed"));

        CustomImageScalingButton button3 = new CustomImageScalingButton(
                "", 128, 128, 128, 0, 128, 128,
                () -> System.out.println("Button 3 pressed"));

        CustomImageScalingButton button4 = new CustomImageScalingButton(
                "", 128, 128, 128, 0, 128, 128,
                () -> System.out.println("Button 4 pressed"));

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
                                    }
                                    else
                                    {
                                        menuopened = true;
                                    }
                                    if (menuopened)
                                    {
                                        this.setTranslateX(100);
                                    }
                                    else
                                    {
                                        this.setTranslateX(-250);
                                    }
                                }
                );

        this.getChildren().add(MenuOpenButton);
        this.setTranslateX(-250);
    }
}