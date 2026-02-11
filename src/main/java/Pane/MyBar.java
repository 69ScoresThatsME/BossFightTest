package Pane;

import Logic.StaminaLogic;
import Logic.WalkLogic;
import Pane.HPSP.HP;
import Pane.HPSP.SP;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.security.PublicKey;

import static Logic.WalkLogic.walk;

public class MyBar extends GridPane {

    public static Pane[] status=new Pane[4];
    public static PointPane hp;
    public static PointPane sp;

    public MyBar() {
        setPrefHeight(100);

        status[0]=new Pane();
        status[0].getChildren().add(new ImageView(new Image(getClass().getResourceAsStream("/icon.png"))));
        status[1]=new GridPane();
        status[1].setPrefHeight(100);
        status[1].setPrefWidth(1000);

        hp=new HP();
        sp=new SP();

        for (int i=0;i<5;i++) {
            if (i==1) {
                StackPane hpTexture=new StackPane();
                hpTexture.getChildren().add(hp);
                hpTexture.getChildren().add(new ImageView(new Image(getClass().getResourceAsStream("/hp.png"))));
                ((GridPane) status[1]).add(hpTexture, 0, i);

            }
            else if (i==3) {
                StackPane spTexture=new StackPane();
                spTexture.getChildren().add(sp);
                spTexture.getChildren().add(new ImageView(new Image(getClass().getResourceAsStream("/sp.png"))));
                ((GridPane) status[1]).add(spTexture, 0, i);
            }
            else {
                GridPane temp=new GridPane();
                temp.setPrefHeight(20);
                temp.setPrefWidth(1000);
                ((GridPane) status[1]).add(temp, 0, i);
            }
        }


        status[2]=new Pane(); status[2].setPrefWidth(400);
        status[3]=new WalkAbleStatusPane();
        refresh();

        Thread regen= new Thread() {
            @Override
            public void run() {
                while (true) {
                    try {
                        hp.refresh();
                        sp.refresh();
                        sleep(8);
                        if (walk&&StaminaLogic.stamina<1000) {
                            StaminaLogic.stamina+=1;
                        }
                        if (StaminaLogic.stamina>1000) StaminaLogic.stamina=1000;
                        if (StaminaLogic.stamina==0) {
                            sp.refresh();
                            walk=false;
                            Platform.runLater(()->refresh());
                            sleep(2000);
                            walk=true;
                            StaminaLogic.stamina=1;
                            Platform.runLater(()->refresh());
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };
        regen.start();

        Thread hpNow=new Thread() {
            @Override
            public void run() {
                while (true) {
                    try {
                        hp.refresh();
                        sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };
        hpNow.start();


    }

    public void refresh() {

        if (walk&&StaminaLogic.stamina>0) {
            ((WalkAbleStatusPane) status[3]).green();
        } else if (StaminaLogic.stamina==0) {
            ((WalkAbleStatusPane) status[3]).exhaust();
        } else {
            ((WalkAbleStatusPane) status[3]).red();
        }

        getChildren().clear();
        for (int i=0;i<4;i++) {
            add(status[i],i,0);
        }
    }
}
