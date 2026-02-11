package Logic;

import Pane.BossArea;
import Pane.MapPane;
import Pane.PlayerPane;
import Pane.Mainwindow;
import javafx.application.Platform;

import static Logic.StaminaLogic.consume;
import static Logic.StaminaLogic.stamina;

public abstract class WalkLogic {

    public static boolean walk = true;



    public static void w() {
        if (!walk) return;
        if (stamina==0)return;
        consume(140);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 8; j++) {
                if (BossArea.mapPane[i][j] instanceof PlayerPane) {
                    if (i - 1 >= 0) {
                        if (!BossArea.mapPane[i-1][j].walkable) return;
                        BossArea.mapPane[i - 1][j] = BossArea.mapPane[i][j];
                        BossArea.mapPane[i][j] = new MapPane();
                        break;
                    }
                }
            }
        }

        cant();
        Mainwindow.myBar.refresh();

        new Thread() {
            @Override
            public void run() {
                try {
                    sleep(500);
                    can();
                    Platform.runLater(() -> Mainwindow.myBar.refresh());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }.start();

        Mainwindow.bossArea.refresh();
    }

    public static void a() {
        if (!walk) return;
        if (stamina==0)return;
        consume(140);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 8; j++) {
                if (BossArea.mapPane[i][j] instanceof PlayerPane) {
                    if (j - 1 >= 0) {
                        if (!BossArea.mapPane[i][j-1].walkable) return;
                        BossArea.mapPane[i][j - 1] = BossArea.mapPane[i][j];
                        BossArea.mapPane[i][j] = new MapPane();
                        break;
                    }
                }
            }
        }

        cant();
        Mainwindow.myBar.refresh();

        new Thread() {
            @Override
            public void run() {
                try {
                    sleep(500);
                    can();
                    Platform.runLater(() -> Mainwindow.myBar.refresh());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }.start();

        Mainwindow.bossArea.refresh();
    }

    public static void s() {
        if (!walk) return;
        if (stamina==0)return;
        consume(140);

        for (int i = 3; i >= 0; i--) {
            for (int j = 0; j < 8; j++) {
                if (BossArea.mapPane[i][j] instanceof PlayerPane) {
                    if (i + 1 < 4) {
                        if (!BossArea.mapPane[i+1][j].walkable) return;
                        BossArea.mapPane[i + 1][j] = BossArea.mapPane[i][j];
                        BossArea.mapPane[i][j] = new MapPane();
                        break;
                    }
                }
            }
        }

        cant();
        Mainwindow.myBar.refresh();

        new Thread() {
            @Override
            public void run() {
                try {
                    sleep(500);
                    can();
                    Platform.runLater(() -> Mainwindow.myBar.refresh());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }.start();

        Mainwindow.bossArea.refresh();
    }

    public static void d() {
        if (!walk) return;
        if (stamina==0)return;
        consume(140);

        for (int i = 0; i < 4; i++) {
            for (int j = 7; j >= 0; j--) {
                if (BossArea.mapPane[i][j] instanceof PlayerPane) {
                    if (j + 1 < 8) {
                        if (!BossArea.mapPane[i][j+1].walkable) return;
                        BossArea.mapPane[i][j + 1] = BossArea.mapPane[i][j];
                        BossArea.mapPane[i][j] = new MapPane();
                        break;
                    }
                }
            }
        }

        cant();
        Mainwindow.myBar.refresh();

        new Thread() {
            @Override
            public void run() {
                try {
                    sleep(500);
                    can();
                    Platform.runLater(() -> Mainwindow.myBar.refresh());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }.start();

        Mainwindow.bossArea.refresh();
    }

    public static void can() {
        walk = true;
    }

    public static void cant() {
        walk = false;
    }


}
