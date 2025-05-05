package Classes.Burguer;

import AbstractClasses.Burger;
import Enums.Ingredient;

import java.util.ArrayList;
import java.util.List;

/**
 * representa um hamburguer "ExtraBurger"
 */
public class ExtraBurger extends Burger {
    /**
     * constroi um Extraburguer com os ingredientes extra fornecidos
     * @param extras ingredienets a serem adicionados
     */
    public ExtraBurger(Ingredient... extras) {
        super(buildExtraBurger(extras));
    }


    /**
     * controi a lista de ingredientes so hamburguer com duplicação simetrica
     * @param extras ingredientes extra
     * @return lista de ingredientes formatada
     */
    private static List<Ingredient> buildExtraBurger(Ingredient... extras) {
        List<Ingredient> layers = new ArrayList<>();
        layers.add(Ingredient.PAO);  // base

        // Adiciona ingredientes duplicados
        for (Ingredient ingredient : extras) {
            layers.add(ingredient);
            layers.add(ingredient);
        }

        layers.add(Ingredient.PAO);  // topo
        ajustMiddle(layers);
        return layers;
    }

    /**
     * Garante que o ingrediente central apareca aoenas uma vez para manter a validade do hamburguer
     * @param layers lista de camadas
     */
    private static void ajustMiddle(List<Ingredient> layers) {
        int middleIndex = layers.size() / 2;
        Ingredient middleIngredient = layers.get(middleIndex);

        // Se o meio estiver duplicado removemos um:
        int count = 0;
        for (Ingredient ing : layers) {
            if (ing == middleIngredient) count++;
        }
        if (count > 1) {
            layers.remove(middleIndex);  // remove uma ocorrência para manter só 1.
        }
    }
}
