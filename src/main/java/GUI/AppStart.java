package GUI;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Classe principal que inicia a aplicação JavaFX.
 * Apresenta a ecrã inicial de configuração da aplicação,
 * onde o utilizador define parâmetros antes de avançar.
 */
public class AppStart extends Application {
    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 600.0;


    /**
     * Ponto de entrada da aplicação.
     * Invoca o método launch da classe Application para iniciar o JavaFX.
     *
     * @param args argumentos da linha de comandos (não utilizados)
     */
    public static void main(String[] args) {
        launch(args);
    }


    /**
     * Método chamado automaticamente após o lançamento da aplicação.
     * Inicializa a janela principal e apresenta a interface de configuração inicial.
     *
     * @param primaryStage palco principal da aplicação onde a cena é mostrada.
     */
    @Override
    public void start(Stage primaryStage) {

        ConfigScreenFx configScreen = new ConfigScreenFx(primaryStage);
        Scene scene = new Scene(configScreen.getView(),WINDOW_WIDTH , WINDOW_HEIGHT);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Configuração Inicial");
        primaryStage.show();
    }
}
