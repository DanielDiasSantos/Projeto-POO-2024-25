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

        return grid;
    }
}

