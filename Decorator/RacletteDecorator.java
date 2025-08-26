
public abstract class RacletteDecorator implements Raclette{

    protected Raclette raclette;

    public RacletteDecorator(Raclette raclette) {
        this.raclette = raclette;
    }

    public int getCalories() {
        return this.raclette.getCalories();
    }

    public String getIngredients() {
        if (raclette == null) { return null;}

        return this.raclette.getIngredients();
    }
        public String toString() {
        return getIngredients() + " pour " + getCalories() + " calories";
    }
}