package Classes.Space;

import Enums.TableState;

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

    public boolean isFree(){
        return tableState == tableState.FREE;
    }

    public void reserve(String code){
        if(tableState == tableState.FREE){
            this.tableState = tableState.RESERVED;
            this.reservationCode = code;
        }
        else { throw new IllegalArgumentException("A mesa não está disponivel");}
    }

    //block indica o espaço em redor da mesa que nãopode ser ocupado
    public void block() {
        if(tableState == TableState.FREE){
            this.tableState = tableState.BLOCKED;
        }
    }



    public void release(){
        this.tableState = tableState.FREE;
        this.reservationCode = null;
    }



    @Override
    public String toString(){
        return switch(tableState){
            case FREE -> " [ ] ";
            case BLOCKED -> " [X] ";
            case RESERVED -> " [ " + reservationCode + " ] ";
        };
    }


}
