package Exceptions;

import Enums.Ingredient;

public class InvalidIngredientException extends RuntimeException {

    public InvalidIngredientException(String message){
        super(message);
    }

    public InvalidIngredientException(String message, Ingredient ingredient) {
        super();
    }

}
