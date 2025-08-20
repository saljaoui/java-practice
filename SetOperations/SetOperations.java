import java.util.HashSet;
import java.util.Set;

public class SetOperations {  
public static Set<Integer> union(Set<Integer> set1, Set<Integer> set2) {
    Set<Integer> res = new HashSet<>(set1);
    res.addAll(set2);
    return res;
}

    public static Set<Integer> intersection(Set<Integer> set1, Set<Integer> set2) {
        // your code here
        Set<Integer> res = new HashSet<>();
        for (Integer value : set1) {
            if (set2.contains(value)) {
                res.add(value);
            }
        }
        return res;
    }
} 