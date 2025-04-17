package AbstractClasses;

import Enums.Ingredient;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class Burger {
    private List<Ingredient> layers = new ArrayList<>();
    private LocalDateTime creationTime;

    public Burger(List<Ingredient> initialIngredients){
        this.creationTime = LocalDateTime.now();
        if(isValidStructure(initialIngredients)){
            this.layers = initialIngredients;
        } else {
            throw new IllegalArgumentException("Hamburguer Invalido");
        }
    }

    //---------------------- validação de hamburguers -------------------
    private boolean isBurgerOk(){
        return layers.size() >= 3 && hasTwoDifferentIngredients()
                && hasNoDuplicateLayer()
                && hasBreadOnEdges()
                && hasMirrorStructure()
                && hasMiddleUnique();
    }

    // se tem pelo menos dois ingredientes diferentes

    private boolean hasTwoDifferentIngredients(){
        Set<Ingredient> unique = new HashSet<>(layers);
        return unique.size() >= 2;
    }

    // n pode haver camadas seguidas iguais
    private boolean hasNoDuplicateLayer(){
        for(int i = 0; i < layers.size()-1; i++){
            if(layers.get(i) == layers.get(i+1)) {
                return false;
            }
        }
        return true;
    }

    // as camadas de fora tem de ser pão
    private boolean hasBreadOnEdges() {
        if (layers.isEmpty()) return false;
        return layers.get(0) == Ingredient.PAO && layers.get(layers.size() - 1) == Ingredient.PAO;
    }

    private boolean hasMirrorStructure(){
        int size = layers.size();
        for(int i = 0; i < size/2; i++){
            if(layers.get(i) != layers.get(size-1 -i)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasMiddleUnique(){
        int middleIngredientIndex = layers.size()/2;
        Ingredient middleIngredient = layers.get(middleIngredientIndex);
        int count = 0;
        for(Ingredient ing : layers){
            if(ing == middleIngredient) count++;
        }
        return count == 1;
    }

    // Função auxiliar para usar no construtor
    private boolean isValidStructure(List<Ingredient> ingredients) {
        this.layers = ingredients;  // Temporário para validar com os métodos
        boolean valid = isBurgerOk();
        this.layers = new ArrayList<>();  // Limpa caso não passe
        return valid;
    }

    // ----------------- metodos de validação extra ---------------------
    public String getName() {
        return this.getClass().getSimpleName();
    }

    // Devolve uma lista dos ingredientes na ordem base → topo
    public List<Ingredient> getItems() {
        return new ArrayList<>(layers);
    }

    // Devolve um conjunto sem repetições dos ingredientes
    public Set<Ingredient> getDistinctItems() {
        return new HashSet<>(layers);
    }

    // Conta quantas vezes um ingrediente aparece
    public int getItemCount(Ingredient item) {
        int count = 0;
        for (Ingredient ing : layers) {
            if (ing == item) count++;
        }
        return count;
    }

    // Verifica se ingrediente existe
    public boolean exists(Ingredient item) {
        return layers.contains(item);
    }

    // Número de camadas (base até topo)
    public int getLayers() {
        return layers.size();
    }

    // Número total de camadas é o mesmo que getLayers
    public int getTotalLayers() {
        return layers.size();
    }

    // Calcula as calorias: cada ingrediente conta como 100 kcal
    public int getCalories() {
        return layers.size() * 100;
    }

    // Descrição bonita do hambúrguer
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getName()).append(" [ ");
        for (int i = 0; i < layers.size(); i++) {
            sb.append(layers.get(i));
            if (i != layers.size() - 1) sb.append(", ");
        }
        sb.append(" ] : ").append(getCalories()).append("kcal.");
        return sb.toString();
    }

    //----------------- metodos de manipulação de hamburguers -----------------

    //adiciona um ingrediente ao hambúrguer
    public void add(Ingredient ingredient){
        layers.add(1, ingredient);
        layers.add(layers.size() - 1 - 1, ingredient);

        if (!isBurgerOk()) {
            layers.remove(layers.size() - 1);
            layers.remove(1);
            System.err.println("Erro: A operação deixou o hambúrguer inválido.");
        }

    }

    //adiciona uma lista de ingredientes ao hambúrguer pela ordem
    //em que aparecem nos parâmetros da invocação
    public void addAll(Ingredient...ingredients){
        for(int i = 0; i < ingredients.length; i++){
            Ingredient ingredient = ingredients[i];
            add(ingredient);
        }
    }

    public void remove(Ingredient ingredient){
        for (int i = 0; i < layers.size(); i++){
            if(layers.get(i) == ingredient){
                layers.remove(i);
                i--;  //recua para nao saltar nenhum indice
            }
        }
        if (!isBurgerOk()) {
            System.err.println("A estrutura ficou inválida após remover " + ingredient);
        }
    }

    //Remove a camada de topo e fim do hambúrguer
    public void remove(){
        if(layers.size() <= 3){
            System.out.println("Não é possivel remover mais camadas");
            return;
        }
        layers.remove(1);
        layers.remove(layers.size()-1-1);
        if (!isBurgerOk()) {
            System.err.println("Remoção deixou o hambúrguer inválido!");
        }

    }

    //Remove a camada número índex do hambúrguer
    public void removeAt(int index){
        if (index <= 0 || index >= layers.size() - 1) {
            System.out.println("Não pode remover pão ou fora do limite.");
            return;
        }

        Ingredient target = layers.get(index);
        int mirrorIndex = layers.size() - 1 - index;

        // Remove sempre espelho também
        if (index == mirrorIndex) {
            layers.remove(index); // Elemento do meio
        } else if (index < mirrorIndex) {
            layers.remove(mirrorIndex);
            layers.remove(index);
        } else {
            layers.remove(index);
            layers.remove(mirrorIndex);
        }
        if (!isBurgerOk()) {
            System.err.println("A estrutura ficou inválida depois da remoção.");
        }

    }

    //Substitui um ingrediente por outro em todo o hambúrguer
    public void replace(Ingredient ingredient, Ingredient newIngredient){

        List<Ingredient> original = new ArrayList<>(layers); //copia de segurança

        for(int i = 0 ; i < layers.size(); i++){
            if(layers.get(i) == ingredient){
                layers.set(i, newIngredient);
            }
        }

        if (!isBurgerOk()) {
            layers = original;
            System.err.println("Substituição falhada: estrutura inválida após troca.");
        }

    }

    //Substitui o ingrediente existente na posição índex pelo ingrediente
    //indicado no parâmetro
    public void replace(int index, Ingredient newIngredient) {
        if (index < 0 || index >= layers.size()) {
            throw new IndexOutOfBoundsException("Indice inválido!");
        }

        Ingredient oldIngredient = layers.get(index);
        layers.set(index, newIngredient);

        if (!isBurgerOk()) {
            layers.set(index, oldIngredient);
            System.err.println("Substituição falhada: estrutura inválida após troca.");
        }
    }


    // Troca os ingredientes existentes nas posições indicadas
    public void replace(int index1, int index2) {
        int i1 = index1 - 1;
        int i2 = index2 - 1;

        if (i1 < 0 || i2 < 0 || i1 >= layers.size() || i2 >= layers.size()) {
            System.err.println("Índices inválidos para substituição.");
            return;
        }

        //swap
        Ingredient temp = layers.get(i1);
        layers.set(i1, layers.get(i2));
        layers.set(i2, temp);

        if (!isBurgerOk()) {
            layers.set(i2, layers.get(i1));
            layers.set(i1, temp);
            System.err.println("Substituição falhada: estrutura inválida.");
        }
    }



}
