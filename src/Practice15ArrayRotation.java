import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Array reversal and rotation. */
public class Practice15ArrayRotation {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int[] values = {1, 2, 3, 4};
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            int tmp = values[left]; values[left] = values[right]; values[right] = tmp;
        }
        check(Arrays.equals(values, new int[]{4, 3, 2, 1}));
        int last = values[values.length - 1];
        for (int i = values.length - 1; i > 0; i--) values[i] = values[i - 1];
        values[0] = last; check(Arrays.equals(values, new int[]{1, 4, 3, 2}));
        System.out.println("PASS: Array reversal and rotation");
    }
}
