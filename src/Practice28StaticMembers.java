import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Static members and constants. */
public class Practice28StaticMembers {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Constants { static final int SECONDS_PER_MINUTE = 60; }
        check(Constants.SECONDS_PER_MINUTE * 3 == 180);
        check(Integer.max(3, 8) == 8); check(Math.abs(-7) == 7);
        check(Integer.toBinaryString(10).equals("1010"));
        System.out.println("PASS: Static members and constants");
    }
}
