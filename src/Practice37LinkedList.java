import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Singly linked lists. */
public class Practice37LinkedList {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Node { int value; Node next; Node(int value) { this.value = value; } }
        Node head = new Node(1); head.next = new Node(2); head.next.next = new Node(3);
        Node previous = null, current = head;
        while (current != null) { Node next = current.next; current.next = previous; previous = current; current = next; }
        check(previous.value == 3); check(previous.next.value == 2);
        check(previous.next.next.value == 1); check(previous.next.next.next == null);
        System.out.println("PASS: Singly linked lists");
    }
}
