import java.util.stream.Stream;
import java.util.*;

public class StreamMap {
    public static Integer sumOfStringLength(Stream<String> s) {
        // your code here

        int count = 0;
        List<String> list = s.toList();
        for (String d : list) {
            count += d.length();
        }

        return count;
    }

    public static List<String> upperCaseAllString(Stream<String> s) {
    // your code here
    List<String> res = new ArrayList<>();

           List<String> list = s.toList();
        for (String d : list) {
            res.add(d.toUpperCase());
        }
        return res;
    }

    public static Set<Integer> uniqIntValuesGreaterThan42(Stream<Double> s) {
    // your code here
    Set<Integer> res = new HashSet<>();
    List<Double> list = s.toList();
    for (Double d : list) {
        if (d > 42) {
            res.add(d.intValue()); // convert double → int
        }
    }
    return res;

    }
}