package GUI;

import Classes.Space.Reserve;
import Classes.Space.Table;
import Manager.RestManager;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import java.io.*;


public class ReservationUI {
    private final RestManager manager;
    private final ObservableList<Reserve> reserveObservableList;
    private TableView<Reserve> table;
    private final TextArea inputArea;
    private GridPane boardGrid;

    public ReservationUI(RestManager manager){
        this.manager = manager;
        this.reserveObservableList = FXCollections.observableArrayList();
        this.table = new TableView<>();
        this.inputArea = new TextArea();
    }

    public void show(Stage stage){
        BorderPane root = new BorderPane();
        // Topo: área de texto
        inputArea.setPromptText("Nome Cliente NúmeroPessoas\nExemplo:\nJoão 4\nMaria 6");
        inputArea.setPrefRowCount(4);
        root.setTop(inputArea);

        // Centro: tabela
        setScreen();
        root.setCenter(table);

        // Direita: botões de ação
        VBox botoes = new VBox(10);
        botoes.setPadding(new Insets(10));

        Button criar = new Button("Criar Reservas");
        criar.setOnAction(e -> {createReservation(); refreshSala();});

        Button alterar = new Button("Alterar Nº Pessoas");
        alterar.setOnAction(e -> {alterReservation(); refreshSala();});

        Button importar = new Button("Importar Ficheiro");
        importar.setOnAction(e -> importFile(stage));

        Button exportar = new Button("Exportar Ficheiro");
        exportar.setOnAction(e -> exportFile(stage));

        Button cancelar = new Button("Cancelar Reserva");
        cancelar.setOnAction(e -> {cancelReseration(); refreshSala();});


        Button limpar = new Button("Limpar Tudo");
        limpar.setOnAction(e -> {clearAll(); refreshSala();});


        ChoiceBox<String> ordenacao = new ChoiceBox<>(FXCollections.observableArrayList(
                "Nome",
                "Código",
                "Nº Pessoas (Asc) + Data",
                "Nº Pessoas (Desc) + Data"
        ));
        ordenacao.setValue("Nome");
        ordenacao.setOnAction(e -> ordenar(ordenacao.getValue()));

        botoes.getChildren().addAll(criar, alterar, importar, exportar, cancelar, limpar, new Label("Ordenar por:"), ordenacao);
        root.setRight(botoes);

        // Cena
        Scene scene = new Scene(root, 800, 500);
        stage.setScene(scene);
        stage.setTitle("Gestão de Reservas");
        stage.show();
    }

    private void setScreen() {

        table.getColumns().clear(); // limpa colunas anteriores para evitar duplicação

        TableColumn<Reserve, String> colCode = new TableColumn<>("Código");
        //colCode.setCellValueFactory(data -> FXCollections.observableValue(data.getValue().getCode()));

        TableColumn<Reserve, String> colNome = new TableColumn<>("Nome Cliente");
        //colNome.setCellValueFactory(data -> FXCollections.observableValue(data.getValue().getClientName()));

        TableColumn<Reserve, Integer> colPessoas = new TableColumn<>("Pessoas");
        //colPessoas.setCellValueFactory(data -> FXCollections.observableValue(data.getValue().getNumPersons()));

        colCode.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getCode()));
        colNome.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().getClientName()));
        colPessoas.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().getNumPersons()));


        table.getColumns().addAll(colCode, colNome, colPessoas);
        table.setItems(reserveObservableList);

