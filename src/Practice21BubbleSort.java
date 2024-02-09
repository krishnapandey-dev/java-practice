import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Bubble sort. */
public class Practice21BubbleSort {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int[] values = {5, -1, 5, 0, 2};
        for (int end = values.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) if (values[i] > values[i + 1]) {
                int tmp = values[i]; values[i] = values[i + 1]; values[i + 1] = tmp; swapped = true;
            }
            if (!swapped) break;
        }
        check(Arrays.equals(values, new int[]{-1, 0, 2, 5, 5}));
        System.out.println("PASS: Bubble sort");
    }
}
