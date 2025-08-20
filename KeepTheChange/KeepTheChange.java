import java.util.*;
import java.util.Set.*;

public class KeepTheChange {
    public static List<Integer> computeChange(int amount, Set<Integer> coins) {
        // your code here
        List<Integer> list = new ArrayList<>(coins);
        list.sort(Collections.reverseOrder());

        List<Integer> res = new ArrayList();
        int max = 0;
        int i = 0;

        while (max < amount && i < list.size()) {
            if (max + list.get(i) <= amount) {
                max += list.get(i);
                res.add(list.get(i));
            } else {
                i += 1;
            }
        }

        return res;
    }
}