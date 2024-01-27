import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Arrays and aggregate values. */
public class Practice14Arrays {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int[] values = {-8, 4, 10, -2}; int sum = 0, maximum = Integer.MIN_VALUE;
        for (int value : values) { sum += value; maximum = Math.max(maximum, value); }
        check(sum == 4); check(maximum == 10); check(values.length == 4);
        int[] copy = Arrays.copyOf(values, values.length); copy[0] = 99; check(values[0] == -8);
        System.out.println("PASS: Arrays and aggregate values");
    }
}
