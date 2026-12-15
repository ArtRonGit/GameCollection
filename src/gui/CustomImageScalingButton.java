package gui;

import javafx.scene.layout.Background;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class CustomImageScalingButton extends StackPane
{
  private static final String FALLBACK_IMAGE = "file:src/images/application/missing.png";

  private boolean showButtonOutline = false;
  private final ImageView imageView;

  public CustomImageScalingButton(String imagePath,
      double buttonwidth, double buttonheight,
      double buttonX, double buttonY,
      double imagewidth, double imageheight,
      Runnable action)
  {
    // This is to check if the picture is asigned, cause it was crashing without. assigns a missing picture.
    imageView = new ImageView(resolveImage(imagePath));

    // Image dimensions
    imageView.setFitWidth(imagewidth);
    imageView.setFitHeight(imageheight);
    imageView.setPreserveRatio(true);

    // image ignores mouse events
    imageView.setMouseTransparent(true);

    // Button dimensions
    Button button = new Button();
    button.setPrefSize(buttonwidth, buttonheight);
    button.setMinSize(buttonwidth, buttonheight);
    button.setMaxSize(buttonwidth, buttonheight);

    // Setting the position manually if needed
    button.setLayoutX(buttonX);
    button.setLayoutY(buttonY);
    button.setMouseTransparent(false);

    // This is if statement to show the button outline so we can position them correctly
    if (showButtonOutline)
    {
      button.setBackground(Background.EMPTY);
      button.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
    }
    else
    {
      button.setBackground(Background.EMPTY);
      button.setStyle("-fx-border-color: transparent;");
    }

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

  // Swap the displayed picture without changing the button itself
  public void setImage(String imagePath)
  {
    imageView.setImage(new Image(resolveImage(imagePath)));
  }

  private static String resolveImage(String imagePath)
  {
    return (imagePath == null || imagePath.isEmpty())
        ? FALLBACK_IMAGE
        : imagePath;
  }
}