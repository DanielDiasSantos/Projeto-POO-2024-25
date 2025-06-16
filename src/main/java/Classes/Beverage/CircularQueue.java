package Classes.Beverage;
import AbstractClasses.AbsBeverage;
import Exceptions.InvalidDrinkException;

/**
 * representa uma fila circular de bebidas
 */
public class CircularQueue  {
    private final AbsBeverage[] circularQueue;
    //private int capacity;
    private int initialPos = 0;
    private int endPos = 0;
    private int numBeverage = 0;

    /**
     * ciria uma fila circular a capacidade especifica
     * @param capacity numero maximo de bebidas que podem ser armazenadas
     */
    public CircularQueue(int capacity){
        if (capacity <= 0){
            throw new InvalidDrinkException("Capacidade deve ser positiva.");
        }
        this.circularQueue = new AbsBeverage[capacity];
    }

    /**
     * verifica se esta cheia
     * @return true caso se verifique
     */
    public boolean isFull(){
        return numBeverage == circularQueue.length;
    }

    /**
     * verifica se esta vazia
     * @return true caso se verifique
     */
    public boolean isEmpty(){
        return numBeverage == 0;
    }

    /**
     * adiciona uma bebida ao final da fila
     * @param beverage a bebida a ser adicionada
     */
    public void addBeverage(AbsBeverage beverage){
       if (isFull()){
           throw new InvalidDrinkException("Tapete cheio. Não é possível adicionar mais bebidas.");
       }
       circularQueue[endPos] = beverage;
       endPos = (endPos + 1) % circularQueue.length;
       numBeverage++;
    }

    /**
     * remove e retorna a proxima bebida da fila
     * @return a bebida removida
     */
    public AbsBeverage getBeverage(){
        if (isEmpty()){
            throw new InvalidDrinkException("Tapete vazio. Nenhuma bebida disponível.");
        }
        AbsBeverage beverage = circularQueue[initialPos];
        circularQueue[initialPos] = null;
        initialPos = (initialPos + 1) % circularQueue.length;
        numBeverage--;
        return beverage;
    }

    public void showCircularQueue(){
        System.out.println("Estado do Tapete Circular:");
        for (int i = 0; i < circularQueue.length; i++) {

            String marker = "";
            if (i == initialPos && numBeverage > 0) {
                marker += "INICIO";
            }
            if (i == endPos && numBeverage < circularQueue.length) {
                marker += "FIM";
            }

            String content;
            AbsBeverage b = circularQueue[i];
            if (b == null) {
                content = "vazio";
            } else {

                content = b + "(" + b.getVolume() + "ml)";
            }
            System.out.printf("Posição %02d: %-15s %s%n", i, content, marker);
        }
    }

    public AbsBeverage[] getSnapshot(){
        return circularQueue.clone();
    }

    public int getFrontIndex(){
        return initialPos;
    }

    public int getRearIndex(){
        return endPos == 0 && !isEmpty() ? circularQueue.length - 1 : (endPos - 1 + circularQueue.length) % circularQueue.length;
    }

}
