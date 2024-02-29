import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Queues and priority queues. */
public class Practice36Queues {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        Queue<String> queue = new ArrayDeque<>(); queue.offer("first"); queue.offer("second");
        check(queue.poll().equals("first")); check(queue.peek().equals("second"));
        queue.poll(); check(queue.poll() == null);
        PriorityQueue<Integer> priority = new PriorityQueue<>(Arrays.asList(8, 2, 5));
        check(priority.poll() == 2); check(priority.poll() == 5);
        System.out.println("PASS: Queues and priority queues");
    }
}
