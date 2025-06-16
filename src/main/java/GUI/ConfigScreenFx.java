package GUI;


import GUI.Views.ListBurguersFx;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import Manager.RestManager;

public class ConfigScreenFx {

    private VBox root;
    private TextField rowsField, colsField, capField;
    private Button continuarBtn;
    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 600.0;
    private RestManager manager;

    private final Stage stage;

    public ConfigScreenFx(Stage stage) {
        this.stage = stage;
        root = new VBox(30);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label titulo = new Label("Configuração Inicial");
        rowsField = new TextField();
        rowsField.setPromptText("Linhas (10-25)");

        colsField = new TextField();
        colsField.setPromptText("Colunas (5-20)");

        capField = new TextField();
        capField.setPromptText("Capacidade (>= 8 e par)");


        continuarBtn = new Button("Continuar");
        continuarBtn.setDisable(false);

        // Verificações
        rowsField.textProperty().addListener((obs, oldVal, newVal) -> validar());
        colsField.textProperty().addListener((obs, oldVal, newVal) -> validar());
        capField.textProperty().addListener((obs, oldVal, newVal) -> validar());
        validar();

        continuarBtn.setOnAction(e -> {
            try {
                int lin = rowsField.getText().isEmpty() ? 10 : Integer.parseInt(rowsField.getText());
                int col = colsField.getText().isEmpty() ? 15 : Integer.parseInt(colsField.getText());
                int cap = capField.getText().isEmpty() ? 8 : Integer.parseInt(capField.getText());

                manager = new RestManager(lin, col, cap);
                showWelcomePage();
            }
            catch (NumberFormatException exception){
                System.out.println("Valores invalidos.");
            }
        });

        root.getChildren().addAll(titulo, rowsField, colsField, capField, continuarBtn);
    }

    private void validar() {
        try {
            int lin = rowsField.getText().isEmpty() ? 10 : Integer.parseInt(rowsField.getText());
            int col = colsField.getText().isEmpty() ? 15 : Integer.parseInt(colsField.getText());
            int cap = capField.getText().isEmpty() ? 8 : Integer.parseInt(capField.getText());
            boolean valid = lin >= 10 && lin <= 25 && col >= 5 && col <= 20 && cap >= 8 && cap % 2 == 0;
            continuarBtn.setDisable(!valid);
            
        } catch (NumberFormatException e) {
            continuarBtn.setDisable(true);
        }
    }


    public Parent getView() {
        return root;
    }

    public void showWelcomePage() {

        MainScreenFx mainScreen = new MainScreenFx(manager, stage);
        Scene scene = new Scene(mainScreen.getRoot(), 1000, 600);

        stage.setScene(scene);
        stage.setTitle("Digital Burger - Restaurante");
        stage.show();
    }
}




