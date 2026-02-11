package Pane;

import Logic.BossAttackLogic;
import Logic.StaminaLogic;
import Logic.WalkLogic;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class Mainwindow extends VBox {

    public static MyBar myBar=new MyBar();
    public static BossArea bossArea=new BossArea();
    public static BossBar bossBar =new BossBar();
    public static AttackArea attackArea=new AttackArea();

    public Mainwindow() {
        StackPane dmgPly=new StackPane();
        dmgPly.getChildren().addAll(bossArea,attackArea);
        setPrefSize(1600,1000);
        getChildren().add(myBar);
        getChildren().add(dmgPly);
        getChildren().add(bossBar);
        BossAttackLogic.fighting();

    }



    //2/11/2026-795 line code
}
