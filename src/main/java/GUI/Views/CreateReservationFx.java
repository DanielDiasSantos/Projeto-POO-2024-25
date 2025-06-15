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
    //private VBox layout;
    //private Label resultado;

    private final RestManager manager;
    private VBox layout;

    public CreateReservationFx(RestManager manager, MainScreenFx mainScreen) {
        this.manager = manager;
        criarLayout();

//
//        Label label = new Label("Número de pessoas para a reserva:");
//        TextField pessoasField = new TextField();
//        pessoasField.setPromptText("ex: 4");
//
//        Button criarBtn = new Button("Criar Reserva");
//        Label resultado = new Label();
//
//        criarBtn.setOnAction(e -> {
//            try {
//                int pessoas = Integer.parseInt(pessoasField.getText());
//                Reserve reserva = manager.makeReservation(pessoas);
//                if (reserva != null) {
//                    resultado.setText("Reserva criada: " + reserva.getCode());
//                } else {
//                    resultado.setText("Falha na reserva.");
//                }
//            } catch (Exception ex) {
//                resultado.setText("Erro: " + ex.getMessage());
//            }
//            finally {
//
//            }
//        });
//        layout.getChildren().addAll(label, pessoasField, criarBtn, resultado);
    }
    public VBox getView(){
        return layout;
    }

    private void criarLayout(){
        layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Criar Reserva");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField clientNameInput = new TextField();
        clientNameInput.setPromptText("Nome do Cliente");

        TextField numPessoasInput = new TextField();
        numPessoasInput.setPromptText("Número de pessoas");

        Button reservarButton = new Button("Reservar");

        Label resultado = new Label();

        reservarButton.setOnAction(e -> {
            try {
                String clientName = clientNameInput.getText().trim();
                int numPessoas = Integer.parseInt(numPessoasInput.getText().trim());

                if (numPessoas <= 0) {
                    resultado.setText("O número deve ser maior que zero.");
                    return;
                }

                Reserve reserva = manager.makeReservation(clientName,numPessoas);
                if (reserva != null) {
                    resultado.setText("Reserva criada com sucesso! Código: " + reserva.getCode());
                } else {
                    resultado.setText("Não foi possível criar a reserva.");
                }

            } catch (NumberFormatException ex) {
                resultado.setText("Por favor, insira um número válido.");
            } catch (IllegalStateException ex) {
                resultado.setText("Erro: " + ex.getMessage());
            }

        });
        layout.getChildren().addAll(title, numPessoasInput, reservarButton, resultado);
    }
}
