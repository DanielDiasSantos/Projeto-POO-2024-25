package GUI;

import Classes.Space.Board;
import Classes.Space.Position;
import Classes.Space.Table;
import Manager.RestManager;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import  Enums.TableState;

/**
 * Cria uma grelha visual da sala do restaurante com base no estado das mesas.
 */
public class BoardView {
/*
    //private final RestManager manager;

    public BoardView(RestManager manager) {
        this.manager = manager;
    }

    public GridPane createBoardGrid() {
        GridPane grid = new GridPane();
        Board board = getBoard();

        int rows = Position.getRows();
        int cols = board.getCols();

        Table[][] tables = board.getGrid();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Table table = tables[row][col];

                Rectangle rect = new Rectangle(30, 30);
                Label label = new Label();

                switch (table.getTableState()) {
                    case FREE -> {
                        rect.setFill(Color.LIGHTGREEN);
                    }
                    case RESERVED -> {
                        rect.setFill(Color.LIGHTBLUE);
                        label.setText(table.getReservationCode());
                    }
                    case BLOCKED -> {
                        rect.setFill(Color.LIGHTGRAY);
                    }
                }


                rect.setStroke(Color.BLACK);
                StackPane cell = new StackPane(rect, label);
                cell.setAlignment(Pos.CENTER);
                grid.add(cell, col, row);
            }
        }

        grid.setHgap(5);
        grid.setVgap(5);
        grid.setAlignment(Pos.CENTER);
        return grid;
    }

    private Board getBoard() {
        try {
            java.lang.reflect.Field boardField = RestManager.class.getDeclaredField("board");
            boardField.setAccessible(true);
            return (Board) boardField.get(manager);
        } catch (Exception e) {
            throw new RuntimeException("Não foi possível aceder ao board", e);
        }
    }*/
}
