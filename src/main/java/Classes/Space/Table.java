package Classes.Space;

import Enums.TableState;
import Exceptions.ReservationException;

/**
 * representação de uma mesa individual num salas de refeições
 */
public class Table {

    private int row;
    private int column;
    private TableState tableState;
    private String reservationCode;

    public Table(int row, int colum){
        this.row = row;
        this.column = column;
        this.tableState = tableState.FREE;
        this.reservationCode = null;
    }

    public int getRow() {
        return row;
    }


    public int getColum() {
        return column;
    }


    public TableState getTableState() {
        return tableState;
    }


    public String getReservationCode() {
        return reservationCode;
    }

    /**
     * verifica se a mesa esta livre
     * @return true caso se verifique
     */
    public boolean isFree(){
        return tableState == tableState.FREE;
    }

    /**
     * reserva a mesa com o codigo fornecido
     */
    public void reserve(String code){
        if(tableState == tableState.FREE){
            this.tableState = tableState.RESERVED;
            this.reservationCode = code;
        }
        else { throw new ReservationException("A mesa não está disponivel");}
    }

    /**
     * bloqueia a mesa
     */
    public void block() {
        if(tableState == TableState.FREE){
            this.tableState = tableState.BLOCKED;
        }
    }


    /**
     * liberta a mesa
     */
    public void release(){
        this.tableState = tableState.FREE;
        this.reservationCode = null;
    }


    /**
     * descriçãoo da mesa
     * @return string
     */
    @Override
    public String toString(){
        return switch(tableState){
            case FREE -> " [ ] ";
            case BLOCKED -> " [X] ";
            case RESERVED -> " [ " + reservationCode + " ] ";
        };
    }


}
