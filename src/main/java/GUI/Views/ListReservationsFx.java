package GUI.Views;
import Manager.RestManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.PrintWriter;
import java.io.StringWriter;

public class ListReservationsFx {

    private final RestManager manager;

    public ListReservationsFx(RestManager manager) {
        this.manager = manager;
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

//        stage.setTitle("Estado da Sala & Reservas");
//
//        VBox root = new VBox(20);
//        root.setPadding(new Insets(20));
//        root.setAlignment(Pos.TOP_CENTER);
//
//        Label salaLabel = new Label(" Estado da Sala (F=Livre, R=Reservado, B=Bloqueado):");
//        TextArea salaArea = new TextArea();
//        salaArea.setEditable(false);
//        salaArea.setPrefRowCount(10);
//        salaArea.setStyle("-fx-font-family: monospace;");
//
//        Label reservasLabel = new Label(" Reservas Ativas:");
//        TextArea reservasArea = new TextArea();
//        reservasArea.setEditable(false);
//        reservasArea.setPrefRowCount(10);
//        reservasArea.setStyle("-fx-font-family: monospace;");
//
//        // Obter conteúdo separado
//        StringWriter swSala = new StringWriter();
//        StringWriter swResv = new StringWriter();
//
//        manager.printBoard(new PrintWriter(swSala));
//        manager.listReservations(new PrintWriter(swResv));
//
//        salaArea.setText(swSala.toString());
//        reservasArea.setText(swResv.toString());
//
//        Button fecharBtn = new Button("Fechar");
//        fecharBtn.setOnAction(e -> stage.close());
//
//        root.getChildren().addAll(
//                salaLabel, salaArea,
//                reservasLabel, reservasArea,
//                fecharBtn
//        );
//
//        Scene scene = new Scene(root, 700, 600);
//        stage.setScene(scene);
//        stage.show();
    }

