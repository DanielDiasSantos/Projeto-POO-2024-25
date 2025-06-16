package GUI.Views;

import Classes.Beverage.BeverageRegistry;
import Classes.Beverage.Juice;
import Classes.Beverage.Soda;
import Classes.Beverage.Water;
import Enums.Flavor;
import Interfaces.Beverage;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Interface gráfica para criar bebidas.
 * Permite ao utilizador escolher um tipo de bebida
 * e adicioná-la ao registo de bebidas criadas.
 */
public class CreateBeverageFX extends Application {

    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 600.0;
    private ComboBox<String> comboBox;
    private Label statusLabel;

    /**
     * Inicia a interface gráfica da criação de bebidas.
     *
     * @param stage palco onde a interface será mostrada.
     */
    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        VBox centerBox = new VBox(10);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(10));
        root.setCenter(centerBox);


        //logo
        ImageView logoView = new ImageView();
        try {
            Image logo = new Image("imagens/digitalBurgerLogo.png");
            logoView.setImage(logo);
            logoView.setFitWidth(400);
            logoView.setPreserveRatio(true);
        } catch (Exception e) {
            System.out.println("erro ao carregar logo");
        }

        Label title = new Label("Escolha a bebida: ");
        comboBox = new ComboBox<>();
        comboBox.getItems().addAll("Juice","Lite Soda Limão","Lite Soda Laranja","Soda Limão","Soda Laranja", "Water" );
        comboBox.setPromptText("Selecione uma bebida");

        statusLabel = new Label();

        HBox buttons = new HBox(10);
        Button exitBtn = new Button("Voltar");
        Button confirmBtn = new Button("Confirmar");
        confirmBtn.setDisable(true);

        comboBox.setOnAction(event -> {
            String selected = comboBox.getValue();
            confirmBtn.setDisable(selected == null || selected.isEmpty());
        });

        buttons.getChildren().addAll(exitBtn, confirmBtn);
        centerBox.getChildren().addAll(logoView, title, comboBox, buttons, statusLabel);

        exitBtn.setOnAction(e -> stage.close());
        confirmBtn.setOnAction(e -> createBeverage());


        buttons.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        stage.setTitle("Criar Bebida");
        stage.setScene(scene);
        stage.show();
    }


    /**
     * Cria a bebida selecionada e adiciona ao registo de bebidas.
     * Atualiza o estado para informar o utilizador.
     */
    private void createBeverage() {
        String selected = comboBox.getValue();
        if(selected == null){
            return;
        }
        Beverage newBeverage = null;
        switch(selected){
            case "Juice":
                newBeverage = new Juice();
                break;
            case "Lite Soda Limão":
                newBeverage = new Soda(Flavor.LIMAO, true);
                break;
            case "Lite Soda Laranja":
                newBeverage = new Soda(Flavor.LARANJA, true);
                break;
            case "Soda Limão":
                newBeverage = new Soda(Flavor.LIMAO, false);
                break;
            case "Soda Laranja":
                newBeverage = new Soda(Flavor.LARANJA, false);
                break;
            case "Water":
                newBeverage = new Water();
                break;
        }

        BeverageRegistry.addBeverage(newBeverage);
        statusLabel.setText("Bebida \"" + selected + "\" criada com sucesso!");

    }
}


