package Classes.Space;

/**
 * representa uma posição em uma grelha
 */
public class Position {
    private final int line;
    private final int column;

    /**
     * Construtor que define a posição com linha e coluna especificadas
     * @param line indice da linha
     * @param column indice da coluna
     */
    public Position(int line, int column) {
        this.line = line;
        this.column = column;
    }

    public int getRow(){
        return line;
    }
    public int getCol(){
        return column;
    }
}
