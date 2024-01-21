import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Nested loops and patterns. */
public class Practice10NestedLoops {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        StringBuilder triangle = new StringBuilder();
        for (int row = 1; row <= 3; row++) {
            for (int col = 0; col < row; col++) triangle.append('*');
            triangle.append('\n');
        }
        check(triangle.toString().equals("*\n**\n***\n"));
        System.out.println("PASS: Nested loops and patterns");
    }
}
