package Classes;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;



public class AppStart extends Application {

    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 500.0;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        BorderPane root = new BorderPane();
        HBox hbox = addButtons(root); // passa root para podermos aceder à VBox depois
        VBox vbox = addTexts();

        root.setTop(hbox);
        root.setCenter(vbox);

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Exemplo");
        primaryStage.show();
    }

    private HBox addButtons(BorderPane root) {
        HBox hbox = new HBox();
        hbox.setPadding(new Insets(15, 12, 15, 12));
        hbox.setSpacing(10);
        hbox.setStyle("-fx-background-color: #336699;");

        // Botões com eventos
        hbox.getChildren().add(createButton("Vermelho", Color.RED, root));
        hbox.getChildren().add(createButton("Azul", Color.BLUE, root));

        return hbox;
    }

    private Button createButton(String texto, Color cor, BorderPane root) {
        Button btn = new Button(texto);
        return btn;
    }

    private VBox addTexts() {
        VBox vbox = new VBox();
        vbox.setPadding(new Insets(10));
        vbox.setSpacing(10);
        vbox.getChildren().addAll(
                createText("Fonte Serif", "Serif", 30),
                createText("Fonte SanSerif", "SanSerif", 50),
                createText("Fonte Monospaced", "Monospaced", 70)
        );
        return vbox;
    }

    private Text createText(String conteudo, String fonte, int tamanho) {
        Text text = new Text(conteudo);
        text.setFont(Font.font(fonte, tamanho));
        return text;
    }

}
