package GUI;

import GUI.Components.BoardView;
import GUI.Views.CreateReservationFx;
import GUI.Views.ListBurguersFx;
import GUI.Views.ListReservationsFx;
import Manager.RestManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainScreenFx {
    private BorderPane root;
    private RestManager manager;
    private Stage stage;
    private VBox conteudoCentro;

    public MainScreenFx(RestManager manager, Stage stage) {
        this.manager = manager;
        this.stage = stage;
        this.root = new BorderPane();

        criarMenuLateral();
        criarCentro();
        criarSalaGrid();
        criarFilaCircular();
    }

    public Parent getRoot() {
        return root;
    }

    private void criarMenuLateral() {
        VBox menu = new VBox(10);
        menu.setPadding(new Insets(10));
        menu.setStyle("-fx-border-color: black;");
        menu.setPrefWidth(150);

        //Botoes menu lateral
        Button btnCriarReserva = new Button("Criar Reserva");
        Button btnListarReservas = new Button("Listar Reservas");
        Button btnCriarHamburguer = new Button("Criar Hambúrguer");
        Button btnListarHamburgueres = new Button("Listar Hambúrgueres");
        Button btnCriarBebida = new Button("Criar Bebida");
        Button btnListarBebidas = new Button("Listar Bebidas");
        Button btnServirBebida = new Button("Servir Bebida");
        Button btnServirHamburguer = new Button("Servir Hambúrguer");
        Button btnCancelarReserva = new Button("Cancelar Reserva");
        Button btnSair = new Button("Sair");

        menu.getChildren().addAll(
                btnCriarReserva,
                btnListarReservas,
                btnCriarHamburguer,
                btnListarHamburgueres,
                btnCriarBebida,
                btnListarBebidas,
                btnServirBebida,
                btnServirHamburguer,
                btnCancelarReserva,
                btnSair
        );

        // Eventos
        btnCriarReserva.setOnAction(e -> {
            CreateReservationFx view = new CreateReservationFx(manager, this);
            setConteudoCentro(view.getView());
        });

        btnListarReservas.setOnAction(e -> {
            showReservesPopUp();
        });

        btnCriarHamburguer.setOnAction(e -> {
            BurgerTypeFX burgerTypeFX = new BurgerTypeFX();
            BurgerTypeFX.start(stage);
        });

       btnListarHamburgueres.setOnAction(e -> {
            ListBurguersFx view = new ListBurguersFx();
            Stage newStage = new Stage();
            view.start(newStage);
        });
//
//        btnCriarBebida.setOnAction(e -> {
//            CreateBeverageFx view = new CreateBeverageFx(manager, this);
//            setConteudoCentro(view.getView());
//        });
//
//        btnListarBebidas.setOnAction(e -> {
//            ListBeverageFx view = new ListBeverageFx(manager);
//            setConteudoCentro(view.getView());
//        });
//
//        btnServirBebida.setOnAction(e -> {
//            ServeBeverageFx view = new ServeBeverageFx(manager, this);
//            setConteudoCentro(view.getView());
//        });
//
//        btnServirHamburguer.setOnAction(e -> {
//            ServeBurguersFx view = new ServeBurguersFx(manager, this);
//            setConteudoCentro(view.getView());
//        });

        btnListarHamburgueres.setOnAction(e -> {
            ListBurguersFx view = new ListBurguersFx();
            Stage newStage = new Stage();
            view.start(newStage);
        });
        /*
        btnCriarBebida.setOnAction(e -> {
            CreateBeverageFx view = new CreateBeverageFx(manager, this);
            setConteudoCentro(view.getView());
        });

        btnListarBebidas.setOnAction(e -> {
            ListBeverageFx view = new ListBeverageFx(manager);
            setConteudoCentro(view.getView());
        });

        btnServirBebida.setOnAction(e -> {
            ServeBeverageFx view = new ServeBeverageFx(manager, this);
            setConteudoCentro(view.getView());
        });

        btnServirHamburguer.setOnAction(e -> {
            ServeBurguersFx view = new ServeBurguersFx(manager, this);
            setConteudoCentro(view.getView());
        });

        btnCancelarReserva.setOnAction(e -> {
            CancelReservationFx view = new CancelReservationFx(manager, this);
            setConteudoCentro(view.getView());
        });*/

        btnSair.setOnAction(e -> stage.close());




        root.setLeft(menu);
    }


    private void criarCentro() {
        conteudoCentro = new VBox(20);
        conteudoCentro.setAlignment(Pos.CENTER);
        conteudoCentro.setPadding(new Insets(20));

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

        Text welcome = new Text("Bem-vindo ao Digital Burger");
        welcome.setFont(Font.font(24));
        conteudoCentro.getChildren().add(welcome);
        conteudoCentro.getChildren().add(logoView);

        root.setCenter(conteudoCentro);
    }

    private void setConteudoCentro(Parent novoConteudo) {
        conteudoCentro.getChildren().clear();
        conteudoCentro.getChildren().add(novoConteudo);
    }

    private void criarSalaGrid() {
        VBox containerSala = new VBox();
        containerSala.setPadding(new Insets(10));
        containerSala.setSpacing(10);

        Label salaLabel = new Label("SALA");
        salaLabel.setFont(Font.font(16));

        BoardView boardView = new BoardView(manager);
        GridPane grid = boardView.createBoardGrid(); // Criar método

        containerSala.getChildren().addAll(salaLabel, grid);
        containerSala.setStyle("-fx-border-color: black;");
        containerSala.setPrefWidth(300);
        root.setRight(containerSala);
    }

    private void criarFilaCircular() {
        VBox filaBox = new VBox();
        filaBox.setPadding(new Insets(10));
        filaBox.setSpacing(10);

        Label filaLabel = new Label("Fila de Bebidas");
        filaLabel.setFont(Font.font(16));

        // Exemplo simples com um label, depois adiciona a lógica real
        Label bebidasLabel = new Label("Bebida1 -> Bebida2 -> ...");

        filaBox.getChildren().addAll(filaLabel, bebidasLabel);
        filaBox.setStyle("-fx-border-color: black;");
        root.setBottom(filaBox);
    }



    //aqui estava a trabalhar numa forma de mostrar a sala
    // e as reservas num pop up que apreceria do lado direito do menu principal mesmo em cima do menu
    private void showReservesPopUp() {
        Stage ReservesPopUpStage = new Stage();
        ReservesPopUpStage.setTitle("Reservas Atuais");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        //---------------

        //Aqui colocar a grid da sala

        //---------------

        /*
        ListView<String> listaReservas = new ListView<>();
        for (Reserve r : manager.listReservations()) {
            listaReservas.getItems().add(r.toString());
        }
        */
        layout.getChildren().addAll(new Label("Reservas Feitas:"));

        Scene popupScene = new Scene(layout, 400, 500);
        ReservesPopUpStage.setScene(popupScene);
        ReservesPopUpStage.initModality(Modality.APPLICATION_MODAL); // bloqueia interação com a janela principal
        ReservesPopUpStage.showAndWait();
    }



}
