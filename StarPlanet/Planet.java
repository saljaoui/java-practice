public class Planet extends CelestialObject {
    Star centerStar;
    public Planet() {
        super();
    }

    public Planet(String name, double x, double y, double z, Star star) {
        super(name, x, y, z);
        this.centerStar =  star;
        // this.magnitude = magnitude;
    }
    public Star getCenterStar() {
        return this.centerStar;
    }
}