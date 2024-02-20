import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Generic classes. */
public class Practice31Generics {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Box<T> {
            private final T value; Box(T value) { this.value = value; } T get() { return value; }
        }
        Box<String> word = new Box<>("Java"); Box<Integer> number = new Box<>(42);
        check(word.get().length() == 4); check(number.get() == 42);
        List<? extends Number> numbers = Arrays.asList(1, 2.5); check(numbers.size() == 2);
        System.out.println("PASS: Generic classes");
    }
}
