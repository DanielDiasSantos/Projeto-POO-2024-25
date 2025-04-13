import java.time.LocalDate;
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
        for(int i = 0; i < layers.size(); i++){
            if(layers.get(i) == layers.get(i+1)) {
                return false;
            }
        }
        return true;
    }

    // as camadas de fora tem de ser pão
    private boolean hasBreadOnEdges() {
        if (layers.isEmpty()) return false;
        return layers.get(0) == Ingredient.PÃO && layers.get(layers.size() - 1) == Ingredient.PÃO;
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

    // ----------------- metodos de validação extras ---------------------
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


}
