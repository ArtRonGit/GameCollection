package gui;

import javafx.scene.layout.HBox;

public class M0LibraryMenu extends HBox
{
    public M0LibraryMenu()
    {
        CustomImageScalingButton buttonadd = new CustomImageScalingButton(
                "",
                300, 300,
                0, 0,
                300, 300,
                () -> System.out.println("I am a button")
        );
        getChildren().addAll(buttonadd);
    }

}
