package Classes.Space;

import Enums.TableState;
import Exceptions.ReservationException;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * representa uma sala de refeições
 */
public class Board {
    private final int rows;
    private final int cols;
    private final Table[][] grid;

    private final List<Reserve> reservations = new ArrayList<>(); //lista de reservas


    /**
     * cria uma instancia do taboleiro com as dimensões especificadaas
     * @param rows numero de linhas (10-25)
     * @param cols mnumero de colunas (5-20
     */
    public Board(int rows, int cols) {
        if (rows < 10 || rows > 25 || cols < 5 || cols > 20)
            throw new IllegalArgumentException("tamanho invalido da sala");
        this.rows = rows;
        this.cols = cols;
        this.grid = new Table[rows][cols];
        initGrid();
    }

    /**
     * inicializa a grelha de mesas e marca todas como livres
     */
    private void initGrid() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new Table(r, c);
            }
        }
    }

    /**
     * verifica se a posição está dentro dos limites do taboleuro
     * @param r linha
     * @param c coluna
     * @return true se estiver dentro do limite
     */
    private boolean isInside(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }


    /**
     * verifica se uma sequencia horizontal de mesas esta livre e com área circundante disponivel
     * @param row linha
     * @param colStart inicio da reserva
     * @param length numero de mesas necessarias
     * @return true se a area estiver livre
     */
    private boolean isAreaFree(int row, int colStart, int length) {

        // Garante que não ultrapassa o fim da linha
        if (colStart < 0 || colStart + length > cols) return false;

        for (int c = colStart - 1; c <= colStart + length; c++) {
            for (int r = row - 1; r <= row + 1; r++) {
                if (isInside(r, c)) {
                    Table t = grid[r][c];
                    if (!t.getTableState().equals(TableState.FREE)) {
                        return false;
                    }
                }

            }
        }
        return true;
    }


    /**
     * reserva as mesas indicadas horizontalmente e retorna as posições reservadas
     * @param row linha da reserva
     * @param colStart coluna inicial
     * @param length numero de mesas
     * @param code codigo da reserva
     * @return lista de posições
     */
    private List<Position> reserveArea(int row, int colStart, int length, String code){
        List<Position> reserved = new ArrayList<>();
        for(int c = colStart; c < colStart + length; c++){
            grid[row][c].reserve(code);
            reserved.add(new Position(row, c));
        }
        return reserved;
    }

    /**
     * bloqueia a area em redor de uma reserva
     * @param row linha da reserva
     * @param colStart coluna inicial
     * @param length numero de mesas reservadas
     */
    private void blockSurroundingArea(int row, int colStart, int length){
        for(int c = colStart - 1; c <= colStart + length; c++){
            for(int r = row - 1; r <= row + 1;r++){
                if(isInside(r,c)){
                    Table t = grid[r][c];
                    if(t.getTableState() == TableState.FREE){
                        t.block();
                    }
                }
            }
        }
    }

    /**
     * tenta criar uma reserva para um numero especifico de pessoas
     * @param numPersons numero de pessoas paara sentar
     * @return detalhes da reserva
     */
    public Reserve makeReservation(String clientName, int numPersons){
        int length = (numPersons + 1) / 2; //duas pessoas por mesa

        for(int row = 0; row < rows; row++){
            for(int colStart = 0; colStart <= cols - length; colStart++){
                if(isAreaFree(row, colStart, length)) {
                    String code = generateCode();
                    List<Position> reservedTables = reserveArea(row, colStart, length, code);
                    blockSurroundingArea(row, colStart, length);
                    Reserve reserve = new Reserve(code,clientName, numPersons, java.time.LocalDateTime.now(), reservedTables);
                    reservations.add(reserve);
                    return reserve;
                }
            }
        }
        throw new ReservationException("Sem espaço disponivel.");
    }

    public Reserve makeReservation(int numPersons){
        int length = (numPersons + 1) / 2; //duas pessoas por mesa

        for(int row = 0; row < rows; row++){
            for(int colStart = 0; colStart <= cols - length; colStart++){
                if(isAreaFree(row, colStart, length)) {
                    String code = generateCode();
                    List<Position> reservedTables = reserveArea(row, colStart, length, code);
                    blockSurroundingArea(row, colStart, length);
                    Reserve reserve = new Reserve(code, numPersons, java.time.LocalDateTime.now(), reservedTables);
                    reservations.add(reserve);
                    return reserve;
                }
            }
        }
        throw new ReservationException("Sem espaço disponivel.");
    }

    /**
     * gera um codigo de reserva único
     * @return codigo
     */
    private String generateCode() {
        return  UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }


    /**
     * imprime o estado atual do tabuleiro
     */
    public void printBoard() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                switch (grid[r][c].getTableState()) {
                    case FREE -> System.out.print("F ");
                    case RESERVED -> System.out.print("R ");
                    case BLOCKED -> System.out.print("B ");
                }
            }
            System.out.println();
        }
    }
    public void printBoard(PrintWriter out) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                switch (grid[r][c].getTableState()) {
                    case FREE -> System.out.print("F ");
                    case RESERVED -> System.out.print("R ");
                    case BLOCKED -> System.out.print("B ");
                }
            }
            out.println();
        }
    }




    /**
     * lista todas as reservas feitas
     */
    public void listReservations() {
        for (Reserve r : reservations) {
            System.out.println(r);
        }
    }

    public void listReservations(PrintWriter out) {
        for (Reserve r : reservations) {
           out.println(r);
        }
    }


    /**
     * metodo para cancelar ma reserva
     * @param code, codigo da reserva
     * @return
     */
    public boolean cancelReservation(String code) {
        Reserve alvo = null;
        for (Reserve r : reservations) {
            if (r.getCode().equals(code)) {
                alvo = r;
                break;
            }
        }
        if (alvo == null) {
            return false;
        }
        reservations.remove(alvo);

        initGrid();

        for (Reserve r : reservations) {
            for (Position p : r.getReservedTables()) {
                grid[p.getRow()][p.getCol()].reserve(r.getCode());
            }
            for (Position p : r.getReservedTables()) {
                blockSurroundingArea(p.getRow(), p.getCol(), 1);
            }
        }
        return true;
    }

    public void cleanReservations(){
        if(reservations != null){
            reservations.clear();
        }
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (!grid[i][j].isFree()) {
                    grid[i][j].release();
                }
            }
        }
    }

    public void alterReservation(String code, int newNumbOfPersons){
        Reserve antiga = null;
        for (Reserve r : reservations){
            if(r.getCode().equals(code)){
                antiga = r;
                break;
            }
        }
        if (antiga == null){
            throw  new ReservationException("Reserva nao encontrada");
        }
        // Remover temporariamente a reserva antiga
        reservations.remove(antiga);
        initGrid();

        // Reaplicar todas as reservas exceto a que vai ser alterada
        for (Reserve r : reservations) {
            List<Position> posicoes = reserveAreaFromPositionList(r.getReservedTables(), r.getCode());
            for (Position p : posicoes) {
                blockSurroundingArea(p.getRow(), p.getCol(), 1);
            }
        }

        try {
            int length = (newNumbOfPersons + 1) / 2;
            for (int row = 0; row < rows; row++) {
                for (int colStart = 0; colStart <= cols - length; colStart++) {
                    if (isAreaFree(row, colStart, length)) {
                        List<Position> novasPosicoes = reserveArea(row, colStart, length, code);
                        blockSurroundingArea(row, colStart, length);

                        Reserve nova = new Reserve(code, antiga.getClientName(), newNumbOfPersons,
                                antiga.getDateTime(), novasPosicoes);
                        reservations.add(nova);
                        return;
                    }
                }
            }
            throw new ReservationException("Sem espaço disponível para atualizar a reserva.");
        } catch (Exception e) {
            // Se falhar, reverte à reserva original
            reservations.add(antiga);
            cleanReservations();
            for (Reserve r : reservations) {
                List<Position> posicoes = reserveAreaFromPositionList(r.getReservedTables(), r.getCode());
                for (Position p : posicoes) {
                    blockSurroundingArea(p.getRow(), p.getCol(), 1);
                }
            }
            throw new ReservationException("Erro ao alterar reserva: " + e.getMessage());
        }
    }

    private List<Position> reserveAreaFromPositionList(List<Position> posicoes, String code) {
        List<Position> reservadas = new ArrayList<>();
        for (Position p : posicoes) {
            grid[p.getRow()][p.getCol()].reserve(code);
            reservadas.add(p);
        }
        return reservadas;
    }


    public Table[][] getGrid() {
        return grid;
    }
}