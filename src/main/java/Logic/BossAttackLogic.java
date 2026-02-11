package Logic;

import Pane.*;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.util.concurrent.ThreadLocalRandom;

public abstract class BossAttackLogic {


    public static void attack(int amount,int i,int j) {
        if (!(BossArea.mapPane[i][j] instanceof PlayerPane)) return;
        HealthLogic.healthPoint-=amount;
        if (HealthLogic.healthPoint<0) HealthLogic.healthPoint=0;
    }


    public static void dripStoneAttack() {
        for (int i=0;i<4;i++) {
            for (int j=0;j<8;j++) {
                if (BossArea.mapPane[i][j] instanceof PlayerPane) {
                    final int ii=i,jj=j;
                    Thread thread=new Thread() {
                        @Override
                        public void run() {
                            try {
                                Platform.runLater(()->{
                                    AttackArea.mapPane[ii][jj].getChildren().add(
                                            new ImageView(new Image(getClass().getResourceAsStream("/attackhint.png")))
                                    );
                                });
                                sleep(500);
                                Platform.runLater(()->{
                                    AttackArea.mapPane[ii][jj].getChildren().removeIf(node -> node instanceof ImageView);
                                    AttackArea.mapPane[ii][jj].getChildren().add(
                                            new ImageView(new Image(getClass().getResourceAsStream("/dripstone.png")))
                                    );
                                });
                                attack(300,ii,jj);
                                sleep(500);
                                Platform.runLater(()->{
                                    AttackArea.mapPane[ii][jj].getChildren().removeIf(node -> node instanceof ImageView);});



                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    };
                    thread.start();

                }
            }
        }
    }

    public static void walk() {
        int ib=0,jb=0,ip=0,jp=0;
        for (int i=0;i<4;i++) {
            for (int j=0;j<8;j++) {
                if (BossArea.mapPane[i][j] instanceof BossPane){ib=i;jb=j;}
                if (BossArea.mapPane[i][j] instanceof PlayerPane){ip=i;jp=j;}
            }
        }

        int r=ip-ib,c=jp-jb;
        if (Math.abs(r)>Math.abs(c)) {
            if (r>0&&ib<3) {
                if (BossArea.mapPane[ib+1][jb] instanceof PlayerPane) return;
                BossArea.mapPane[ib][jb]=new MapPane();
                BossArea.mapPane[ib+1][jb]=new BossPane();
            } else if (r<0&&ib>0) {
                if (BossArea.mapPane[ib-1][jb] instanceof PlayerPane) return;
                BossArea.mapPane[ib][jb]=new MapPane();
                BossArea.mapPane[ib-1][jb]=new BossPane();
            }
        } else {
            if (c>0&&jb<7) {
                if (BossArea.mapPane[ib][jb+1] instanceof PlayerPane) return;
                BossArea.mapPane[ib][jb]=new MapPane();
                BossArea.mapPane[ib][jb+1]=new BossPane();
            } else if (r<0&&jb>0) {
                if (BossArea.mapPane[ib][jb-1] instanceof PlayerPane) return;
                BossArea.mapPane[ib][jb]=new MapPane();
                BossArea.mapPane[ib][jb-1]=new BossPane();
            }
        }
        Mainwindow.bossArea.refresh();
    }

    public static void fighting() {
        Thread fight=new Thread() {
            @Override
            public void run() {

                try {
                    int w=1;
                    while (true) {
                        sleep(ThreadLocalRandom.current().nextInt(700, 2500));
                        dripStoneAttack();
                        if (w%3==0) Platform.runLater(()->walk());
                        w++;
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        fight.start();

    }


}