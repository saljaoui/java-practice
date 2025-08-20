import java.util.*;
import java.util.stream.*;
import java.lang.StringBuilder;

public class StreamCollect {
    public static Map<Character, List<String>> mapByFirstLetter(Stream<String> s) {
        return s.collect(Collectors.groupingBy(str -> str.toUpperCase().charAt(0)));
    }


    public static Map<Integer, Optional<Integer>> getMaxByModulo4(Stream<Integer> s) {
        Map<Integer, Optional<Integer>> map = new HashMap<>();
        s.forEach((d) -> {
            int mod = d % 4;
            Optional<Integer> currentMax = map.getOrDefault(mod, Optional.empty());
            map.put(mod, currentMax.map(max -> Math.max(max, d)).or(() -> Optional.of(d)));
        });
        return map;
    }

    public static String orderAndConcatWithSharp(Stream<String> s) {
        return String.format("##{%s}", s.sorted().collect(Collectors.joining(" # ")));
    }
}