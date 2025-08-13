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
        return String.format("%s circles around %s at %.3f AU",
                this.getName(),
                this.centerStar.getName(),
                this.getDistanceBetween(this, this.centerStar));
    }
    
 public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;
        Planet other = (Planet) obj;
        if (centerStar == null) {
            if (other.centerStar != null)
                return false;
        } else if (!centerStar.equals(other.centerStar))
            return false;
        return true;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.x, this.y, this.z, this.centerStar);
    }

}

    // public boolean equals(Object obj) {
    //     if(obj==null || !(obj instanceof Planet)) return false;

    //     Planet that = Planet.class.cast(obj);

    //     return this.name == that.name
    //         && this.x == that.x
    //         && this.y == that.y
    //         && this.z == that.z
    //         && this.centerStar == that.centerStar;
    // }

    // public int hashCode() {
    //     return Objects.hash(this.name, this.x, this.y, this.z, this.centerStar);
    // }