import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Graph breadth first search. */
public class Practice43Graphs {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(0, Arrays.asList(1, 2)); graph.put(1, Arrays.asList(0, 3));
        graph.put(2, Arrays.asList(0)); graph.put(3, Arrays.asList(1));
        Queue<Integer> queue = new ArrayDeque<>(); Set<Integer> visited = new LinkedHashSet<>();
        queue.offer(0); visited.add(0);
        while (!queue.isEmpty()) for (int next : graph.get(queue.poll()))
            if (visited.add(next)) queue.offer(next);
        check(new ArrayList<>(visited).equals(Arrays.asList(0, 1, 2, 3)));
        System.out.println("PASS: Graph breadth first search");
    }
}
