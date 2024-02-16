import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Interfaces and lambdas. */
public class Practice27Interfaces {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        java.util.function.IntBinaryOperator add = (a, b) -> a + b;
        java.util.function.Predicate<String> longWord = word -> word.length() > 4;
        check(add.applyAsInt(3, 4) == 7); check(longWord.test("practice")); check(!longWord.test("java"));
        Runnable task = () -> System.out.println("Runnable exercise"); task.run();
        System.out.println("PASS: Interfaces and lambdas");
    }
}
