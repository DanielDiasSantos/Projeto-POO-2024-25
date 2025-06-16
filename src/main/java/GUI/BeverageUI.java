package GUI;

import AbstractClasses.AbsBeverage;
import Classes.Beverage.Juice;
import Classes.Beverage.Soda;
import Classes.Beverage.Water;
import Enums.Flavor;
import Manager.RestManager;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class BeverageUI {
    private final RestManager manager;
    private final HBox beverageRow;

    public BeverageUI(RestManager manager) {
        this.manager = manager;
        this.beverageRow = new HBox(10);
        beverageRow.setPadding(new Insets(10));
    }

    public Parent getView() {
        updateBeverageRow();

        // Componentes de seleção
        ComboBox<String> tipoBebida = new ComboBox<>();
        tipoBebida.getItems().addAll("Água", "Sumo", "Refrigerante");
        tipoBebida.setValue("Água");

        ComboBox<String> saborBox = new ComboBox<>();
        saborBox.getItems().addAll("Laranja", "Limão");
        saborBox.setDisable(true);

        CheckBox dietCheck = new CheckBox("Diet");
        dietCheck.setDisable(true);

        tipoBebida.setOnAction(e -> {
            String tipo = tipoBebida.getValue();
            saborBox.setDisable(!tipo.equals("Refrigerante"));
            dietCheck.setDisable(!tipo.equals("Refrigerante"));
        });

        Button adicionar = new Button("Adicionar Bebida");
        adicionar.setOnAction(e -> {
            try {
                AbsBeverage b = switch (tipoBebida.getValue()) {
                    case "Água" -> new Water();
                    case "Sumo" -> new Juice();
                    case "Refrigerante" -> {
                        Flavor sabor = saborBox.getValue().equals("Laranja") ? Flavor.LARANJA : Flavor.LIMAO;
                        yield new Soda(sabor, dietCheck.isSelected());
                    }
                    default -> throw new IllegalStateException("Tipo inválido");
                };
                manager.addBeverage(b);
                updateBeverageRow();
            } catch (Exception ex) {
                showError("Erro ao adicionar bebida: " + ex.getMessage());
            }
        });

        Button servir = new Button("Servir Bebida");
        servir.setOnAction(e -> {
            try {
                AbsBeverage b = manager.serveBeverage();
                showInfo("Servida", b.getName());
                updateBeverageRow();
            } catch (Exception ex) {
                showError("Tapete vazio.");
            }
        });

        Button proxima = new Button("Ver Próxima");
        proxima.setOnAction(e -> {
            AbsBeverage[] bebidas = manager.getBeveragesSnapshot();
            int front = manager.getBeverageFrontIndex();
            AbsBeverage b = bebidas[front];
            showInfo("Próxima bebida", b == null ? "Nenhuma bebida no tapete." : b.getName());
        });

        VBox controlos = new VBox(10, new Label("Tipo:"), tipoBebida, new Label("Sabor:"), saborBox, dietCheck, adicionar, servir, proxima);
        controlos.setPadding(new Insets(10));

        VBox layout = new VBox(15, new Label("Tapete de Bebidas"), beverageRow, controlos);
        layout.setPadding(new Insets(15));
        return layout;
    }

    private void updateBeverageRow() {
        beverageRow.getChildren().clear();
        AbsBeverage[] queue = manager.getBeveragesSnapshot();
        int front = manager.getBeverageFrontIndex();
        int rear = manager.getBeverageRearIndex();

        for (int i = 0; i < queue.length; i++) {
            Label slot = new Label();
            slot.setMinSize(70, 70);
            slot.setStyle("-fx-border-color: black; -fx-alignment: center; -fx-padding: 5;");

            AbsBeverage b = queue[i];
            if (b == null) {
                slot.setText("Vazio");
                slot.setStyle(slot.getStyle() + " -fx-background-color: white;");
            } else {
                slot.setText(b.getName());
                if (i == front) {
                    slot.setStyle(slot.getStyle() + " -fx-background-color: lightgreen;");
                } else if (i == rear) {
                    slot.setStyle(slot.getStyle() + " -fx-background-color: tomato;");
                } else {
                    slot.setStyle(slot.getStyle() + " -fx-background-color: lightblue;");
                }
            }
            beverageRow.getChildren().add(slot);
        }
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg);
        alert.showAndWait();
    }

    private void showInfo(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
