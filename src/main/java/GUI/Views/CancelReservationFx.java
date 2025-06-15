package GUI.Views;

import GUI.MainScreenFx;
import Manager.RestManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class CancelReservationFx {
    private final RestManager manager;
    private VBox layout;

    public CancelReservationFx(RestManager manager, MainScreenFx mainScreen) {
        this.manager = manager;
        criarLayout();
    }

    private void criarLayout() {
        layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label title = new Label("Cancelar Reserva");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField codeInput = new TextField();
        codeInput.setPromptText("Código da Reserva");

        Button cancelButton = new Button("Cancelar Reserva");

        Label resultado = new Label();

        cancelButton.setOnAction(e -> {
            String code = codeInput.getText().trim();
            if (code.isEmpty()) {
                resultado.setText("Por favor, insira um código.");
                return;
            }

            boolean sucesso = manager.cancelReservation(code);
            if (sucesso) {
                resultado.setText("Reserva cancelada com sucesso.");
            } else {
                resultado.setText("Código inválido ou reserva não encontrada.");
            }
        });

        layout.getChildren().addAll(title, codeInput, cancelButton, resultado);
    }

    public Parent getView() {
        return layout;
    }
}
