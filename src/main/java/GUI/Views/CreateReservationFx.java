package GUI.Views;

import Classes.Space.Reserve;
import GUI.MainScreenFx;
import Manager.RestManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;


public class CreateReservationFx {
    private VBox layout;
    private Label resultado;

    public CreateReservationFx(RestManager manager, MainScreenFx mainScreen) {
        layout = new VBox(15);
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
            finally {

            }
        });
        layout.getChildren().addAll(label, pessoasField, criarBtn, resultado);
    }
    public VBox getView(){
        return layout;
    }
}
