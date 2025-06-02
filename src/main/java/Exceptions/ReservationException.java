package Exceptions;

import Enums.Ingredient;

public class ReservationException extends RuntimeException {


    public ReservationException(String message){
        super(message);
    }

    public ReservationException(String message, Ingredient ingredient) {
        super();
    }

}
