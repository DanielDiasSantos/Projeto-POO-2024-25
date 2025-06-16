package GUI.Views;

import AbstractClasses.AbsBeverage;
import AbstractClasses.Burger;
import Classes.Beverage.BeverageRegistry;
import Classes.Burguer.BurgerRegistry;
import Interfaces.Beverage;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

/**
 * Classe responsável por apresentar uma janela
 * que lista todas as bebidas criadas.
 * Cada bebida é apresentada pelo seu nome.
 */
public class ListBeverageFx {

    /**
     * Apresenta a interface gráfica com a lista de bebidas criadas.
     * Caso não haja bebidas, informa o utilizador.
     *
     * @param stage palco onde a interface será mostrada.
     */
    public void start(Stage stage) {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        Label title = new Label("Bebidas Criadas:");
        layout.getChildren().add(title);

        List<Beverage> beverages = BeverageRegistry.getCreatedBeverages();

        int i = 0;
        if (beverages.isEmpty()) {
            layout.getChildren().add(new Label("Nenhuma bebida criada ainda."));
        } else {
            Label beverageInit = new Label("INICIO");
            layout.getChildren().add(beverageInit);
            for (Beverage b : beverages) {
                layout.getChildren().add(new Label(i + " - " + b.getName()));
                i++;
            }
            Label beverageFinal = new Label("FIM");
            layout.getChildren().addAll(beverageFinal);
        }

        Button backBtn = new Button("Voltar");
        backBtn.setOnAction(e -> {
            stage.close();
        });

        layout.getChildren().addAll(backBtn);

        Scene scene = new Scene(layout, 300, 300);
        stage.setScene(scene);
        stage.setTitle("Lista de Bebidas Guardados");
        stage.show();
    }
}
