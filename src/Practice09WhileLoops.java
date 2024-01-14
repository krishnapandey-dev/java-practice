import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: While and do while loops. */
public class Practice09WhileLoops {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int number = 1204, digitSum = 0;
        while (number > 0) { digitSum += number % 10; number /= 10; }
        check(digitSum == 7);
        int n = 0, digits = 0; do { digits++; n /= 10; } while (n > 0);
        check(digits == 1);
        System.out.println("PASS: While and do while loops");
    }
}
