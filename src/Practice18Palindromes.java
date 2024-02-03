import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Palindromes and string building. */
public class Practice18Palindromes {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Words {
            boolean palindrome(String word) {
                for (int l = 0, r = word.length() - 1; l < r; l++, r--)
                    if (word.charAt(l) != word.charAt(r)) return false;
                return true;
            }
        }
        Words words = new Words();
        check(words.palindrome("level")); check(words.palindrome("")); check(!words.palindrome("java"));
        check(new StringBuilder("abc").reverse().toString().equals("cba"));
        System.out.println("PASS: Palindromes and string building");
    }
}
