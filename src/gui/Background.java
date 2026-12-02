package gui;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Interpolator;
import javafx.util.Duration;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.Blend;
import javafx.scene.effect.ColorInput;
import javafx.scene.paint.Color;

import javax.swing.*;

public class Background extends StackPane
{
    private ImageView buttons;
    private Timeline animation;

    public Background()
    {
        // Create the image
        buttons = new ImageView(new Image("file:src/images/playstationbuttons.png"));

        ImageView background = new ImageView(new Image("file:src/images/background.png"));

        // Create a pink color layer
        ColorInput pink = new ColorInput(
                0, 0,
                1920, 1080,
                Color.HOTPINK
        );

        buttons.setFitWidth(1000);
        buttons.setFitHeight(1000);
        buttons.setPreserveRatio(true);
        // Add image to the Pane
        this.getChildren().addAll(background,buttons);

        // Create animation
        createAnimation();
    }

    private void createAnimation()
    {
        // Start on the left
        buttons.setTranslateX(-500);

        // Start with no rotation
        buttons.setRotate(0);

        animation = new Timeline(
                new KeyFrame(
                        Duration.seconds(0),
                        new KeyValue(
                                buttons.translateXProperty(),
                                -1000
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
                                1000,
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