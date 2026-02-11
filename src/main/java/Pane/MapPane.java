package Pane;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

public class MapPane extends StackPane {

    public boolean walkable;

    public MapPane(){
        walkable=true;
        setPrefSize(200,200);
//        getChildren().add(new ImageView(new Image(getClass().getResourceAsStream("/border.png"))));
    }

}
