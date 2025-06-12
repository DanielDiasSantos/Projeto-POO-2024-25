package GUI;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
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
        root = new VBox(10);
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
        continuarBtn.setDisable(true);

        // Verificações
        rowsField.textProperty().addListener((obs, oldVal, newVal) -> validar());
        colsField.textProperty().addListener((obs, oldVal, newVal) -> validar());
        capField.textProperty().addListener((obs, oldVal, newVal) -> validar());

        continuarBtn.setOnAction(e -> {
            int lin = Integer.parseInt(rowsField.getText());
            int col = Integer.parseInt(colsField.getText());
            int cap = Integer.parseInt(capField.getText());

            manager = new RestManager(lin, col, cap);
            showWelcomePage(stage);

        });

        root.getChildren().addAll(titulo, rowsField, colsField, capField, continuarBtn);
    }

    private void validar() {
        try {
            int lin = Integer.parseInt(rowsField.getText());
            int col = Integer.parseInt(colsField.getText());
            int cap = Integer.parseInt(capField.getText());

            boolean valid = lin >= 10 && lin <= 25 && col >= 5 && col <= 20 && cap >= 8 && cap % 2 == 0;
            continuarBtn.setDisable(!valid);
        } catch (NumberFormatException e) {
            continuarBtn.setDisable(true);
        }
    }

    public Parent getView() {
        return root;
    }

    public void showWelcomePage(Stage primaryStage){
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
        Button btnListarReservas = new Button("Listar Reservas");
        Button btnCriarHamburguer = new Button("Criar Hambúrguer");
        Button btnListarHamburgueres = new Button("Listar Hambúrgueres");
        Button btnCriarBebida = new Button(" Criar Bebida");
        Button btnListarBebidas = new Button("Listar Bebidas no Tapete");
        Button btnServirBebida = new Button("Servir Bebida");
        Button btnServirHamburguer = new Button(" Servir Hambúrguer");
        Button btnCancelarReserva = new Button("Cancelar Reserva");
        Button btnSair = new Button("Sair");


        // Eventos
        btnCriarReserva.setOnAction(e -> new CreateReservationFx(manager));
        btnListarReservas.setOnAction(e -> new ListReservationsFx(manager));
        /*btnCriarHamburguer.setOnAction(e -> new BurgerTypeFX().start(new Stage()));
        btnListarHamburgueres.setOnAction(e -> new ListBurguersFx().start(new Stage()));
        btnCriarBebida.setOnAction(e -> new CreateBeverageFx().start(new Stage()));
        btnListarBebidas.setOnAction(e -> new ListBeverageFx().start(new Stage()));
        btnServirBebida.setOnAction(e -> new ServeBeverageFx().start(new Stage()));
        btnServirHamburguer.setOnAction(e -> new ServeBurguersFx().start(new Stage()));
        btnCancelarReserva.setOnAction(e -> new CancelReservationFx().start(new Stage()));*/
        btnSair.setOnAction(e -> Platform.exit());


        //btnCriarReserva.setOnAction(e -> criarReserva());

        btnCriarHamburguer.setOnAction(e -> {
            BurgerTypeFX burgerTypeFX = new BurgerTypeFX();
            BurgerTypeFX.start(primaryStage);
        });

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
        primaryStage.setTitle("Welcome Page");
        primaryStage.show();
    }

}
