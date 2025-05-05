package Classes.Space;

import Classes.Space.Position;

import java.time.LocalDateTime;
import java.util.List;

public class Reserve {
    private final String code;
    private int numPersons;
    private final LocalDateTime dateTime;
    private final List<Position> reservedTables;

    public Reserve(String code, int numPersons, LocalDateTime dateTime, List<Position> reservedTables) {
        this.code = code;
        this.numPersons = numPersons;
        this.dateTime = dateTime;
        this.reservedTables = reservedTables;
    }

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

    @Override
    public String toString() {
        return code + " (" + numPersons + " pessoas) dia " + dateTime.getDayOfMonth() + " de " + dateTime.getMonth() + " ás " +  dateTime.getHour() + ":" + dateTime.getMinute() + "H";
    }
}