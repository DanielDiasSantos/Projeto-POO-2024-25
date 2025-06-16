package Classes.Space;

import Classes.Space.Position;

import java.time.LocalDateTime;
import java.util.List;

/**
 *representa uma reserva de mesas
 */
public class Reserve {
    private final String code;
    private int numPersons;
    private final LocalDateTime dateTime;
    private final List<Position> reservedTables;
    private String clientName;

    /**
     * cria uma nova instancia de reserva
     * @param code codigo indentificador da reserva
     * @param numPersons numero de pessoas a serem acomodadas
     * @param dateTime data e hora jda criação  da reserva
     * @param reservedTables lista de mesas reservadas
     */
    public Reserve(String code,String clientName, int numPersons, LocalDateTime dateTime, List<Position> reservedTables) {
        this.code = code;
        this.numPersons = numPersons;
        this.dateTime = dateTime;
        this.reservedTables = reservedTables;
        this.clientName = clientName;
    }
    public Reserve(String code, int numPersons, LocalDateTime dateTime, List<Position> reservedTables) {
        this.code = code;
        this.numPersons = numPersons;
        this.dateTime = dateTime;
        this.reservedTables = reservedTables;
    }

    /**
     * retorna o codigo de reserva
     * @return codigo
     */
    public String getCode(){
        return code;
    }

    public int getNumPersons(){
        return numPersons;
    }

    public LocalDateTime getDateTime(){
        return dateTime;
    }

    public List<Position> getReservedTables() {
        return reservedTables;
    }

    public String getClientName(){
        return clientName;
    }

    public void setNumPersons(int numPersons){
        this.numPersons = numPersons;
    }
    /**
     * retorna uma descrição textual da reserva
     * @return descrição
     */
    @Override
    public String toString() {
        return code + " (" + numPersons + " pessoas) dia " + dateTime.getDayOfMonth() + " de " + dateTime.getMonth() + " ás " +  dateTime.getHour() + ":" + dateTime.getMinute() + "H";
    }
}