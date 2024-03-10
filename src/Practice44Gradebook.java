import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Student gradebook mini project. */
public class Practice44Gradebook {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Gradebook {
            private final Map<String, List<Integer>> grades = new TreeMap<>();
            void add(String name, int mark) {
                if (mark < 0 || mark > 100) throw new IllegalArgumentException("mark out of range");
                grades.computeIfAbsent(name, key -> new ArrayList<>()).add(mark);
            }
            double average(String name) {
                List<Integer> marks = grades.get(name);
                if (marks == null) throw new IllegalArgumentException("unknown student");
                return marks.stream().mapToInt(Integer::intValue).average().getAsDouble();
            }
        }
        Gradebook book = new Gradebook(); book.add("Asha", 70); book.add("Asha", 90);
        check(book.average("Asha") == 80);
        try { book.add("Asha", 101); check(false); } catch (IllegalArgumentException expected) { check(book.average("Asha") == 80); }
        try { book.average("unknown"); check(false); } catch (IllegalArgumentException expected) { /* expected */ }
        System.out.println("PASS: Student gradebook mini project");
    }
}
