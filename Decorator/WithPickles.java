
public class WithPickles extends RacletteDecorator {

    public WithPickles(Raclette raclette) {
        super(raclette);
    }

    private Raclette raclette;

    public void RacletteDecorator(Raclette raclette) {

    }
    public int getCalories() {
        return 50;
    }
    public String getIngredients() {
        return raclette.getIngredients() + ", cornichons";
    }
        public String toString() {
        return getIngredients() + " pour " + getCalories() + " calories";
    }
}