package Exceptions;

import Enums.Ingredient;

public class InvalidDrinkException extends RuntimeException {


    public InvalidDrinkException(String message){
        super(message);
    }

    public InvalidDrinkException(String message, Ingredient ingredient) {
        super();
    }

}
