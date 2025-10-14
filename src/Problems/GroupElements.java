package Problems;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupElements {
    static void main() {
        List<String> list = Arrays.asList("apple","banana","apple","cherry","guava","apple","banana");
        Map<String, Long> collect = list.stream()
                .collect(Collectors.groupingBy(x -> x, LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);

        Map<String, Integer> collect1 = list.stream()
                .collect(Collectors.toMap(k -> k, v -> 1, (x, y) -> x + y));
        System.out.println(collect1);
    }
}
