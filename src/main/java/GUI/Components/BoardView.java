package GUI.Components;

import Manager.RestManager;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;

/**
 * Cria uma grelha visual da sala do restaurante com base no estado das mesas.
 */
public class BoardView {
    private RestManager manager;

    public BoardView(RestManager manager) {
        this.manager = manager;
    }

    public GridPane createBoardGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(10));
        /*
        int rows = manager.getNumRows();
        int cols = manager.getNumCols();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                Label lugar = new Label("L");
                lugar.setMinSize(30, 30);
                lugar.setStyle("-fx-border-color: gray; -fx-alignment: center;");
                grid.add(lugar, j, i);
            }
        }*/
        return grid;
    }
}

