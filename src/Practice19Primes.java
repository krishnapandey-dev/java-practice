import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Prime numbers and divisibility. */
public class Practice19Primes {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Numbers {
            boolean prime(int n) {
                if (n < 2) return false;
                for (int divisor = 2; divisor <= n / divisor; divisor++)
                    if (n % divisor == 0) return false;
                return true;
            }
        }
        Numbers numbers = new Numbers();
        check(numbers.prime(2)); check(numbers.prime(97)); check(!numbers.prime(1)); check(!numbers.prime(49));
        System.out.println("PASS: Prime numbers and divisibility");
    }
}
