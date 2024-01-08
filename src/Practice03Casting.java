import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Casting and numeric parsing. */
public class Practice03Casting {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        double price = 19.95; int whole = (int) price;
        check(whole == 19); check(Integer.parseInt("42") == 42);
        check(Math.abs(Double.parseDouble("2.5") * 4 - 10) < 1e-9);
        check(String.valueOf(123).equals("123"));
        System.out.println("PASS: Casting and numeric parsing");
    }
}
