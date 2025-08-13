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

public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!super.equals(obj)) return false;
        if (!(obj instanceof Planet)) return false;
        
        Planet other = (Planet) obj;
        
        // Two planets with different centerStars should not be equal
        if (this.centerStar == null && other.centerStar == null) {
            return true;
        }
        if (this.centerStar == null || other.centerStar == null) {
            return false;
        }
        
        return this.centerStar.equals(other.centerStar);
    }

}