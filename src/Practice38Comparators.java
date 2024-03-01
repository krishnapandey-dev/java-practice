import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Comparators and sorting objects. */
public class Practice38Comparators {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        List<String> words = new ArrayList<>(Arrays.asList("pear", "fig", "apple", "kiwi"));
        words.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        check(words.equals(Arrays.asList("fig", "kiwi", "pear", "apple")));
        List<Integer> values = new ArrayList<>(Arrays.asList(1, 3, 2));
        values.sort(Comparator.reverseOrder()); check(values.equals(Arrays.asList(3, 2, 1)));
        System.out.println("PASS: Comparators and sorting objects");
    }
}
