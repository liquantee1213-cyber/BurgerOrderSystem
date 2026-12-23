import java.util.ArrayList;



public class Burger {

    private String burgerName;
    private ArrayList ingredients;

    public Burger(String burgerName) {
        this.burgerName = burgerName;
        ingredients = new ArrayList();
    }



    public void addIngredient(Ingredient ingredient) {
        if (!containsIngredient(ingredient.getName())) {
            ingredients.add(ingredient);
        }
    }


    public boolean removeIngredient(Ingredient ingredient) {
        if (ingredient.isRequired()) {
            return false;
        }
        return ingredients.remove(ingredient);
    }


    public boolean containsIngredient(String name) {
        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ingredient = (Ingredient) ingredients.get(i);
            if (ingredient.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }


    public double calculatePrice() {
        double total = 0;
        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ingredient = (Ingredient) ingredients.get(i);
            total += ingredient.getPrice();
        }
        return total;
    }
    

    public double calculateCalories() {
        double total = 0;
        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ingredient = (Ingredient) ingredients.get(i);
            total += ingredient.getCalories();
        }
        return total;
    }
    

    public String getBurgerName() {
        return burgerName;
    }


    public ArrayList getIngredients() {
        return new ArrayList(ingredients);
    }


    public String getBurgerInfo() {
        String info = "";
        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient ingredient = (Ingredient) ingredients.get(i);
            info += ingredient.getName() + "\n";
        }
        return info;
    }
}
