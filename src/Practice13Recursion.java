import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Recursion and base cases. */
public class Practice13Recursion {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Recursion {
            int factorial(int n) {
                if (n < 0) throw new IllegalArgumentException("negative input");
                return n < 2 ? 1 : n * factorial(n - 1);
            }
            int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }
        }
        Recursion r = new Recursion();
        check(r.factorial(0) == 1); check(r.factorial(6) == 720); check(r.gcd(48, 18) == 6);
        System.out.println("PASS: Recursion and base cases");
    }
}
