  package gui;

  import javafx.scene.control.Button;
  import javafx.scene.effect.Effect;
  import javafx.scene.image.ImageView;
  import javafx.scene.layout.Background;
  import javafx.scene.effect.ColorAdjust;
  import javafx.scene.effect.Blend;
  import javafx.scene.effect.BlendMode;
  import javafx.scene.effect.ColorInput;
  import javafx.scene.paint.Color;

  public class CustomImageButton extends Button
  {
    public CustomImageButton(String imagePath, double width, double height, Runnable action)
    {
      ImageView imageView = new ImageView(imagePath);
      imageView.setClip(null);
      imageView.setFitWidth(width);
      imageView.setFitHeight(height);
      imageView.setPreserveRatio(true);

      Blend blend = new Blend();
      blend.setMode(BlendMode.SRC_ATOP);

      blend.setTopInput(new ColorInput(0, 0, width, height, Color.PURPLE));

      imageView.setEffect(blend);


      // Set image as button a picture button
      this.setGraphic(imageView);

      // Remove default button appearance
      this.setBackground(Background.EMPTY);
      this.setFocusTraversable(false);

      // Hover effects
      this.setOnMouseEntered(e -> {
        this.setScaleX(1.2);
        this.setScaleY(1.2);
      });

      this.setOnMouseExited(e -> {
        this.setScaleX(1.0);
        this.setScaleY(1.0);
      });

      // Click effects
      this.setOnMousePressed(e -> {
        this.setScaleX(0.95);
        this.setScaleY(0.95);
      });

      this.setOnMouseReleased(e -> {
        this.setScaleX(1.0);
        this.setScaleY(1.0);
      });
    }
  }
