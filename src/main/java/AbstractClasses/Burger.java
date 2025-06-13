package AbstractClasses;

import Enums.Ingredient;
import Exceptions.InvalidBurgerException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Classe Abstrata que representa um Hanbúrguer
 */
public abstract class Burger {
    private List<Ingredient> layers;
    private LocalDateTime creationTime;

    /**
     * Construtor que cria um hambúrguer com uma lista de ingredientes
     * @param initialIngredients lista de ingredientes base
     */
    public Burger(List<Ingredient> initialIngredients){
        this.creationTime = LocalDateTime.now();
        if(isValidStructure(initialIngredients)){
            this.layers = initialIngredients;
        } else {
            throw new InvalidBurgerException("Hamburguer Invalido: estrutura não cumpre as regras.");
        }
    }

    /**
     * verifica se o hamburguer segue todas as regras de estrotura valida
     * @return true se estrutura for valida
     */
    private boolean isBurgerOk(){
        return layers.size() >= 3 && hasTwoDifferentIngredients()
                && hasNoDuplicateLayer()
                && hasBreadOnEdges()
                && hasMirrorStructure()
                && hasMiddleUnique();
    }

    /**
     * verifica se tem pelo menos dois ingredientes diferentes
     * @return true se for valido
     */
    private boolean hasTwoDifferentIngredients(){
        Set<Ingredient> unique = new HashSet<>(layers);
        return unique.size() >= 2;
    }

    /**
     * verifica se nao camadas seguidas iguais
     * @return true se for valido
     */
    private boolean hasNoDuplicateLayer(){
        for(int i = 0; i < layers.size()-1; i++){
            if(layers.get(i) == layers.get(i+1)) {
                return false;
            }
        }
        return true;
    }

    /**
     * verifica se as camadas de fora são pão
     * @return true se for valido
     */
    private boolean hasBreadOnEdges() {
        if (layers.isEmpty()) return false;
        return layers.get(0) == Ingredient.PAO && layers.get(layers.size() - 1) == Ingredient.PAO;
    }

    /**
     * verifica se a estrutura esta em espelho
     * @return true se for valido
     */
    private boolean hasMirrorStructure(){
        int size = layers.size();
        for(int i = 0; i < size/2; i++){
            if(layers.get(i) != layers.get(size-1 -i)) {
                return false;
            }
        }
        return true;
    }

    /**
     * verifica a camada do meio nao se duplica
     * @return true se for vaido
     */
    private boolean hasMiddleUnique(){
        int middleIngredientIndex = layers.size()/2;
        Ingredient middleIngredient = layers.get(middleIngredientIndex);
        int count = 0;
        for(Ingredient ing : layers){
            if(ing == middleIngredient) count++;
        }
        return count == 1;
    }

    /**
     * função auxiliar
     * @param ingredients para validar metodos
     * @return se é valido
     */
    private boolean isValidStructure(List<Ingredient> ingredients) {
        this.layers = ingredients;
        boolean valid = isBurgerOk();
        this.layers = new ArrayList<>();
        return valid;
    }

    public String getName() {
        return this.getClass().getSimpleName();
    }

    // Devolve uma lista dos ingredientes na ordem base - topo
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

    /**
     * verifica se existe um ingrediente
     * @param item ingrediente a procurar
     * @return true se for valido
     */
    public boolean exists(Ingredient item) {
        return layers.contains(item);
    }

    // Número de camadas (base até topo)
    public int getLayers() {
        return layers.size();
    }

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

    /**
     * Adiciona uma camada simetrica ao hambuhrguer
     * @param ingredient ingrediente a adicionar
     */
    public void add(Ingredient ingredient){
        int insertIndex = layers.size() / 2; //índice central
        layers.add(insertIndex, ingredient); //adiciona no meio
        int symmetricalInsertIndex = layers.size() - insertIndex;
        layers.add(symmetricalInsertIndex, ingredient); //espelho

        if (!isBurgerOk()) {
            layers.remove(symmetricalInsertIndex);
            layers.remove(insertIndex);
            throw new InvalidBurgerException("Erro: A operação deixou o hambúrguer inválido.");
        }

    }

