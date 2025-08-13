import java.util.Objects;

public class Star extends CelestialObject {
    private double magnitude;

    public Star() {
        this.name = "Soleil";
    }

    public Star(String name, double x, double y, double z, double magnitude) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.magnitude = magnitude;
        this.name = name;
    }

    public double getMagnitude() { return this.magnitude; }
    public void setMagnitude(double magnitude) { this.magnitude = magnitude; }

    public boolean equals(Star earth) {
        if (earth == null) { return false; }
       if (this.getClass() != earth.getClass()) return false;

        return this.name == earth.name &&
        this.x == earth.x &&
        this.y == earth.y &&
        this.z == earth.z &&
        this.magnitude == earth.magnitude;
    }

    public int hashCode() {
        return Objects.hash(x, y, z, magnitude, name);
    }
}