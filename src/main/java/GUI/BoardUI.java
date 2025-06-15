package GUI;

import Classes.Space.Board;
import Enums.TableState;
import Manager.RestManager;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class BoardUI extends Application {

    private final int CELL_SIZE = 30;

    @Override
    public void start(Stage primaryStage) {
        Board board = new Board(10, 10); // exemplo

        // Fazer uma reserva (para visualização)
        //board.makeReservation(4);
        //board.makeReservation(6);

        GridPane gridPane = new GridPane();

        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                TableState state = board.getGrid()[r][c].getTableState();

                Rectangle cell = new Rectangle(CELL_SIZE, CELL_SIZE);
                switch (state) {
                    case FREE -> cell.setFill(Color.LIGHTGREEN);
                    case RESERVED -> cell.setFill(Color.ORANGE);
                    case BLOCKED -> cell.setFill(Color.GRAY);
                }

                cell.setStroke(Color.BLACK);
                gridPane.add(cell, c, r);
            }
        }

        Scene scene = new Scene(gridPane);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Board Visual");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}