    //teste de adicionar ingrediente de outra forma-------------------------

/*
    public void add(Ingredient ingredient){
        List<Ingredient> tempBurger = new ArrayList<>(layers);
        int insertIndex = tempBurger.size() / 2;
        tempBurger.add(insertIndex, ingredient);
        tempBurger.add(tempBurger.size()- insertIndex, ingredient);

        if(!isValidStructure(tempBurger)) {
            throw new InvalidBurgerException("Erro: A operação deixou o hambúrguer inválido.");
        }
        layers = tempBurger;
    }
*/



    //fim de teste-------------------------------------


    /**
     * adiciona varios ingredientes simetricamente na ordem dada
     * @param ingredients ingredientes a adicionar
     */
    public void addAll(Ingredient...ingredients){
        for(int i = 0; i < ingredients.length; i++){
            Ingredient ingredient = ingredients[i];
            add(ingredient);
        }
    }

    /**
     * Remove todas as ocorrencias de um ingrediente
     * @param ingredient ingrediente a remover
     */
    public void remove(Ingredient ingredient){
        for (int i = 0; i < layers.size(); i++){
            if(layers.get(i) == ingredient){
                layers.remove(i);
                i--;  //recua para nao saltar nenhum indice
            }
        }
        if (!isBurgerOk()) {
            throw new InvalidBurgerException("A estrutura ficou inválida após remover ", ingredient);
        }
    }

    /**
     * remove a camada do meio do hamburguer
     */
    public void remove(){
        if(layers.size() <= 3){
            throw new InvalidBurgerException("Não é possivel remover mais camadas");
        }
        layers.remove(1);
        layers.remove(layers.size()-1-1);
        if (!isBurgerOk()) {
            throw new InvalidBurgerException("A Remoção feita deixou o hambúrguer inválido!");
        }

    }

    /**
     * remove a camada de indice especificado e seu espelho
     * @param index da camada a remover
     */
    public void removeAt(int index){
        if (index <= 0 || index >= layers.size() - 1) {
            throw new InvalidBurgerException("Não pode remover pão ou fora do limite.");
        }

        Ingredient target = layers.get(index);
        int mirrorIndex = layers.size() - 1 - index;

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
            throw new InvalidBurgerException("A estrutura ficou inválida após a remoção.");
        }

    }

    /**
     * substitui todas as ocorrencias de um ingrediente por outro
     * @param ingredient a ser substituido
     * @param newIngredient no ingrediente
     */
    public void replace(Ingredient ingredient, Ingredient newIngredient){

        List<Ingredient> original = new ArrayList<>(layers); //copia de segurança

        for(int i = 0 ; i < layers.size(); i++){
            if(layers.get(i) == ingredient){
                layers.set(i, newIngredient);
            }
        }

        if (!isBurgerOk()) {
            layers = original;
            throw new InvalidBurgerException("Substituição falhada: estrutura inválida após troca.");
        }

    }

    /**
     * subtitui o ingrediente da posição especifica
     * @param index posição a alterar
     * @param newIngredient  novo ingrediente
     */
    public void replace(int index, Ingredient newIngredient) {
        if (index < 0 || index >= layers.size()) {
            throw new IndexOutOfBoundsException("Indice inválido!");
        }

        Ingredient oldIngredient = layers.get(index);
        layers.set(index, newIngredient);

        if (!isBurgerOk()) {
            layers.set(index, oldIngredient);
            throw new InvalidBurgerException("Substituição falhada: estrutura inválida após troca.");
        }
    }


    /**
     * troca os ingredientes de duas posições
     * @param index1 primeiro indice
     * @param index2 segundo indice
     */
    public void replace(int index1, int index2) {
        int i1 = index1 - 1;
        int i2 = index2 - 1;

        if (i1 < 0 || i2 < 0 || i1 >= layers.size() || i2 >= layers.size()) {
            throw new InvalidBurgerException("Indices inválidos para substituição.");
        }

        //swap
        Ingredient temp = layers.get(i1);
        layers.set(i1, layers.get(i2));
        layers.set(i2, temp);

        if (!isBurgerOk()) {
            layers.set(i2, layers.get(i1));
            layers.set(i1, temp);
            throw new InvalidBurgerException("Substituição falhada: estrutura inválida.");
        }
    }
}
