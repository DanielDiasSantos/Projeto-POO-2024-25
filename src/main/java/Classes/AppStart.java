package Classes;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AppStart extends Application {

    private static final double WINDOW_WIDTH = 700.0;
    private static final double WINDOW_HEIGHT = 600.0;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        BorderPane root = new BorderPane();
        VBox centerLayout = new VBox(20);
        centerLayout.setPadding(new Insets(30));
        centerLayout.setAlignment(Pos.TOP_CENTER);

        //welcome
        Text welcomeText = new Text("Welcome");
        welcomeText.setFont(Font.font("SansSerif", 40));

        //Logo
        ImageView logoView = new ImageView();
        try {
            Image logo = new Image("imagens/digitalBurgerLogo.png");
            logoView.setImage(logo);
            logoView.setFitWidth(400);
            logoView.setPreserveRatio(true);
        } catch (Exception e) {
            System.out.println("erro ao carregar logo");
        }

        //butões----------------------------------------------------

        VBox buttonsBox = new VBox(10);
        buttonsBox.setAlignment(Pos.CENTER);

        Button btnCriarReserva = new Button("Criar Reserva");
        //btnCriarReserva.setOnAction(e -> criarReserva());

        Button btnListarReservas = new Button("Listar Reservas");

        Button btnCriarHamburguer = new Button("Criar Hambúrguer");
        btnCriarHamburguer.setOnAction(e -> {
            BurgerTypeFX burgerTypeFX = new BurgerTypeFX();
            BurgerTypeFX.start(primaryStage);
        });

        Button btnListarHamburgueres = new Button("Listar Hambúrgueres");

        Button btnCriarBebida = new Button(" Criar Bebida");

        Button btnListarBebidas = new Button("Listar Bebidas no Tapete");

        Button btnServirBebida = new Button("Servir Bebida");

        Button btnServirHamburguer = new Button(" Servir Hambúrguer");

        Button btnCancelarReserva = new Button("Cancelar Reserva");

        Button btnSair = new Button("Sair");

        btnSair.setOnAction(e -> Platform.exit());


        // Adiciona todos os botões ao VBox
        buttonsBox.getChildren().addAll(
                btnCriarReserva, btnListarReservas, btnCriarHamburguer, btnListarHamburgueres,
                btnCriarBebida, btnListarBebidas, btnServirBebida, btnServirHamburguer,
                btnCancelarReserva, btnSair
        );

        //butões----------------------------------------------------

        centerLayout.getChildren().addAll(welcomeText, logoView, buttonsBox);
        root.setCenter(centerLayout);

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Welocome Page");
        primaryStage.show();


    }

}
