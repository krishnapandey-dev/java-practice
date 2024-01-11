import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Bitwise operators. */
public class Practice05Bitwise {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        check((5 & 3) == 1); check((5 | 3) == 7); check((5 ^ 3) == 6);
        check((1 << 4) == 16); check((16 >> 2) == 4);
        int permissions = 0; permissions |= 2; check((permissions & 2) != 0);
        permissions &= ~2; check(permissions == 0);
        System.out.println("PASS: Bitwise operators");
    }
}
