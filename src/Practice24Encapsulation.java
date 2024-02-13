import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Encapsulation and validation. */
public class Practice24Encapsulation {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Counter {
            private int value;
            void add(int amount) {
                if (amount < 0) throw new IllegalArgumentException("negative amount");
                value += amount;
            }
            int get() { return value; }
        }
        Counter counter = new Counter(); counter.add(5); check(counter.get() == 5);
        try { counter.add(-1); check(false); } catch (IllegalArgumentException expected) { check(counter.get() == 5); }
        System.out.println("PASS: Encapsulation and validation");
    }
}
