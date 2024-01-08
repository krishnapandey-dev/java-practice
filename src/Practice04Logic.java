import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Comparison and logical operators. */
public class Practice04Logic {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int age = 21; boolean id = true;
        check(age >= 18 && id); check(!(age < 18)); check(age != 20);
        boolean weekend = false, holiday = true; check(weekend || holiday);
        String absent = null; check(absent == null || absent.isEmpty());
        System.out.println("PASS: Comparison and logical operators");
    }
}
