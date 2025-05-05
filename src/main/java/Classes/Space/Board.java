package Classes.Space;

import Enums.TableState;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Board {
    private final int rows;
    private final int cols;
    private final Table[][] grid;

    private final List<Reserve> reservations = new ArrayList<>(); //lista de reservas


    public Board(int rows, int cols) {
        if (rows < 10 || rows > 25 || cols < 5 || cols > 20)
            throw new IllegalArgumentException("tamanho invalido da sala");
        this.rows = rows;
        this.cols = cols;
        this.grid = new Table[rows][cols];
        initGrid();
    }

    private void initGrid() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new Table(r, c);
            }
        }
    }

    //ta dentro do nosso tabuleiro
    private boolean isInside(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }



    //se o espaço tiver disponivel - retorna true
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


    //reservar uma mesa horizontal com um certo comprimento

    private List<Position> reserveArea(int row, int colStart, int length, String code){
        List<Position> reserved = new ArrayList<>();
        for(int c = colStart; c < colStart + length; c++){
            grid[row][c].reserve(code);
            reserved.add(new Position(row, c));
        }
        return reserved;
    }

    //bloquear area em redor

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

    //criar reserva completa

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
        throw new IllegalArgumentException("Sem espaço disponivel. ");
    }

    private String generateCode() {
        int reservationNumber = 1;
        return "Reserva - > " + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }


    //print do board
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


    public void listReservations() {
        for (Reserve r : reservations) {
            System.out.println(r);
        }
    }

}