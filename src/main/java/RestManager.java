import AbstractClasses.AbsBeverage;
import AbstractClasses.Burger;
import Classes.Beverage.CircularQueue;
import Classes.Beverage.Juice;
import Classes.Space.Board;
import Enums.Flavor;

import java.util.ArrayList;
import java.util.List;

public class RestManager {
    private final List<Burger> burgers;
    private final CircularQueue beverages;
    private final Board board;
    private int juiceCounter = 0;

    public RestManager(int boardRows, int boardCols, int capacity) {
        this.burgers = new ArrayList<>();
        this.beverages = new CircularQueue(capacity);
        this.board = new Board(boardRows, boardCols);
    }

    public void addBurger(Burger burger) {
        burgers.add(burger);
    }

    public Burger serveBurger() {
        if (burgers.isEmpty()){
            throw new IllegalStateException("Nenhum hambúrguer pronto");
        }
        return burgers.remove(0);
    }

    public List<Burger> listBurgers() {
        return List.copyOf(burgers);
    }


    private Flavor determineNextFlavor() {
        juiceCounter++;
        int mod = juiceCounter % 3;
        return (mod == 0) ? Flavor.LIMAO : Flavor.LARANJA;
    }

    public void addBeverage(AbsBeverage bev) {
        if (bev instanceof Juice) {
            // Recria com sabor determinado automaticamente
            Juice j = (Juice) bev;
            Flavor flavor = determineNextFlavor();
            bev = new Juice(j.getVolume(), flavor);
        }
        beverages.addBeverage(bev);
    }

    public AbsBeverage serveBeverage() {
        return beverages.getBeverage();
    }

    public void showBeverages() {
        beverages.showCircularQueue();
    }
    /**
     * reservations
     * @return
     */
    public Reserve makeReservation(int numPeople) {
        return board.makeReservation(numPeople);
    }

    public void cancelReservation(String code) {
        board.cancelReservation(code);
    }

    public void printBoard() {
        board.printBoard();
    }

    public void listReservations() {
        board.listReservations();
    }
}
