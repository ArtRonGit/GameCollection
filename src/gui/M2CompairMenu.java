package gui;

import javafx.scene.layout.HBox;

public class M2CompairMenu extends HBox
{

    public M2CompairMenu() {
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
        getChildren().addAll(buttonadd, buttonadd2,buttonadd3);
    }
}
