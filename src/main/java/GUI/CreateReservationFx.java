package GUI;

import Classes.Space.Reserve;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class CreateReservationFx {


    public void start(Stage parentStage) {
        Stage stage = new Stage();

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Text title = new Text("Nova Reserva");
        title.setFont(Font.font(20));

        Label label = new Label("Número de pessoas:");
        TextField field = new TextField();
        Button btnConfirmar = new Button("Reservar");

        Label result = new Label();

        btnConfirmar.setOnAction(e -> {
           /* try {
                int numPessoas = Integer.parseInt(field.getText());
                Reserve reserva = manager.makeReservation(numPessoas);
                result.setText("Reserva criada: " + reserva.getCode());
            } catch (Exception ex) {
                result.setText("Erro: " + ex.getMessage());
            }*/
        });

        layout.getChildren().addAll(title, label, field, btnConfirmar, result);
        stage.setScene(new Scene(layout, 300, 250));
        stage.setTitle("Criar Reserva");
        stage.initOwner(parentStage);
        stage.show();
    }
}
