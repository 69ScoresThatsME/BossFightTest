package Pane;

import Logic.BossAttackLogic;
import Logic.WalkLogic;
import javafx.application.Platform;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

public class AttackArea extends GridPane {

    public static MapPane[][] mapPane= new MapPane[4][8];;


    public AttackArea() {
        setPrefHeight(800);
        for (int i=0;i<4;i++) {
            for (int j=0;j<8;j++) {
                mapPane[i][j]=new MapPane();
            }
        }
        refresh();

        //15,3
    }


    public void refresh() {

        getChildren().clear();
        for(int i=0;i<4;i++) {
            for (int j=0;j<8;j++) {
                add(mapPane[i][j],j,i);

            }
        }
    }

}
