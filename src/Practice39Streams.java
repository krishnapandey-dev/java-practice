import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Streams and reductions. */
public class Practice39Streams {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        List<Integer> values = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> squares = values.stream().filter(n -> n % 2 == 0).map(n -> n * n).collect(Collectors.toList());
        check(squares.equals(Arrays.asList(4, 16, 36)));
        check(values.stream().reduce(0, Integer::sum) == 21);
        check(Stream.<Integer>empty().reduce(0, Integer::sum) == 0);
        System.out.println("PASS: Streams and reductions");
    }
}
