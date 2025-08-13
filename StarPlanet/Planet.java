import java.util.Objects;


public class Planet extends CelestialObject {
    private Star centerStar;
    
    public Planet() {
        super("Soleil", 0, 0, 0);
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

    public boolean equals(Planet obj) {
        if (!super.equals(obj)) return false;
        return this.centerStar.equals(obj.centerStar);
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

    //     void object_constructor() {

    //     try {
    //         Constructor<Planet> constructor = Planet.class.getDeclaredConstructor();
    //         Constructor<Planet> constructorFull = Planet.class.getDeclaredConstructor(String.class, double.class, double.class, double.class, Star.class);
    //         Constructor<Star> constructorStar = Star.class.getDeclaredConstructor(String.class, double.class, double.class, double.class, double.class);
    //         Star star = constructorStar.newInstance("Aldebarran", 3278.12, 4893.3289, 192.32, 329.32);
    //         Planet planet = constructor.newInstance();
    //         Planet planetFull = constructorFull.newInstance("Tatooine", 12.389, 48398.12, -123.843, star);

    //         assertThat(planet.getX())
    //                 .withFailMessage("x should be %f but was %f", 0.0, star.getX())
    //                 .isEqualTo(0.0);
    //         assertThat(planet.getY())
    //                 .withFailMessage("y should be %f but was %f", 0.0, star.getY())
    //                 .isEqualTo(0.0);
    //         assertThat(planet.getZ())
    //                 .withFailMessage("z should be %f but was %f", 0.0, star.getZ())
    //                 .isEqualTo(0.0);
    //         assertThat(planet.getName())
    //                 .withFailMessage("name should be `Soleil` but was `%s`", star.getName())
    //                 .isEqualTo("Soleil");
    //         assertThat(planet.getCenterStar())
    //                 .withFailMessage("centerStar is not correct")
    //                 .isEqualTo(new Star());

    //         assertThat(planetFull.getX())
    //                 .withFailMessage("x should be %f but was %f", 12.389, star.getX())
    //                 .isEqualTo(12.389);
    //         assertThat(planetFull.getY())
    //                 .withFailMessage("y should be %f but was %f", 48398.12, star.getY())
    //                 .isEqualTo(48398.12);
    //         assertThat(planetFull.getZ())
    //                 .withFailMessage("z should be %f but was %f", -123.843, star.getZ())
    //                 .isEqualTo(-123.843);
    //         assertThat(planetFull.getName())
    //                 .withFailMessage("name should be `Tatooine` but was `%s`", star.getName())
    //                 .isEqualTo("Tatooine");
    //         assertThat(planetFull.getCenterStar())
    //                 .withFailMessage("centerStar is not correct")
    //                 .isEqualTo(star);

    //     } catch (IllegalAccessException | NoSuchMethodException | InstantiationException |
    //              InvocationTargetException e) {
    //         fail("Star is not correctly defined", e);
    //     }
    // }
