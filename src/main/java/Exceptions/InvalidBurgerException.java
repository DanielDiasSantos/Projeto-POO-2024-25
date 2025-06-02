package Exceptions;

import Enums.Ingredient;

public class InvalidBurgerException extends RuntimeException {

    public InvalidBurgerException(String message){
        super(message);
    }

    public InvalidBurgerException(String message, Ingredient ingredient) {
        super();
    }
}
