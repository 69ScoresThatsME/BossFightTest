package Pane.HPSP;

import Logic.HealthLogic;
import Logic.StaminaLogic;
import Pane.PointPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class HP extends PointPane {

    private Pane[] bars= new Pane[1000];

    public HP() {
        super();
        for (int i = 0; i < 1000; i++) {
            Pane p= new Pane();
            p.setPrefWidth(1);
            p.setPrefHeight(20);
            bars[i] = p;
            add(p, i, 0);
        }
    }

    @Override
    public void refresh() {
        int value=Math.min(HealthLogic.healthPoint,1000);
        for (int i=0;i<1000;i++) {
            if (i<value) bars[i].setBackground(new Background(new BackgroundFill(Color.WHITE,null,null)));
            else bars[i].setBackground(new Background(new BackgroundFill(Color.BLACK,null,null)));
        }
    }
}
