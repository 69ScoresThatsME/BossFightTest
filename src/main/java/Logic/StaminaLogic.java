package Logic;

import Pane.MyBar;
import javafx.application.Platform;

import static Logic.WalkLogic.walk;

public abstract class StaminaLogic {

    public static int stamina=1000;

    public static boolean consume(int amount) {
        if (stamina>=0) {
            stamina=Math.max(stamina-amount,0);
            return true;
        } else return false;
    }

}
