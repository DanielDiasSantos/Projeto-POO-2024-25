package GUI;

import Classes.Space.Reserve;
import Manager.RestManager;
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

    public CreateReservationFx(RestManager manager) {
        Stage stage = new Stage();
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label label = new Label("Número de pessoas para a reserva:");
        TextField pessoasField = new TextField();
        pessoasField.setPromptText("ex: 4");

        Button criarBtn = new Button("Criar Reserva");
        Label resultado = new Label();

        criarBtn.setOnAction(e -> {
            try {
                int pessoas = Integer.parseInt(pessoasField.getText());
                Reserve reserva = manager.makeReservation(pessoas);
                if (reserva != null) {
                    resultado.setText("Reserva criada: " + reserva.getCode());
                } else {
                    resultado.setText("Falha na reserva.");
                }
            } catch (Exception ex) {
                resultado.setText("Erro: " + ex.getMessage());
            }
            stage.close();
        });

        layout.getChildren().addAll(label, pessoasField, criarBtn, resultado);

        Scene scene = new Scene(layout, 400, 200);
        stage.setScene(scene);
        stage.setTitle("Criar Reserva");
        stage.show();
    }
}
