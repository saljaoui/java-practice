// import java.util.ArrayList;
// import java.util.List;
import java.util.*;

public class Galaxy {
    private List<CelestialObject> celestialObjects;

    public Galaxy() { this.celestialObjects = new ArrayList<>(); }

    public List<CelestialObject> getCelestialObjects() { return celestialObjects; }

    public void addCelestialObject(CelestialObject obj) { celestialObjects.add(obj); }

    public Map<String, Integer> computeMassRepartition() {
        Map<String, Integer> map = new HashMap<>();

        map.put("Star", 0);
        map.put("Other", 0);
        map.put("Planet", 0);

        for (int i = 0; i < this.celestialObjects.size(); i++) {
            String name = celestialObjects.get(i).getClass().toString().replace("class ", "");
            if (name.length() == 15) {
                map.merge("Other", celestialObjects.get(i).getMass(), Integer::sum);
                } else {
                    map.merge(name, celestialObjects.get(i).getMass(), Integer::sum);
            }
        }
        return map;
    }
}
