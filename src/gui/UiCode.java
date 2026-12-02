package gui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.TextField;
import javafx.scene.control.*;
import javafx.geometry.Insets;

public class UiCode extends Application
{
  private Scene scene;

  public void start(Stage window)
  {
    // Side menu
    StackPane side_menu = new StackPane();
    side_menu.setMaxWidth(600);
    side_menu.setTranslateX(-700);

    // VBox containing buttons
    VBox side_menu_buttons = new VBox(10);
    side_menu_buttons.setAlignment(Pos.CENTER_LEFT);

    CustomImageScalingButton button1 = new CustomImageScalingButton(
        "", 32, 32, 0, 0, 32, 32,
        () -> System.out.println("Button 1 pressed"));

    CustomImageScalingButton button2 = new CustomImageScalingButton(
        "", 32, 32, 0, 0, 32, 32,
        () -> System.out.println("Button 2 pressed"));

    CustomImageScalingButton button3 = new CustomImageScalingButton(
        "", 32, 32, 0, 0, 32, 32,
        () -> System.out.println("Button 3 pressed"));

    CustomImageScalingButton button4 = new CustomImageScalingButton(
        "", 32, 32, 0, 0, 32, 32,
        () -> System.out.println("Button 4 pressed"));

    side_menu_buttons.getChildren().addAll(
        button1, button2, button3, button4
    );

    // Add VBox to StackPane
    side_menu.getChildren().add(side_menu_buttons);
    side_menu.setAlignment(Pos.CENTER_LEFT);

    // Toggle button
    CustomImageScalingButton MenuOpenButton = new CustomImageScalingButton(
        "file:src/images/buttonOnTheSide.png",
        100, 100,
        0, 0,
        250, 1000,
        () ->
        {
          if (side_menu.getTranslateX() == -800)
          {
            side_menu.setTranslateX(-400);
          }
          else
          {
            side_menu.setTranslateX(-800);
          }
        }
    );

    // Add toggle button to StackPane
    side_menu.getChildren().add(MenuOpenButton);
    side_menu.setAlignment(MenuOpenButton, Pos.CENTER_LEFT);

    // Initial position
    side_menu.setTranslateX(-200);

    //middleguy
    Label xLabel = new Label("X: ");
    TextField xField = new TextField();
    xField.setPrefWidth(40);
    Label yLabel = new Label("Y: ");
    TextField yField = new TextField();
    yField.setPrefWidth(40);

    HBox xRow = new HBox(10);
    xRow.getChildren().addAll(xLabel, xField);

    HBox yRow = new HBox(10);
    yRow.getChildren().addAll(yLabel, yField);

    VBox middleguy = new VBox(10);
    middleguy.setAlignment(Pos.CENTER);
    middleguy.setPadding(new Insets(10, 20, 10, 250));
    middleguy.getChildren().addAll(xRow, yRow);

    //right guy
    Button btn1 = new Button("OK");
    Button btn2 = new Button("Cancel");
    Button btn3 = new Button("Clear");
    btn1.setMaxWidth(Double.MAX_VALUE);
    btn2.setMaxWidth(Double.MAX_VALUE);
    btn3.setMaxWidth(Double.MAX_VALUE);
    VBox button = new VBox(5);
    button.setAlignment(Pos.CENTER);

    middleguy.getChildren().addAll(btn1,btn2,btn3);

    // Everything box
    StackPane mainPane = new StackPane();
    mainPane.setMinSize(1280, 720);
    mainPane.setMaxSize(1600, 900);
    mainPane.setPadding(new Insets(0, 0, 0, 0));
    mainPane.getChildren().addAll(
        middleguy,
        side_menu
    );

    scene = new Scene(mainPane);

    window.setScene(scene);
    window.setResizable(true);
    window.show();
}
}