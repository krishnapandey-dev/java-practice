import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Strings and character operations. */
public class Practice17Strings {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        String text = "  Java Practice  ";
        check(text.trim().equals("Java Practice")); check(text.trim().length() == 13);
        check(text.contains("Practice")); check("java".toUpperCase(Locale.ROOT).equals("JAVA"));
        check("a,b,c".split(",").length == 3); check("Java".charAt(0) == 'J');
        System.out.println("PASS: Strings and character operations");
    }
}
