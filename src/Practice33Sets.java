import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Sets and duplicate removal. */
public class Practice33Sets {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        Set<Integer> unique = new LinkedHashSet<>(Arrays.asList(3, 1, 3, 2));
        check(new ArrayList<>(unique).equals(Arrays.asList(3, 1, 2)));
        Set<Integer> intersection = new HashSet<>(unique); intersection.retainAll(Arrays.asList(2, 4));
        check(intersection.equals(Collections.singleton(2)));
        check(new TreeSet<>(unique).first() == 1);
        System.out.println("PASS: Sets and duplicate removal");
    }
}
