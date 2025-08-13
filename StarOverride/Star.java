import java.util.Objects;

public class Star extends CelestialObject {
    private double magnitude;

    public Star() {
        super();
    }

    public Star(String name, double x, double y, double z, double magnitude) {
        super(name, x, y, z);
        this.magnitude = magnitude;
    }

    public double getMagnitude() { return this.magnitude; }
    public void setMagnitude(double magnitude) { this.magnitude = magnitude; }

    public boolean equals(Star earth) {
        if (!super.equals(earth)) return false;
        return this.magnitude == earth.magnitude && earth.getClass() == this.getClass();
    }

    public int hashCode() {
        return Objects.hash(x, y, z, magnitude, name);
    }
}