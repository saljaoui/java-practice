
public class WithPickles extends RacletteDecorator {
    private Raclette raclette;

    public WithPickles(Raclette raclette) {
        super(raclette);
        this.raclette = raclette; 
    }

    public void RacletteDecorator(Raclette raclette) {
        this.raclette = raclette; 
    }

    public int getCalories() {
        return 50 + this.raclette.getCalories() ;
    }
    public String getIngredients() {
 
        return this.raclette.getIngredients() + ", cornichons";
    }
        public String toString() {
        return getIngredients() + " pour " + getCalories() + " calories";
    }
}