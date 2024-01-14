import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: For loops and accumulators. */
public class Practice08ForLoops {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int sum = 0, factorial = 1;
        for (int i = 1; i <= 10; i++) sum += i;
        for (int i = 1; i <= 5; i++) factorial *= i;
        check(sum == 55); check(factorial == 120);
        int empty = 0; for (int i = 0; i < 0; i++) empty++; check(empty == 0);
        System.out.println("PASS: For loops and accumulators");
    }
}
