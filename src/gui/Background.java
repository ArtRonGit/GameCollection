package gui;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Interpolator;
import javafx.util.Duration;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.effect.GaussianBlur;

public class Background extends StackPane
{
    private ImageView buttons;
    private Timeline animation;

    public Background()
    {
        // Create the image
        buttons = new ImageView(new Image("file:src/images/application/playstationbuttons.png"));

        ImageView background = new ImageView(new Image("file:src/images/application/background.png"));

        // Soften the background so its not as distracting
        // Disabled: blurring the whole animated pane caused ~100% GPU usage
        // this.setEffect(new GaussianBlur(100));

        buttons.setFitWidth(1000);
        buttons.setFitHeight(1000);
        buttons.setPreserveRatio(true);
        // Add image to the Pane
        this.getChildren().addAll(background,buttons);

        createAnimation();
    }

    private void createAnimation()
    {
        // Start with no rotation
        buttons.setRotate(0);

        animation = new Timeline(
                new KeyFrame(
                        Duration.seconds(0),
                        new KeyValue(
                                buttons.translateXProperty(),
                                -1500
                        ),
                        new KeyValue(
                                buttons.rotateProperty(),
                                0
                        )
                ),

                new KeyFrame(
                        Duration.seconds(60),
                        new KeyValue(
                                buttons.translateXProperty(),
                                1500,
                                Interpolator.LINEAR
                        ),
                        new KeyValue(
                                buttons.rotateProperty(),
                                360,
                                Interpolator.LINEAR
                        )
                )
        );

        // Loop forever
        animation.setCycleCount(Timeline.INDEFINITE);

        animation.play();
    }
}