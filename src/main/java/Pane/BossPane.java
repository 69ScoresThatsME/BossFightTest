package Pane;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class BossPane extends MapPane {
    public BossPane() {
        walkable=false;
        getChildren().add(new ImageView(new Image(getClass().getResourceAsStream("/boss.png"))));
    }
}
