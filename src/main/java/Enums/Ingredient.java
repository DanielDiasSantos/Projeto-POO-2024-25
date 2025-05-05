package Enums;

/**
 * enum que representa os ingredientes
 */
public enum Ingredient {
    PAO,CARNE, TOMATE, ALFACE, TOFU, COGUMELOS, QUEIJO, PEIXE, CEBOLA, OVO, LEGUMES, KETCHUP;

    public boolean isVegetarian(){
        return switch(this) {
            case CARNE, QUEIJO, PEIXE, OVO, KETCHUP -> false;
            default -> true;
        };
    }
}
