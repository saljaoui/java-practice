import java.util.Objects;

public class Planet extends CelestialObject {
    private Star centerStar;

    public Planet() {
        super();
        this.centerStar = new Star();
    }

    public Planet(String name, double x, double y, double z, Star star) {
        super(name, x, y, z);
        this.centerStar = star;
    }

    public Star getCenterStar() { return this.centerStar; }
    public void setCenterStar(Star star) { this.centerStar = star; }

    public String toString() {
        return String.format("%s circles around %s at the %.3f AU",
            this.getName(),
            this.centerStar.getName(),
            getDistanceBetween(this, this.centerStar));
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (this.getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Planet other = (Planet) o;
        return Objects.equals(this.centerStar, other.centerStar);
    }

    public int hashCode() {
        return Objects.hash(getName(), getX(), getY(), getZ(), centerStar);
    }
}
