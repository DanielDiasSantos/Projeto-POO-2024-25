
import AbstractClasses.Burger;
import Classes.Space.Board;
import Classes.Space.Reserve;
import Classes.Burguer.CheeseBurguer;

import java.util.Scanner;

/**
 * Main
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Projeto POO - 2024/25");

        Scanner scanner = new Scanner(System.in);
        Board board = new Board(15, 10);

        Reserve r1 = board.makeReservation(4);  // 2 mesas
        Reserve r2 = board.makeReservation(7);  // 4 mesas
        Reserve r3 = board.makeReservation(10);


        System.out.println("\nEstado atual da sala:");
        board.printBoard();

        System.out.println("\nLista de Reservas ");
        board.listReservations();


        System.out.println("Bem-vindo ao Digital Surprise Burger!");
        System.out.println("Deseja fazer uma reserva ou apenas visitar o espaço?");
        System.out.println("1 - Fazer uma reserva");
        System.out.println("2 - Visitar o espaço");
        System.out.print("Escolha uma opção: ");

        String option = scanner.next();
/**
        switch (option) {
            case "1":
                System.out.println("\nSelecionou: Fazer uma reserva");
                System.out.print("Indique o número de pessoas: ");

                // Verifica se é um número válido
                if (scanner.hasNextInt()) {
                    int numPessoas = scanner.nextInt();
                    String codigoReserva = String.valueOf(board.makeReservation(numPessoas));
                    if (codigoReserva != null) {
                        System.out.println("Reserva efetuada com sucesso! Código: " + codigoReserva);
                    } else {
                        System.out.println("Não foi possível fazer a reserva. Verifique a disponibilidade.");
                    }
                } else {
                    System.out.println("Valor inválido. Por favor insira um número inteiro.");
                }
                break;

            case "2":
                System.out.println("\nVisualização geral do espaço:");
                board.printBoard();
                break;

            default:
                System.out.println("Opção inválida.");
        }

        scanner.close();
    }
 **/
    }
}
