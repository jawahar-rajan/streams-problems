package Problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestStringLength {
    static void main() {
        List<String> list = Arrays.asList("Mesut","Saka","Martinelli","Gabriel","Saliba","Gyokeres");
        System.out.println(list.stream().map(x->x.length())
                .max(Comparator.comparingInt(x->x)).get());
        System.out.println(list.stream().map(x->x.length())
                .sorted(Comparator.reverseOrder()).findFirst().get());
    }
}
