import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Maps and frequency counting. */
public class Practice34Maps {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        Map<Character, Integer> frequency = new HashMap<>();
        for (char c : "banana".toCharArray()) frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        check(frequency.get('a') == 3); check(frequency.get('n') == 2); check(!frequency.containsKey('z'));
        frequency.remove('b'); check(frequency.size() == 2);
        System.out.println("PASS: Maps and frequency counting");
    }
}
