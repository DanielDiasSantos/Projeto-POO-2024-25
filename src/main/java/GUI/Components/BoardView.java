package GUI.Components;

import Manager.RestManager;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;

/**
 * Representa uma grelha visual que espelha o estado atual das mesas
 * na sala do restaurante.
 * Utiliza um RestManager para obter os dados do estado das mesas.
 */
public class BoardView {
    private RestManager manager;

    /**
     * Construtor que recebe o gestor do restaurante para aceder ao estado das mesas.
     *
     * @param manager Instância de RestManager que gere o estado do restaurante.
     */
    public BoardView(RestManager manager) {
        this.manager = manager;
    }

    /**
     * Cria uma grelha (GridPane) para representar visualmente o layout da sala.
     * Atualmente, apenas configura os espaçamentos e margens da grelha.
     * A implementação da adição das mesas deve ser feita posteriormente.
     *
     * @return GridPane configurada para conter a visualização das mesas.
     */
    public GridPane createBoardGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(10));

        return grid;
    }
}

