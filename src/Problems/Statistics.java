package Problems;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.stream.Collectors;

public class Statistics {
    static void main() {
        int[] arr ={1,5,3,6,7,2,9,4,8};
        IntSummaryStatistics collect = Arrays.stream(arr).boxed()
                .collect(Collectors.summarizingInt(x -> x));
        System.out.println("max : "+collect.getMax());
        System.out.println("avg : "+collect.getAverage());
        System.out.println("min : "+collect.getMin());
        System.out.println("sum : "+collect.getSum());
        System.out.println("count : "+collect.getCount());

    }
}
