import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: If else and ternary expressions. */
public class Practice06Conditionals {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int score = 76; String grade;
        if (score >= 90) grade = "A"; else if (score >= 60) grade = "B"; else grade = "C";
        check(grade.equals("B"));
        check((score % 2 == 0 ? "even" : "odd").equals("even"));
        check(Math.max(-3, 2) == 2);
        System.out.println("PASS: If else and ternary expressions");
    }
}
