package Pane;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public abstract class PointPane extends GridPane {


    public PointPane() {
        setPrefWidth(1000);
        setPrefHeight(20);
    }

    public abstract void refresh();

}
