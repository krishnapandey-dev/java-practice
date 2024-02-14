import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Abstract classes and polymorphism. */
public class Practice26Abstraction {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        abstract class Shape { abstract double area(); }
        class Rectangle extends Shape {
            final double width, height;
            Rectangle(double w, double h) { width = w; height = h; }
            double area() { return width * height; }
        }
        Shape shape = new Rectangle(3, 4); check(shape.area() == 12);
        System.out.println("PASS: Abstract classes and polymorphism");
    }
}
