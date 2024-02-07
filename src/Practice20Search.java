import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Linear and binary search. */
public class Practice20Search {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int[] values = {-5, 0, 3, 7, 12}; int linear = -1;
        for (int i = 0; i < values.length; i++) if (values[i] == 7) { linear = i; break; }
        check(linear == 3);
        int low = 0, high = values.length - 1, found = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (values[mid] == 3) { found = mid; break; }
            if (values[mid] < 3) low = mid + 1; else high = mid - 1;
        }
        check(found == 2); check(Arrays.binarySearch(values, 99) < 0);
        System.out.println("PASS: Linear and binary search");
    }
}
