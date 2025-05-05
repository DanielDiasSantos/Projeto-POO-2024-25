package Classes.Beverage;
import AbstractClasses.AbsBeverage;
import java.util.ArrayList;

public class CircularQueue  {
    private AbsBeverage[] circularQueue;
    private int capacity;
    private int initialPos = 0;
    private int endPos = 0;
    private int numBeverage = 0;

    public CircularQueue(int capacity){
        if (capacity <= 0){
            throw new IllegalArgumentException("Capacidade deve ser positiva.");
        }
        this.circularQueue = new AbsBeverage[capacity];
    }

    public boolean isFull(){
        return numBeverage == circularQueue.length;
    }

    public boolean isEmpty(){
        return numBeverage == 0;
    }

    public void addBeverage(AbsBeverage beverage){
       if (isFull()){
           throw new RuntimeException("Tapete cheio. Não é possível adicionar mais bebidas.");
       }
       circularQueue[endPos] = beverage;
       endPos = (endPos + 1) % circularQueue.length;
       numBeverage++;
    }

    public AbsBeverage getBeverage(){
        if (isEmpty()){
            throw new RuntimeException("Tapete vazio. Nenhuma bebida disponível.");
        }
        AbsBeverage beverage = circularQueue[initialPos];
        circularQueue[initialPos] = null;
        initialPos = (initialPos + 1) % circularQueue.length;
        numBeverage--;
        return beverage;
    }

}
