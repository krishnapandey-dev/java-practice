import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Binary tree traversals. */
public class Practice42Trees {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        class Node { int value; Node left, right; Node(int v) { value = v; } }
        class Tree {
            void inorder(Node n, List<Integer> result) {
                if (n == null) return; inorder(n.left, result); result.add(n.value); inorder(n.right, result);
            }
        }
        Node root = new Node(2); root.left = new Node(1); root.right = new Node(3);
        List<Integer> order = new ArrayList<>(); new Tree().inorder(root, order);
        check(order.equals(Arrays.asList(1, 2, 3)));
        System.out.println("PASS: Binary tree traversals");
    }
}
