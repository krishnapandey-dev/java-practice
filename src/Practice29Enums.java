import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Enums and value equality. */
public class Practice29Enums {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        check(java.time.DayOfWeek.MONDAY.getValue() == 1);
        check(java.time.DayOfWeek.valueOf("FRIDAY") == java.time.DayOfWeek.FRIDAY);
        String first = new String("practice"), second = new String("practice");
        check(first != second); check(first.equals(second));
        check(Objects.equals(null, null)); check(!Objects.equals(null, "value"));
        System.out.println("PASS: Enums and value equality");
    }
}
