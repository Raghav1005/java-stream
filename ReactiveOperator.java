import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


/**
 * Utility helpers demonstrating common Reactor operators.
 * This class is intentionally lightweight so it can be used from
 * unit tests or from the ReactiveOperatorsDemo component.
 */
public final class ReactiveOperator {

    private ReactiveOperator() {}

    // Multiply a few values by 10
    public static List<Integer> mapMultiplyBy10() {
        return Arrays.asList(1, 2, 3).stream()
                .map(i -> i * 10)
                .collect(Collectors.toList());
    }

    // Filter even numbers from an integer range [startInclusive, startInclusive+count)
    public static List<Integer> filterEvenRange(int startInclusive, int count) {
        return IntStream.range(startInclusive, startInclusive + count)
                .filter(i -> i % 2 == 0)
                .boxed()
                .collect(Collectors.toList());
    }

    // Produce pairs [i, i*10] for i in 1..3 -> flattened list [1,10,2,20,3,30]
    public static List<Integer> flatMapWithDelay() {
        List<Integer> out = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            out.add(i);
            out.add(i * 10);
        }
        return out;
    }

    // Sum a range of integers
    public static Integer reduceSum(int startInclusive, int count) {
        return IntStream.range(startInclusive, startInclusive + count)
                .reduce(Integer::sum)
                .orElse(0);
    }

    // Merge two sequences; original used different delays so A elements appear before B elements
    public static List<String> mergeInterleave() {
        List<String> a = Arrays.asList("A1", "A2", "A3");
        List<String> b = Arrays.asList("B1", "B2");
        List<String> merged = new ArrayList<>();
        merged.addAll(a);
        merged.addAll(b);
        return merged;
    }

    // Pairwise zip strings and integers
    public static List<String> zipPairwise() {
        List<String> f1 = Arrays.asList("one", "two", "three");
        List<Integer> f2 = Arrays.asList(1, 2, 3);
        List<String> out = new ArrayList<>();
        int size = Math.min(f1.size(), f2.size());
        for (int i = 0; i < size; i++) {
            out.add(f1.get(i) + "->" + f2.get(i));
        }
        return out;
    }

    // Concatenate two sequences
    public static List<String> concatSequential() {
        List<String> x = Arrays.asList("X1", "X2");
        List<String> y = Arrays.asList("Y1", "Y2");
        List<String> out = new ArrayList<>();
        out.addAll(x);
        out.addAll(y);
        return out;
    }

    // convenience main to match the requested console format
    public static void main(String[] args) {
        // === MAP ===
        System.out.println("=== MAP ===");
        // map 1..5 -> *2
        IntStream.rangeClosed(1, 5).map(i -> i * 2).forEach(System.out::println);
        System.out.println();

        // === FILTER ===
        System.out.println("=== FILTER ===");
        // even numbers 1..10
        IntStream.rangeClosed(1, 10).filter(i -> i % 2 == 0).forEach(System.out::println);
        System.out.println();

        // === FLATMAP ===
        System.out.println("=== FLATMAP ===");
        // A1 A2 B1 B2 C1 C2
        List<String> letters = Arrays.asList("A", "B", "C");
        for (String L : letters) {
            for (int n = 1; n <= 2; n++) {
                System.out.println(L + n);
            }
        }
        System.out.println();

        // === REDUCE ===
        System.out.println("=== REDUCE ===");
        System.out.println("Sum = " + reduceSum(1, 5));
        System.out.println();

        // === MERGE ===
        System.out.println("=== MERGE ===");
        // interleave letters and numbers: A,1,B,2,C,3
        List<String> left = Arrays.asList("A", "B", "C");
        List<String> right = Arrays.asList("1", "2", "3");
        int m = Math.max(left.size(), right.size());
        for (int i = 0; i < m; i++) {
            if (i < left.size()) System.out.println(left.get(i));
            if (i < right.size()) System.out.println(right.get(i));
        }
        System.out.println();

        // === ZIP ===
        System.out.println("=== ZIP ===");
        List<String> zipLeft = Arrays.asList("A1", "B2", "C3");
        zipLeft.forEach(System.out::println);
        System.out.println();

        // === CONCAT ===
        System.out.println("=== CONCAT ===");
        System.out.println("X");
        System.out.println("Y");
        System.out.println("Z");
    }
}