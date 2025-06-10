package Classes;

import AbstractClasses.Burger;
import Enums.Ingredient;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class BurgerBuilderFX extends Application {

    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 600.0;
    private Burger burger;

    private VBox centerBox; // mostra camadas
    private Label infoLabel;
    private Label statusLabel;

    public BurgerBuilderFX(Burger burger) {
        this.burger = burger;
    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Painel central com camadas
        centerBox = new VBox(5);
        centerBox.setStyle("-fx-border-color: black; -fx-padding: 10;");
        updateBurgerView();
        root.setCenter(centerBox);


        // Painel lateral com informações
        VBox rightBox = new VBox(10);
        rightBox.setPadding(new Insets(10));
        infoLabel = new Label();
        statusLabel = new Label();
        updateInfo();
        rightBox.getChildren().addAll(new Text("Informações:"), infoLabel, statusLabel);
        root.setRight(rightBox);


        // Botões
        HBox bottomBox = new HBox(10);
        bottomBox.setPadding(new Insets(10));

        Button addBtn = new Button("Adicionar Ingrediente");
        Button removeBtn = new Button("Remover Meio");
        Button substituteBtn = new Button("Substituir Meio");
        Button exitBtn = new Button("Voltar");
        bottomBox.getChildren().addAll(addBtn, removeBtn, substituteBtn, exitBtn);
        root.setBottom(bottomBox);


        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.setTitle("burguer builder");
        primaryStage.show();

    }




    //----------------------------------------------------------------------------
    //falta aqui o addButton.setOnAction...
    //----------------------------------------------------------------------------



    private void updateBurgerView() {
        centerBox.getChildren().clear();
        for (Ingredient ing : burger.getItems()) {
            Label layerLabel = new Label(ing.toString());
            layerLabel.setStyle("-fx-background-color: lightyellow; -fx-padding: 5; -fx-border-color: gray;");
            centerBox.getChildren().add(0, layerLabel); // adicionar de baixo pra cima
        }
    }

    private void updateInfo() {
        infoLabel.setText(String.format(
                "Calorias: %dkcal\nCamadas: %d\nIngredientes únicos: %d",
                burger.getCalories(), burger.getTotalLayers(), burger.getDistinctItems().size()
        ));
    }

}
