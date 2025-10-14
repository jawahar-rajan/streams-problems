package Problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestString {
    static void main() {
        List<String> list = Arrays.asList("Mesut","Saka","Martinelli","Gabriel","Saliba","Gyokeres");
        System.out.println(list.stream().max(Comparator.comparingInt(String::length)).get());
        System.out.println(list.stream()
                .sorted(Comparator.comparing(String::length).reversed()).findFirst().get());
    }
}
