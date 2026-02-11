package Pane;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class PlayerPane extends MapPane {

    public PlayerPane() {
        setPrefSize(100,100);
        getChildren().add(new ImageView(new Image(getClass().getResourceAsStream("/player.png"))));
    }
}
