import java.util.List;
import java.util.*;

public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        // your code here
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i) == value) {
                return i;
            }
        }
        return null;
    }
    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        // your code here
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == value) {
                return i;
            }
        }
        return null;
    }
    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
        // your code here
        List<Integer> listRes = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == value) {
                listRes.add(i);
            }
        }
        return listRes;
    }
}