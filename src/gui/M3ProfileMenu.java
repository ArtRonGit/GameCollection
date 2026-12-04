package gui;

import javafx.scene.layout.HBox;

public class M3ProfileMenu extends HBox
{
    public M3ProfileMenu()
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
        CustomImageScalingButton buttonadd3 = new CustomImageScalingButton(
                "",
                300, 300,
                0, 0,
                300, 300,
                () -> System.out.println("I am a button")
        );
        CustomImageScalingButton buttonadd4 = new CustomImageScalingButton(
                "",
                300, 300,
                0, 0,
                300, 300,
                () -> System.out.println("I am a button")
        );

        getChildren().addAll(buttonadd,buttonadd2,buttonadd3,buttonadd4);
    }
}
