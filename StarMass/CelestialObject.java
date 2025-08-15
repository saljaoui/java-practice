import java.util.Objects;

public class CelestialObject {
    private double x;
    private double y;
    private double z;
    private int mass;
    private String name;
    public static final long KM_IN_ONE_AU = 150_000_000L;

    public CelestialObject() {
        this.name = "Soleil";
    }

    public CelestialObject(String name, double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.name = name;
    }

    public CelestialObject(String name, double x, double y, double z, int mass) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.mass = mass;
        this.name = name;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    public String getName() { return name; }
    public int getMass() { return this.mass; }
    public void setMass(int mass) { this.mass = mass; }


    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setZ(double z) { this.z = z; }
    public void setName(String name) { this.name = name; }

    public static double getDistanceBetween(CelestialObject obj1, CelestialObject obj2) {
        return Math.sqrt(
            Math.pow(obj1.x - obj2.x, 2) +
            Math.pow(obj1.y - obj2.y, 2) +
            Math.pow(obj1.z - obj2.z, 2)
        );
    }

    public static double getDistanceBetweenInKm(CelestialObject obj1, CelestialObject obj2) {
        return KM_IN_ONE_AU * getDistanceBetween(obj1, obj2);
    }

    @Override
    public String toString() {
        return String.format("%s is positioned at (%.3f, %.3f, %.3f)", name, x, y, z);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (this.getClass() != o.getClass()) return false;
        CelestialObject other = (CelestialObject) o;
        return Double.compare(this.x, other.x) == 0 &&
               Double.compare(this.y, other.y) == 0 &&
               Double.compare(this.z, other.z) == 0 &&
               Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, x, y, z);
    }
}
