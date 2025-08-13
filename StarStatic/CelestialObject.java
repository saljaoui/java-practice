
public class CelestialObject {
    private double x;
    private double y;
    private double z;
    private String name;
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

    public static double getDistanceBetween(CelestialObject defaultStar, CelestialObject earth) {
    double distance = Math.sqrt(
    Math.pow(defaultStar.x - earth.x, 2) +
    Math.pow(defaultStar.y - earth.y, 2) +
    Math.pow(defaultStar.z - earth.z, 2)
    );
    return distance;
    }

    public static double getDistanceBetweenInKm(CelestialObject defaultStar, CelestialObject earth) {
        double distance = getDistanceBetween(defaultStar, earth);
        double distanceInKm = KM_IN_ONE_AU * distance;
        return distanceInKm;
    }


}
