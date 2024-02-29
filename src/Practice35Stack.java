import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Stacks and balanced brackets. */
public class Practice35Stack {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Brackets {
            boolean balanced(String text) {
                Deque<Character> stack = new ArrayDeque<>();
                for (char c : text.toCharArray()) {
                    if (c == '(') stack.push(c);
                    else if (c == ')') { if (stack.isEmpty()) return false; stack.pop(); }
                }
                return stack.isEmpty();
            }
        }
        Brackets b = new Brackets(); check(b.balanced("(a(b)c)")); check(b.balanced(""));
        check(!b.balanced(")(")); check(!b.balanced("(("));
        System.out.println("PASS: Stacks and balanced brackets");
    }
}
