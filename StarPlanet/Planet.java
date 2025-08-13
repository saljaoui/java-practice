import java.util.Objects;

public class Planet extends CelestialObject {
    Star centerStar;
    public Planet() {
        super();
        this.centerStar = new Star("Soleil", 0.0, 0.0, 0.0, 0.0);
    }

    public Planet(String name, double x, double y, double z, Star star) {
        super(name, x, y, z);
        this.centerStar =  star;
    }

    public Star getCenterStar() { return this.centerStar; }
    public void setCenterStar(Star star) { this.centerStar = star; }

    public String toString() {
        return String.format("%s circles around %s at %.3f AU",
                this.getName(),
                this.centerStar.getName(),
                this.getDistanceBetween(this, this.centerStar));
    }

public boolean equals(Planet obj) {
    if (obj ==  null) return false;
    if (!super.equals(obj.centerStar)) return false;
        // if (!(obj instanceof Planet)) return false;
        
        return this.centerStar.equals(obj.centerStar);
    }

        public int hashCode() {
        return Objects.hash(x, y, z, name, centerStar);
    }

}