// VM options to start application:
//   --module-path=${SWJ3_HOME}\lib\javafx-sdk-21.0.8\lib --add-modules=javafx.controls --enable-native-access=javafx.graphics

package swj3.threading;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;


class Util {

    public static void sleep(int millis) {
        try {
            Thread.sleep(millis);
        }
        catch (InterruptedException ex) {
        }
    }

    public static void wait(Object obj) {
        try {
            obj.wait();
        }
        catch (InterruptedException e) {
        }
    }
}




public class GUIThreadJavaFX extends Application {

    private Button            startButton;
    private ProgressIndicator progressIndicator;

    public static void main(String[] args) {
        launch(args);
    }

    private class Worker implements Runnable {
        public void run() {
            for (int i = 0; i <= 100; i++) {
                double progress = i / 100.0; // keine integerdivision machen
                progressIndicator.setProgress(progress);
                Platform.runLater(() -> progressIndicator.setProgress(progress));
                Util.sleep(100);
            }
            startButton.setDisable(false);
        }
    }



    @Override
    public void start(Stage primaryStage) throws Exception {
        // EVENT HANDLER FOR BUTTON
        String name = "worker";
        startButton.setOnAction(ev -> {
            this.startButton.setDisable(true); // das this ist auch effectivly final
            Thread.ofVirtual().name(name).start(new Worker());
            // in einem Lamda ausdruck müssen variablen zumindest effectivly final sein
            // d.h., dass sie nie geändert werden, oder direkt final sind
        }); // hier wird ein eventhandler erwartet



        progressIndicator = new ProgressIndicator(0);
        progressIndicator.setPadding(new Insets(15));
        progressIndicator.setMaxWidth(Double.MAX_VALUE);
        progressIndicator.setMaxHeight(Double.MAX_VALUE);

        startButton = new Button("Start");

        GridPane rootPane = new GridPane();
        rootPane.add(progressIndicator, 0, 0);
        rootPane.add(startButton, 0, 1);

        GridPane.setVgrow(progressIndicator, Priority.ALWAYS);
        GridPane.setHgrow(progressIndicator, Priority.ALWAYS);
        GridPane.setHalignment(startButton, HPos.CENTER);
        GridPane.setMargin(startButton, new Insets(0, 10, 10, 10));

        Scene scene = new Scene(rootPane, 200, 200);

        primaryStage.setScene(scene);
        primaryStage.setMinWidth(140);
        primaryStage.setMinHeight(160);
        primaryStage.setTitle("Thread Test");
        primaryStage.show();
    }
}