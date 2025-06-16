package GUI;

import AbstractClasses.Burger;
import Classes.Burguer.BurgerRegistry;
import Enums.Ingredient;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import Classes.Burguer.VeggieBurger;

import java.util.stream.Collectors;

/**
 * Interface gráfica para a construção de um hambúrguer personalizado.
 * Permite ao utilizador adicionar, remover ou substituir ingredientes
 * de um hambúrguer, visualizando em tempo real as alterações feitas.
 * Oferece ainda a possibilidade de guardar o hambúrguer criado no registo.
 */
public class BurgerBuilderFX extends Application {

    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 600.0;
    private Burger burger;

    private VBox centerBox; // mostra camadas
    private Label infoLabel;
    private Label statusLabel;


    /**
     * Construtor que recebe o hambúrguer a ser personalizado.
     *
     * @param burger Hambúrguer inicial para construir/modificar.
     */
    public BurgerBuilderFX(Burger burger) {
        this.burger = burger;
    }

    /**
     * Inicia a interface gráfica para edição do hambúrguer.
     * Define toda a estrutura da janela, incluindo visualização,
     * botões de ação e pop-ups para gerir ingredientes.
     *
     * @param primaryStage Palco principal da aplicação.
     */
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
        addBtn.setOnAction(e -> addIngredientPopUp());


        Button removeBtn = new Button("Remover Ingrediente");
        removeBtn.setOnAction(e -> removeIngredientPopUp());

        Button substituteBtn = new Button("Substituir Ingrediente");
        substituteBtn.setOnAction(e -> substituteBtnPopUp());

        Button exitBtn = new Button("Voltar");
        exitBtn.setOnAction(e -> {
            Stage stage = (Stage) exitBtn.getScene().getWindow();
            stage.close();
        });

        Button confirmBurgerBtn = new Button("Guardar");
        confirmBurgerBtn.setOnAction(e -> {
            Burger currentBurger = burger.copy();
            BurgerRegistry.addBurger(currentBurger);
            Stage stage = (Stage) confirmBurgerBtn.getScene().getWindow();
            stage.close();
        });


