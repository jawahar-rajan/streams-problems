package Problems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SeparateIntoEvenOdd {
    static void main() {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        List<List<Integer>> list = Arrays.stream(arr).boxed()
                .collect(Collectors.partitioningBy(x -> x % 2 == 0))
                .entrySet().stream().map(x -> x.getValue()).toList();
        System.out.println(list);
    }
}
