import java.util.Objects;

public class Star extends CelestialObject {
    private double magnitude;

    public Star() {
        super();
        this.magnitude = 0.0;
    }

    public Star(String name, double x, double y, double z, double magnitude) {
        super(name, x, y, z);
        this.magnitude = magnitude;
    }

    public double getMagnitude() { return this.magnitude; }
    public void setMagnitude(double magnitude) { this.magnitude = magnitude; }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false; // super.equals already checks class/type
        Star other = (Star) o;
        return Double.compare(this.magnitude, other.magnitude) == 0;
    }

    @Override
    public String toString() {
        return String.format("%s shines at the %.3f magnitude", getName(), this.magnitude);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getX(), getY(), getZ(), magnitude);
    }
}
