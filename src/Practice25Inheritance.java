import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Inheritance and overriding. */
public class Practice25Inheritance {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Animal { String sound() { return "unknown"; } }
        class Dog extends Animal { @Override String sound() { return "woof"; } }
        class Cat extends Animal { @Override String sound() { return "meow"; } }
        Animal[] animals = {new Dog(), new Cat()};
        check(animals[0].sound().equals("woof")); check(animals[1].sound().equals("meow"));
        System.out.println("PASS: Inheritance and overriding");
    }
}
