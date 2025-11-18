package system.model;

public class Recipe {
    String name, ingredients;
    int timeMinutes;
    boolean ready;

    public Recipe(String name, String ingredients, int timeMinutes) {
        this.name = name;
        this.ingredients = ingredients;
        this.timeMinutes = timeMinutes;
        this.ready = false;
    }

    public void prepareRecipe() {
//
//        System.out.println("Preparing the recipe: " + name + "for " + timeMinutes + " minutes. And right now it's" + ready);
    }

    public void verifyRecipe() {
//        if (ready.equals(true)) {
//            System.out.println("Recipe is already ready");
//        }
    }

    public void showResults(){
    }
}
