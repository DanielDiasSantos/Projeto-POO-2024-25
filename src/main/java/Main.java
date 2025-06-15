//
//import AbstractClasses.AbsBeverage;
//import AbstractClasses.Burger;
//import Classes.Beverage.Juice;
//import Classes.Beverage.Soda;
//import Classes.Beverage.Water;
//import Classes.Burguer.*;
//import Classes.Space.Reserve;
//import Enums.Flavor;
//import Enums.Ingredient;
//import Manager.RestManager;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Scanner;
//
///**
// * Main
// */
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Dimensão da sala - linhas (10..25): ");
//        int lin = scanner.nextInt();
//        System.out.print("Dimensão da sala - colunas (5..20): ");
//        int col = scanner.nextInt();
//        System.out.print("Capacidade do tapete de bebidas: ");
//        int cap = scanner.nextInt();
//
//        RestManager manager = new RestManager(lin, col, cap);
//
//        boolean running = true;
//        while (running) {
//            System.out.println("\n--- Menu Principal ---");
//            System.out.println("1 - Criar Reserva");
//            System.out.println("2 - Listar Reservas");
//            System.out.println("3 - Criar Hambúrguer");
//            System.out.println("4 - Listar Hambúrgueres");
//            System.out.println("5 - Criar Bebida");
//            System.out.println("6 - Listar Bebidas no Tapete");
//            System.out.println("7 - Servir Bebida");
//            System.out.println("8 - Servir Hambúrguer");
//            System.out.println("9 - Cancelar Reserva");
//            System.out.println("0 - Sair");
//            System.out.print("Opção: ");
//            String opt = scanner.next();
//            switch (opt) {
//                case "1":
//                    System.out.print("Número de pessoas: ");
//                    int p = scanner.nextInt();
//                    Reserve res = manager.makeReservation(p);
//                    if (res != null)
//                        System.out.println("Reserva criada: " + res.getCode());
//                    else
//                        System.out.println("Falha na reserva.");
//                    break;
//                case "2":
//                    manager.printBoard();
//                    manager.listReservations();
//                    break;
//                case "3":
//                    System.out.println("Tipos: 1-Simple, 2-Cheese, 3-Big, 4-Extra, 5-Veggie");
//                    System.out.print("Escolha: ");
//                    int tb = scanner.nextInt();
//                    Burger b;
//                    switch (tb) {
//                        case 1: b = new SimpleBurger(); break;
//                        case 2: b = new CheeseBurger(); break;
//                        case 3: b = new BigBurger(); break;
//                        case 4: b = new ExtraBurger(); break;
//                        case 5: b = new VeggieBurger(); break;
//                        default:
//                            System.out.println("Opção inválida"); continue;
//                    }
//                    manager.addBurger(b);
//                    System.out.println("Hambúrguer criado: " + b);
//
//                    if (b instanceof BigBurger) {
//                        System.out.println("Hambúrguer inicial: " + b);
//
//                        List<Ingredient> disponiveis = new ArrayList<>(List.of(Ingredient.values()));
//
//                        Scanner ingScanner = new Scanner(System.in);
//
//                        while (true) {
//                            System.out.println("\nIngredientes disponíveis para adicionar:");
//                            for (int i = 0; i < disponiveis.size(); i++) {
//                                System.out.printf("%d - %s%n", i + 1, disponiveis.get(i));
//                            }
//                            System.out.print("Escolha o número do ingrediente (0 para sair): ");
//                            int escolha;
//                            try {
//                                escolha = ingScanner.nextInt();
//                            } catch (Exception e) {
//                                System.out.println("Entrada inválida. Tente novamente.");
//                                ingScanner.nextLine(); // limpar buffer
//                                continue;
//                            }
//
//                            if (escolha == 0) break;
//
//                            if (escolha < 1 || escolha > disponiveis.size()) {
//                                System.out.println("Número fora dos limites.");
//                                continue;
//                            }
//
//                            Ingredient selecionado = disponiveis.get(escolha - 1);
//                            try {
//                                b.add(selecionado);
//                                disponiveis.remove(selecionado);
//                                System.out.println("Ingrediente adicionado. Hambúrguer atual: " + b);
//                            } catch (IllegalArgumentException ex) {
//                                System.out.println("Erro: " + ex.getMessage());
//                            }
//                        }
//                    }
//                    if(b instanceof ExtraBurger){
//                        System.out.println("Hambúrguer inicial: " + b);
//
//                        List<Ingredient> disponiveis = new ArrayList<>(List.of(Ingredient.values()));
//
//                        Scanner ingScanner = new Scanner(System.in);
//
//                        while (true) {
//                            System.out.println("\nIngredientes disponíveis para adicionar:");
//                            for (int i = 0; i < disponiveis.size(); i++) {
//                                System.out.printf("%d - %s%n", i + 1, disponiveis.get(i));
//                            }
//                            System.out.print("Escolha o número do ingrediente (0 para sair): ");
//                            int escolha;
//                            try {
//                                escolha = ingScanner.nextInt();
//                            } catch (Exception e) {
//                                System.out.println("Entrada inválida. Tente novamente.");
//                                ingScanner.nextLine(); // limpar buffer
//                                continue;
//                            }
//
//                            if (escolha == 0) break;
//
//                            if (escolha < 1 || escolha > disponiveis.size()) {
//                                System.out.println("Número fora dos limites.");
//                                continue;
//                            }
//
//                            Ingredient selecionado = disponiveis.get(escolha - 1);
//                            try {
//                                b.add(selecionado);
//                                disponiveis.remove(selecionado);
//                                System.out.println("Ingrediente adicionado. Hambúrguer atual: " + b);
//                            } catch (IllegalArgumentException ex) {
//                                System.out.println("Erro: " + ex.getMessage());
//                            }
//                        }
//                    }
//                break;
//                case "4":
//                    System.out.println("Hambúrgueres produzidos:");
//                    manager.listBurgers().forEach(System.out::println);
//                    break;
//                case "5":
//                    System.out.println("Bebidas: A-Water, B-Juice, C-Soda");
//                    System.out.print("Escolha: ");
//                    String tb2 = scanner.next().toUpperCase();
//                    AbsBeverage bev;
//                    switch(tb2) {
//                        case "A": bev = new Water();
//                            break;
//                        case "B":
//                            bev = new Juice();
//                            break;
//                        case "C":
//                            System.out.print(" Sabor do sumo (1 – Laranja, 2 – Limão): ");
//                            int optSoda = scanner.nextInt();
//                            Flavor flavorSoda;
//                            if (optSoda == 1) {
//                                flavorSoda = Flavor.LARANJA;
//                            } else if (optSoda == 2) {
//                                flavorSoda = Flavor.LIMAO;
//                            } else {
//                                System.out.println("Opção inválida de sabor");
//                                continue;
//                            }
//                            System.out.print(" Diet? (S – Sim / N – Não): ");
//                            String optDiet = scanner.next().toUpperCase();
//                            boolean isDiet;
//                            if (optDiet.equals("S")) {
//                                isDiet = true;
//                            } else if (optDiet.equals("N")) {
//                                isDiet = false;
//                            } else {
//                                System.out.println("Opção inválida para Diet.");
//                                continue;
//                            }
//                            bev = new Soda(flavorSoda, isDiet); break;
//                        default: System.out.println("Invalido"); continue;
//                    }
//                    manager.addBeverage(bev);
//                    System.out.println("Bebida adicionada: " + bev);
//                    break;
//                case "6":
//                    manager.showBeverages();
//                    break;
//                case "7":
//                    AbsBeverage served = manager.serveBeverage();
//                    System.out.println((served != null) ? "Bebida servida: " + served : "Não há bebidas disponíveis.");
//                    break;
//
//                case "8":
//                    Burger servedBurger = manager.serveBurger();
//                    System.out.println((servedBurger != null) ? "Hambúrguer servido: " + servedBurger : "Não há hambúrgueres disponíveis.");
//                    break;
//
//                case "9":
//                    System.out.print("Código da reserva a cancelar: ");
//                    String code = scanner.next();
//                    boolean cancelled = manager.cancelReservation(code);
//                    System.out.println(cancelled ? "Reserva cancelada com sucesso." : "Código de reserva não encontrado.");
//                    break;
//                case "0":
//                    running = false;
//                    break;
//                default:
//                    System.out.println("Opção inválida");
//
//
//            }
//        }
//
//        scanner.close();
//        System.out.println("Fim da sessão");
//    }
//}