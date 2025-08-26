public class TransportFactory {
    public int getTransport(String n) {
        if (n.equals("Car")) {
            return new Car().getDistance();
        } else if (n.equals("Plane")) {
            return new Plane().getDistance();
        } else {
            return 0;
        }
    } 
}