//        TableColumn<Reserve, String> colCode = new TableColumn<>("Código");
//        colCode.setCellValueFactory(r -> javafx.beans.property.SimpleStringProperty
//                .simpleStringProperty(r.getValue().getCode()));
//
//        TableColumn<Reserve, String> colNome = new TableColumn<>("Nome Cliente");
//        colNome.setCellValueFactory(r -> javafx.beans.property.SimpleStringProperty
//                .simpleStringProperty(r.getValue().getClientName()));
//
//        TableColumn<Reserve, Integer> colPessoas = new TableColumn<>("Pessoas");
//        colPessoas.setCellValueFactory(r -> javafx.beans.property.SimpleIntegerProperty
//                .asObject(r.getValue().getNumPersons()));
//
//        table.setItems(reserveObservableList);
//        table.getColumns().addAll(colCode, colNome, colPessoas);
    }

    private void createReservation() {
        String[] linhas = inputArea.getText().split("\\n");
        for (String linha : linhas) {
            String[] partes = linha.trim().split(" ");
            if (partes.length < 2) continue;

            try {
                String nome = String.join(" ", java.util.Arrays.copyOf(partes, partes.length - 1));
                int numPessoas = Integer.parseInt(partes[partes.length - 1]);
                Reserve r = manager.makeReservation(nome, numPessoas);
                reserveObservableList.add(r);
            } catch (Exception ex) {
                showError("Erro ao criar reserva: " + linha);
            }
        }
    }

    private void importFile(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Importar Reservas");
        File file = fileChooser.showOpenDialog(stage);
        if (file == null) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            inputArea.clear();
            String linha;
            while ((linha = reader.readLine()) != null) {
                inputArea.appendText(linha + "\n");
            }
        } catch (IOException e) {
            showError("Erro ao ler ficheiro.");
        }
    }

    private void exportFile(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Exportar Reservas");
        File file = fileChooser.showSaveDialog(stage);
        if (file == null) return;

        try (PrintWriter writer = new PrintWriter(file)) {
            for (Reserve r : reserveObservableList) {
                writer.println(r.getClientName() + " " + r.getNumPersons());
            }
        } catch (IOException e) {
            showError("Erro ao escrever ficheiro.");
        }
    }

    private void cancelReseration() {
        Reserve sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) return;
        if (manager.cancelReservation(sel.getCode())) {
            reserveObservableList.remove(sel);
        } else {
            showError("Erro ao cancelar reserva.");
        }
    }

    private void alterReservation(){
        Reserve sel = table.getSelectionModel().getSelectedItem();
        if(sel == null){
            showError("Nenhuma reserva selecionada");
        }
        TextInputDialog dialog = new TextInputDialog(String.valueOf(sel.getNumPersons()));
        dialog.setTitle("Alterar Número de Pessoas");
        dialog.setHeaderText("Reserva: " + sel.getCode());
        dialog.setContentText("Novo número de pessoas:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(novoValor -> {
            try {
                int novoNum = Integer.parseInt(novoValor);
                if (novoNum <= 0) throw new NumberFormatException();

                manager.alterReservation(sel.getCode(), novoNum);
                sel.setNumPersons(novoNum); // assumes there's a setter or reflection workaround
                table.refresh();
            } catch (NumberFormatException e) {
                showError("Número inválido.");
            }
        });

    }

    private void clearAll() {
        reserveObservableList.clear();
        manager.cleanReservations();
    }

    private void ordenar(String criterio) {
        Comparator<Reserve> comp;
        switch (criterio) {
            case "Código" -> comp = Comparator.comparing(Reserve::getCode);
            case "Nº Pessoas (Asc) + Data" -> comp = Comparator.comparing(Reserve::getNumPersons)
                    .thenComparing(Reserve::getDateTime);
            case "Nº Pessoas (Desc) + Data" -> comp = Comparator.comparing(Reserve::getNumPersons, Comparator.reverseOrder())
                    .thenComparing(Reserve::getDateTime);
            default -> comp = Comparator.comparing(Reserve::getClientName);
        }
        FXCollections.sort(reserveObservableList, comp);
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }

    private GridPane createBoardGrid() {

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(5);
        grid.setVgap(5);

        Table[][] tabuleiro = manager.getBoard().getGrid();

        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro[i].length; j++) {
                Table t = tabuleiro[i][j];
                Label cell = new Label();
                cell.setMinSize(30, 30);
                cell.setStyle("-fx-border-color: black; -fx-alignment: center;");

                switch (t.getTableState()) {
                    case FREE -> {
                        cell.setText("L");
                        cell.setStyle(cell.getStyle() + " -fx-background-color: lightgreen;");
                    }
                    case RESERVED -> {
                        cell.setText("R");
                        cell.setStyle(cell.getStyle() + " -fx-background-color: tomato;");
                    }
                    case BLOCKED -> {
                        cell.setText("B");
                        cell.setStyle(cell.getStyle() + " -fx-background-color: lightgray;");
                    }
                }

                grid.add(cell, j, i);
            }
        }

        return grid;

    }

    private void refreshSala() {
        GridPane novaGrid = createBoardGrid();
        if (boardGrid != null && boardGrid.getParent() instanceof VBox parent) {
            parent.getChildren().remove(boardGrid);
            parent.getChildren().add(novaGrid);
            boardGrid = novaGrid;
        }
    }


}

