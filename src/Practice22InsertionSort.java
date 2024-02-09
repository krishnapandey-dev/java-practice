import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Insertion sort. */
public class Practice22InsertionSort {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int[] values = {9, 3, -2, 3, 1};
        for (int i = 1; i < values.length; i++) {
            int key = values[i], pos = i - 1;
            while (pos >= 0 && values[pos] > key) { values[pos + 1] = values[pos]; pos--; }
            values[pos + 1] = key;
        }
        check(Arrays.equals(values, new int[]{-2, 1, 3, 3, 9}));
        System.out.println("PASS: Insertion sort");
    }
}
