package Pane;

import Logic.WalkLogic;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class WalkAbleStatusPane extends Pane {

    public String can="/can.png";
    public String cant="/cant.png";
    public String exhaust="/exhaust.png";
    public static ImageView img;

    public WalkAbleStatusPane() {
        setPrefSize(100,100);
    }

    public void red(){
        getChildren().clear();
        img = new ImageView(new Image(getClass().getResourceAsStream(cant)));
        getChildren().add(img);
    }

    public void green(){
        getChildren().clear();
        img = new ImageView(new Image(getClass().getResourceAsStream(can)));
        getChildren().add(img);
    }

    public void exhaust() {
        getChildren().clear();
        img = new ImageView(new Image(getClass().getResourceAsStream(exhaust)));
        getChildren().add(img);
    }
}
