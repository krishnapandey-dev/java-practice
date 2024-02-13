import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Classes and constructors. */
public class Practice23Classes {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Student {
            final String name; final int marks;
            Student(String name, int marks) { this.name = name; this.marks = marks; }
            boolean passed() { return marks >= 40; }
        }
        Student one = new Student("Asha", 80), two = new Student("Ravi", 30);
        check(one.passed()); check(!two.passed()); check(one.name.equals("Asha"));
        System.out.println("PASS: Classes and constructors");
    }
}
