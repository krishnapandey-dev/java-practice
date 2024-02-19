import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Exception handling. */
public class Practice30Exceptions {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int recovered = 0;
        try { Integer.parseInt("invalid"); check(false); }
        catch (NumberFormatException expected) { recovered++; }
        finally { recovered++; }
        check(recovered == 2);
        try { Objects.requireNonNull(null, "required"); check(false); }
        catch (NullPointerException expected) { check(expected.getMessage().equals("required")); }
        System.out.println("PASS: Exception handling");
    }
}
