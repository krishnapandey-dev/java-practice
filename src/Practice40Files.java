import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Text files and resource handling. */
public class Practice40Files {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        Path file = Files.createTempFile("java-practice-", ".txt");
        try {
            Files.write(file, Arrays.asList("Java", "Python"), StandardCharsets.UTF_8);
            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
            check(lines.equals(Arrays.asList("Java", "Python")));
            try (java.io.BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                check(reader.readLine().equals("Java"));
            }
        } finally { Files.deleteIfExists(file); }
        System.out.println("PASS: Text files and resource handling");
    }
}
