package Manager;

import AbstractClasses.AbsBeverage;
import AbstractClasses.Burger;
import Classes.Beverage.CircularQueue;
import Classes.Space.Board;
import Classes.Space.Reserve;
import java.io.PrintWriter;

import java.util.ArrayList;
import java.util.List;

public class RestManager {
    private final List<Burger> burgers;
    private final CircularQueue beverages;
    private final Board board;



    public RestManager(int boardRows, int boardCols, int capacity) {
        this.burgers = new ArrayList<>();
        this.beverages = new CircularQueue(capacity);
        this.board = new Board(boardRows, boardCols);
    }

    // Burgers
    public void addBurger(Burger burger) {
        burgers.add(burger);
    }

    public Burger serveBurger() {
        if (burgers.isEmpty()){
            throw new IllegalStateException("Nenhum hamburguer pronto");
        }
        return burgers.remove(0);
    }

    public List<Burger> listBurgers() {
        return List.copyOf(burgers);
    }

    // Beverages
    public void addBeverage(AbsBeverage bev) {
        beverages.addBeverage(bev);
    }

    public AbsBeverage serveBeverage() {
        return beverages.getBeverage();
    }

    public void showBeverages() {
        beverages.showCircularQueue();
    }

    //Reservation
    public Reserve makeReservation(String clientName,int numPeople) {
        return board.makeReservation(clientName,numPeople);
    }

    public Reserve makeReservation(int numPeople) {
        return board.makeReservation(numPeople);
    }

    public boolean cancelReservation(String code) {
       return board.cancelReservation(code);
    }

    public void printBoard(PrintWriter out) {
        board.printBoard(out);
    }
    public void printBoard() {
        board.printBoard();
    }

    public void listReservations() {
        board.listReservations();
    }

    public void listReservations(PrintWriter out){
        board.listReservations();
    }

    public void cleanReservations() {
        board.cleanReservations();
    }

    public void alterReservation(String code, int newNumberOfPersons){
        board.alterReservation(code, newNumberOfPersons);
    }

    public Board getBoard() {
        return board;
    }
    public AbsBeverage[] getBeveragesSnapshot() {
        return beverages.getSnapshot();
    }

    public int getBeverageFrontIndex() {
        return beverages.getFrontIndex();
    }

    public int getBeverageRearIndex() {
        return beverages.getRearIndex();
    }


}