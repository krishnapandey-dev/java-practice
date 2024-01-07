import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Arithmetic operators. */
public class Practice02Arithmetic {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int a = 17, b = 5;
        check(a + b == 22); check(a - b == 12); check(a * b == 85);
        check(a / b == 3); check(a % b == 2); check((double) a / b == 3.4);
        System.out.println("PASS: Arithmetic operators");
    }
}
