package GUI;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppStart extends Application {
    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 600.0;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        ConfigScreenFx configScreen = new ConfigScreenFx(primaryStage);
        Scene scene = new Scene(configScreen.getView(),WINDOW_WIDTH , WINDOW_HEIGHT);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Configuração Inicial");
        primaryStage.show();
    }
}
