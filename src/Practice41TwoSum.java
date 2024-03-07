import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Two sum with a hash map. */
public class Practice41TwoSum {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Search {
            int[] pair(int[] values, int target) {
                Map<Integer, Integer> seen = new HashMap<>();
                for (int i = 0; i < values.length; i++) {
                    Integer previous = seen.get(target - values[i]);
                    if (previous != null) return new int[]{previous, i};
                    seen.put(values[i], i);
                }
                return new int[0];
            }
        }
        Search search = new Search();
        check(Arrays.equals(search.pair(new int[]{2, 7, 11}, 9), new int[]{0, 1}));
        check(Arrays.equals(search.pair(new int[]{3, 3}, 6), new int[]{0, 1}));
        check(search.pair(new int[]{1}, 8).length == 0);
        System.out.println("PASS: Two sum with a hash map");
    }
}
