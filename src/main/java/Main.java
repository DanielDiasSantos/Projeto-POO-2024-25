
import AbstractClasses.Burger;
import Classes.*;
import Enums.Ingredient;

public class Main {
    public static void main(String[] args) {
        System.out.println("Projeto POO - 2024/25");


        Board board = new Board(15, 10);

        Reserve r1 = board.makeReservation(4);  // 2 mesas
        Reserve r2 = board.makeReservation(7);  // 4 mesas


        System.out.println("\nEstado atual da sala:");
        board.printBoard();
        board.listReservations();


    }
}
