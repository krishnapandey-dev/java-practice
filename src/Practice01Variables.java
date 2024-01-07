import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Variables and primitive types. */
public class Practice01Variables {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int age = 20; double height = 1.80; char initial = 'K'; boolean student = true;
        check(age + 1 == 21); check(height > 1.5); check(initial == 'K' && student);
        long population = 1400000000L; check(population > Integer.MAX_VALUE / 2);
        System.out.println("PASS: Variables and primitive types");
    }
}
