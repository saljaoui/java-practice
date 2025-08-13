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

    
}