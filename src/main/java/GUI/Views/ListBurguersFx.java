package GUI.Views;

import AbstractClasses.Burger;
import Classes.Burguer.BurgerRegistry;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import java.util.List;

/**
 * Classe responsável por apresentar uma janela
 * que lista todos os hambúrgueres guardados.
 * Cada hambúrguer é mostrado com os seus ingredientes e calorias.
 */
public class ListBurguersFx {

    /**
     * Inicia a janela que mostra a lista de hambúrgueres.
     *
     * @param stage palco onde a interface será apresentada.
     */
        public void start(Stage stage) {
            VBox layout = new VBox(10);
            layout.setPadding(new Insets(10));

            List<Burger> burgers = BurgerRegistry.getAllBurgers();

            for (Burger burger : burgers) {
                StringBuilder sb = new StringBuilder();
                sb.append("Ingredientes: ").append(burger.getItems()).append("\n");
                sb.append("Calorias: ").append(burger.getCalories()).append(" kcal\n");
                sb.append("-----------------------------------");

                Label burgerLabel = new Label(sb.toString());
                layout.getChildren().add(burgerLabel);
            }

            Button backBtn = new Button("Voltar");
            backBtn.setOnAction(e -> {
                stage.close();
            });

            layout.getChildren().add(backBtn);

            Scene scene = new Scene(layout, 300, 300);
            stage.setScene(scene);
            stage.setTitle("Lista de Hamburgueres Guardados");
            stage.show();
        }
    }

