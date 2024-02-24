import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: ArrayList operations. */
public class Practice32Arraylist {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        List<String> names = new ArrayList<>(Arrays.asList("Asha", "Ravi", "Asha"));
        names.remove("Asha"); names.add(0, "KP");
        check(names.equals(Arrays.asList("KP", "Ravi", "Asha")));
        names.set(1, "Neha"); check(names.contains("Neha"));
        names.removeIf(name -> name.startsWith("A")); check(names.size() == 2);
        System.out.println("PASS: ArrayList operations");
    }
}
