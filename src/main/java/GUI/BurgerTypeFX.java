package GUI;

import AbstractClasses.Burger;
import Classes.Burguer.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Interface gráfica para seleção do tipo de hambúrguer.
 * Permite ao utilizador escolher o tipo de hambúrguer a criar e abre a interface
 * de construção do hambúrguer selecionado.
 */
public class BurgerTypeFX {

    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 600.0;


    /**
     * Abre uma janela modal para seleção do tipo de hambúrguer.
     * Após seleção, inicia a construção do hambúrguer escolhido.
     *
     * @param primaryStage Janela principal da aplicação que será pai da janela modal.
     */
    public static void showBurgerTypeWindow(Stage primaryStage) {
        Stage burgerTypeStage = new Stage();
        burgerTypeStage.initModality(Modality.APPLICATION_MODAL);
        burgerTypeStage.initOwner(primaryStage);
        burgerTypeStage.setTitle("Selecionar Tipo de Hambúrguer");

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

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

        //tipos de burgers---------------------------------
        ComboBox<String> burgerTypeComboBox = new ComboBox<>();
        burgerTypeComboBox.getItems().addAll("Big Burger", "Cheese Burger", "Extra Burger", "Simple Burger", "VeggieBurger");
        burgerTypeComboBox.setPromptText("Seleciona o tipo de hambúrguer");

        //botão de confirmar
        Button confirmBurgerButton = new Button("Criar Hambúrguer");

        confirmBurgerButton.setDisable(true); // inicialmente desativado

        burgerTypeComboBox.setOnAction(e -> {
            confirmBurgerButton.setDisable(burgerTypeComboBox.getValue() == null);
        });


        confirmBurgerButton.setOnAction(e -> {
            String burgerType = burgerTypeComboBox.getValue();
            Burger burger;

            switch (burgerType) {
                case "Big Burger":
                    burger = new BigBurger();
                    break;
                case "Cheese Burger":
                    burger = new CheeseBurger();
                    break;
                case "Extra Burger":
                    burger = new ExtraBurger();
                    break;
                case "Simple Burger":
                    burger = new SimpleBurger();
                    break;
                case "VeggieBurger":
                    burger = new VeggieBurger();
                    break;
                default:
                    return;
            }

            // Iniciar a interface de construção
            BurgerBuilderFX burgerBuilderFX = new BurgerBuilderFX(burger);
            Stage modalStage = new Stage();
            modalStage.initOwner(primaryStage);
            modalStage.initModality(Modality.APPLICATION_MODAL);
            try {
                burgerBuilderFX.start(modalStage);
                modalStage.show();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });



        //------------------------------------------------------------------------------------------
        // Botão para voltar
        Button voltarButton = new Button("Voltar");
        voltarButton.setOnAction(e -> {
            burgerTypeStage.close();
        });

        layout.getChildren().addAll(logoView, burgerTypeComboBox,confirmBurgerButton, voltarButton);

        Scene scene = new Scene(layout,WINDOW_WIDTH, WINDOW_HEIGHT);
        burgerTypeStage.setScene(scene);
        burgerTypeStage.show();

    }

}
