package gui;

import javafx.scene.layout.HBox;

public class M1AddGameMenu extends HBox
{
    public M1AddGameMenu()
    {
        CustomImageScalingButton buttonadd = new CustomImageScalingButton(
                "",
                300, 300,
                0, 0,
                300, 300,
                () -> System.out.println("I am a button")
        );
        CustomImageScalingButton buttonadd2 = new CustomImageScalingButton(
                "",
                300, 300,
                0, 0,
                300, 300,
                () -> System.out.println("I am a button")
        );

        // Add button to HBox
        getChildren().addAll(buttonadd,buttonadd2);
    }
}