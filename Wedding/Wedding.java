import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Wedding {
    public static Map<String, String> createCouple(Set<String> first, Set<String> second) {
        // your code here
        List<String> list1 = new ArrayList<>(first);
        List<String> list2 = new ArrayList<>(second);
        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < Math.min(list1.size(), list2.size()) ; i++) {
            map.put(list1.get(i), list2.get(i));
        }
        return map;
    }
}