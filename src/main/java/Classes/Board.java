package Classes;

import Enums.TableState;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Board {
    private final int rows;
    private final int cols;
    private final Table[][] grid;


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

    private boolean isInside(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }


    private boolean isAreaFree(int row, int colStart, int length) {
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


    //reservar area

    //bloquear area em redor

    //criar reserva completa






















}