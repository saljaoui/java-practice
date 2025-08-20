import java.util.*;
import java.util.Set.*;

public class KeepTheChange {
    public static List<Integer> computeChange(int amount, Set<Integer> coins) {
        // your code here
        List<Integer> list = new ArrayList<>(coins);
        Collections.sort(list);
        return list;
    }
}