package Classes.Burguer;

import AbstractClasses.Burger;

import java.util.ArrayList;
import java.util.List;

/**
 * RegisterBurguer é a classe responsavel por adicionar e armazenas hamburgueres já feitos numa lista para futuramente serem dispostos ao utilizador
 * mostrando assim todos os hamburgueres no pedido de cada utilizador
 */
public class BurgerRegistry {

    private static final List<Burger> savedBurgers = new ArrayList<>();

    public static void addBurger(Burger burger){
        savedBurgers.add(burger);
    }

    public static List<Burger> getAllBurgers(){
        return new ArrayList<>(savedBurgers);
    }

    public static void clear(){
        savedBurgers.clear();
    }

    public static Burger serveBurger() {
        if(!savedBurgers.isEmpty()) {
            return savedBurgers.remove(0);
        }
        return null;
    }

}
