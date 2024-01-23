import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Methods and overloading. */
public class Practice12Methods {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Calculator {
            int add(int a, int b) { return a + b; }
            double add(double a, double b) { return a + b; }
            int square(int n) { return n * n; }
        }
        Calculator calc = new Calculator();
        check(calc.add(2, 3) == 5); check(calc.add(1.5, 2.5) == 4.0);
        check(calc.square(-4) == 16);
        System.out.println("PASS: Methods and overloading");
    }
}
