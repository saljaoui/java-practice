import java.util.Objects;

public class CelestialObject {
    public double x;
    public double y;
    public double z;
    public String name;
    public static final long KM_IN_ONE_AU = 150_000_000;

    public CelestialObject() {
        this.name = "Soleil";
    }

    public CelestialObject(String name, double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.name = name;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    public String getName() { return name; }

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

    public String toString() {
        return String.format("%s is positioned at (%.3f, %.3f, %.3f)", name, x, y, z);
    }

    public boolean equals(CelestialObject earth) {
        if (this == null || earth == null) return false; 
        if (this.getClass() != earth.getClass()) return false;

        return this.name == earth.name &&
        this.x == earth.x &&
        this.y == earth.y &&
        this.z == earth.z;
    }

    public int hashCode() {
        return Objects.hash(x, y, z, name);
    }
}

