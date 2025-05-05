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
        List<Ingredient> firstHalf = new ArrayList<>();

        // parte inferior
        for (Ingredient ingredient : extras) {
            firstHalf.add(ingredient);
            firstHalf.add(ingredient);
        }
        //central fixo
        Ingredient middle = null;
        if (!firstHalf.isEmpty()) {
            int middleIndex = firstHalf.size() / 2;
            middle = firstHalf.get(middleIndex); // pega o do meio
            // Remove uma das cópias desse ingrediente (para que só apareça uma no centro)
            firstHalf.remove(middleIndex);
        }
        // Monta lado esquerdo
        layers.addAll(firstHalf.subList(0, firstHalf.size() / 2));
        // Adiciona o do meio só uma vez
        if (middle != null) layers.add(middle);
        // Monta lado direito (espelho)
        List<Ingredient> secondHalf = new ArrayList<>(firstHalf.subList(0, firstHalf.size() / 2));
        // Inverter para refletir espelho
        for (int i = secondHalf.size() - 1; i >= 0; i--) {
            layers.add(secondHalf.get(i));

        }

        layers.add(Ingredient.PAO); // topo

        return layers;
    }

    @Override
    public void add(Ingredient ingredient) {
        super.add(ingredient);  // adiciona simetricamente uma vez
        super.add(ingredient);  // repete para duplicar
    }

    public void addDuplicated(Ingredient ingredient) {
        super.add(ingredient);
        super.add(ingredient);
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
