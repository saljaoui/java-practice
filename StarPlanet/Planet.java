import java.util.Objects;


public class Planet extends CelestialObject {
    private Star centerStar;
    
    public Planet() {
        super();
        this.centerStar = new Star();
    }

    public Planet(String name, double x, double y, double z, Star star) {
        // super(name, x, y, z);
        this.name = name;
        this.x = x;
        this.y = y;
        this.z = z;
        this.centerStar = star;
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
        if (!super.equals(obj)) return false;
        return this.centerStar.equals(obj.centerStar);
    }

    public int hashCode() {
        return Objects.hash(this.name, this.x, this.y, this.z, this.centerStar);
    }

}