        bottomBox.getChildren().addAll(addBtn, removeBtn, substituteBtn, exitBtn, confirmBurgerBtn);
        root.setBottom(bottomBox);


        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.setTitle("burguer builder");
        primaryStage.show();

    }




    //--------------------------------Adicionar Ingrediente-------------------------------------------


    /**
     * Mostra um pop-up para adicionar um ingrediente ao hambúrguer.
     * No caso de um VeggieBurger, filtra os ingredientes proibidos.
     * Atualiza a visualização e as informações após a adição.
     */
    private void addIngredientPopUp(){
        Stage popup = new Stage();
        popup.setTitle("Adicionar Ingrediente");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));

        Label label = new Label("Escolhe um ingrediente:");
        ComboBox<Ingredient> ingredientComboBox = new ComboBox<>();

        if (burger instanceof VeggieBurger) {
            ingredientComboBox.getItems().addAll(
                    java.util.Arrays.stream(Ingredient.values())
                            .filter(i -> !VeggieBurger.isForbidden(i))
                            .toList());
        } else {
            ingredientComboBox.getItems().addAll(Ingredient.values());
        }
        ingredientComboBox.setPromptText("Selecionar...");


        Button confirmarButton = new Button("Confirmar");
        confirmarButton.setOnAction(e -> {
            Ingredient selected = ingredientComboBox.getValue();
            if (selected != null) {
                try {
                    burger.add(selected);
                    System.out.println("Hamburguer atual: " + burger);
                    updateBurgerView();
                    updateInfo();
                    statusLabel.setText("Ingrediente adicionado com sucesso!");
                } catch (Exception ex) {
                    statusLabel.setText("Erro ao adicionar ingrediente: " + ex.getMessage());
                    System.out.println("Erro ao adicionar: " + ex.getMessage());
                } finally {
                    popup.close();
                }
            }
        });

        layout.getChildren().addAll(label, ingredientComboBox, confirmarButton);

        Scene scene = new Scene(layout, 300, 200);
        popup.setScene(scene);
        popup.show();

    }

    //----------------------------------------------------------------------------


    //---------------------------Remover Ingrediente------------------------------

    /**
     * Mostra um pop-up para remover um ingrediente existente do hambúrguer,
     * excluindo os ingredientes base obrigatórios como pão e carne.
     * Atualiza a visualização e as informações após a remoção.
     */
    private void removeIngredientPopUp(){
        Stage popup = new Stage();
        popup.setTitle("Remover Ingrediente");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));

        Label label = new Label("Escolhe um ingrediente:");
        ComboBox<Ingredient> ingredientComboBox = new ComboBox<>();
        ingredientComboBox.getItems().addAll(burger.getDistinctItems().stream()
                .filter(ing -> ing != Ingredient.PAO && ing != Ingredient.CARNE)
                .collect(Collectors.toSet()));
        ingredientComboBox.setPromptText("Selecionar...");


        Button confirmarButton = new Button("Confirmar");
        confirmarButton.setOnAction(e -> {
            Ingredient selected = ingredientComboBox.getValue();
            if (selected != null) {
                try {
                    burger.remove(selected);
                    System.out.println("Hamburguer atual: " + burger);
                    updateBurgerView();
                    updateInfo();
                    statusLabel.setText("Ingrediente removido com sucesso!");
                } catch (Exception ex) {
                    statusLabel.setText("Erro ao remover ingrediente: " + ex.getMessage());
                    System.out.println("Erro ao remover: " + ex.getMessage());
                } finally {
                    popup.close();
                }
            }
        });

        layout.getChildren().addAll(label, ingredientComboBox, confirmarButton);

        Scene scene = new Scene(layout, 300, 200);
        popup.setScene(scene);
        popup.show();

    }


    //----------------------------------------------------------------------------


    //---------------------------Subestituir Ingrediente------------------------------

    /**
     * Mostra um pop-up para substituir um ingrediente por outro.
     * Considera restrições para VeggieBurger na seleção do novo ingrediente.
     * Atualiza a visualização e as informações após a substituição.
     */
    private void substituteBtnPopUp(){
        Stage popup = new Stage();
        popup.setTitle("Subestituir Ingrediente");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));

        Label label1 = new Label("Escolhe um ingrediente:");
        ComboBox<Ingredient> currentIngredientComboBox = new ComboBox<>();
        currentIngredientComboBox.getItems().addAll(burger.getDistinctItems().stream()
                .filter(ing -> ing != Ingredient.PAO && ing != Ingredient.CARNE)
                .collect(Collectors.toSet()));
        currentIngredientComboBox.setPromptText("Selecionar...");


        Label label2 = new Label("Subestituir por que ingrediente:");
        ComboBox<Ingredient> newIngredientComboBox = new ComboBox<>();
        if (burger instanceof VeggieBurger) {
            newIngredientComboBox.getItems().addAll(
                    java.util.Arrays.stream(Ingredient.values())
                            .filter(i -> !VeggieBurger.isForbidden(i))
                            .toList());
        } else {
            newIngredientComboBox.getItems().addAll(Ingredient.values());
        }

        Button confirmarButton = new Button("Confirmar");
        confirmarButton.setOnAction(e -> {
            Ingredient selected = currentIngredientComboBox.getValue();
            Ingredient newSelected = newIngredientComboBox.getValue();
            if (selected != null) {
                try {
                    burger.replace(selected, newSelected);
                    System.out.println("Hamburguer atual: " + burger);
                    updateBurgerView();
                    updateInfo();
                    statusLabel.setText("Ingrediente subestituido com sucesso!");
                } catch (Exception ex) {
                    statusLabel.setText("Erro ao subestituir ingrediente: " + ex.getMessage());
                    System.out.println("Erro ao subestituir: " + ex.getMessage());
                } finally {
                    popup.close();
                }
            }
        });

        layout.getChildren().addAll(label1,label2, currentIngredientComboBox, newIngredientComboBox, confirmarButton);

        Scene scene = new Scene(layout, 300, 200);
        popup.setScene(scene);
        popup.show();

    }


    //----------------------------------------------------------------------------

    /**
     * Atualiza a visualização central da janela com as camadas atuais do hambúrguer,
     * mostrando os ingredientes em ordem da base para o topo.
     */
    private void updateBurgerView() {
        centerBox.getChildren().clear();
        for (Ingredient ing : burger.getItems()) {
            Label layerLabel = new Label(ing.toString());
            layerLabel.setStyle("-fx-background-color: lightyellow; -fx-padding: 5; -fx-border-color: gray;");
            centerBox.getChildren().add(0, layerLabel); // adicionar de baixo pra cima
        }
    }

    /**
     * Atualiza a informação exibida na secção lateral, mostrando
     * calorias totais, número de camadas e ingredientes distintos do hambúrguer.
     */
    private void updateInfo() {
        infoLabel.setText(String.format(
                "Calorias: %dkcal\nCamadas: %d\nIngredientes únicos: %d",
                burger.getCalories(), burger.getTotalLayers(), burger.getDistinctItems().size()
        ));
    }

}
