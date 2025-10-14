package Problems;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
    static void main() {
        String s = "helloworld";
        String res = Arrays.stream(s.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(x -> x.getValue() == 1)
                .map(x->x.getKey()).findFirst().get();
        System.out.println(res);
    }
}
