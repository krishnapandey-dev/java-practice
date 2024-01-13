import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Switch statements. */
public class Practice07Switch {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int day = 6; String kind;
        switch (day) {
            case 1: case 2: case 3: case 4: case 5: kind = "weekday"; break;
            case 6: case 7: kind = "weekend"; break;
            default: kind = "invalid";
        }
        check(kind.equals("weekend"));
        System.out.println("PASS: Switch statements");
    }
}
