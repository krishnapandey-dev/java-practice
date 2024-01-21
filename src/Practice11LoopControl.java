import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Break and continue. */
public class Practice11LoopControl {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int sum = 0;
        for (int i = 1; i < 20; i++) {
            if (i == 10) break;
            if (i % 2 == 0) continue;
            sum += i;
        }
        check(sum == 25);
        System.out.println("PASS: Break and continue");
    }
}
