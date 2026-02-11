package Run;

import Logic.WalkLogic;
import Pane.Mainwindow;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {
    static Mainwindow mainwindow=new Mainwindow();
    @Override
    public void start(Stage stage) throws Exception {

        StackPane stackPane=new StackPane();
        stackPane.getChildren().add(new ImageView(new Image(getClass().getResourceAsStream("/arena.png"))));
        stackPane.getChildren().add(mainwindow);
        Scene scene=new Scene(stackPane,1600,1000);
        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                if (keyEvent.getCode()== KeyCode.W) WalkLogic.w();
                if (keyEvent.getCode()== KeyCode.A) WalkLogic.a();
                if (keyEvent.getCode()== KeyCode.S) WalkLogic.s();
                if (keyEvent.getCode()== KeyCode.D) WalkLogic.d();
            }
        });
        stage.setScene(scene);
        stage.setTitle("BossFightLongProject");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
