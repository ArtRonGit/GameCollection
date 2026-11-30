package gui;

import javafx.scene.layout.Background;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class CustomImageScalingButton extends VBox
{
  public CustomImageScalingButton(String imagePath,
      double buttonwidth, double buttonheight,
      double buttonX, double buttonY,
      double imagewidth, double imageheight,

      Runnable action)
  {
    
    ImageView imageView = new ImageView(imagePath);

    // Image dimensions
    imageView.setFitWidth(imagewidth);
    imageView.setFitHeight(imageheight);
    imageView.setPreserveRatio(true);

    // Prevent image from intercepting mouse events
    imageView.setMouseTransparent(true);

    // Button dimensions
    Button button = new Button();
    button.setPrefSize(buttonwidth, buttonheight);
    button.setMinSize(buttonwidth, buttonheight);
    button.setMaxSize(buttonwidth, buttonheight);
    // Hide the default button
//    button.setBackground(Background.EMPTY);

    // Setting the position manually
    button.setLayoutX(buttonX);
    button.setLayoutY(buttonY);

    // Hover effects
    button.setOnMouseEntered(e ->
    {
      imageView.setScaleX(1.1);
      imageView.setScaleY(1.1);
    });

    button.setOnMouseExited(e ->
    {
      imageView.setScaleX(1);
      imageView.setScaleY(1);
    });

    // Click effects
    button.setOnMousePressed(e ->
    {
      imageView.setScaleX(0.95);
      imageView.setScaleY(0.95);
    });

    button.setOnMouseReleased(e ->
    {
      imageView.setScaleX(1.0);
      imageView.setScaleY(1.0);
    });

    // Button action
    button.setOnAction(e -> action.run());

    // Add elements
    getChildren().addAll(imageView, button);

    // Container dimensions
    setPrefSize(imagewidth, imageheight);
    setMinSize(imagewidth, imageheight);
    setMaxSize(imagewidth, imageheight);
  }
}