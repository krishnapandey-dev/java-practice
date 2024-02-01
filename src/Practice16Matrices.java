import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.*;

/** Practice: Matrices and transpose. */
public class Practice16Matrices {
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Exercise check failed");
    }
    public static void main(String[] args) throws Exception {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}}; int[][] transpose = new int[3][2];
        for (int r = 0; r < 2; r++) for (int c = 0; c < 3; c++) transpose[c][r] = matrix[r][c];
        check(Arrays.deepEquals(transpose, new int[][]{{1, 4}, {2, 5}, {3, 6}}));
        System.out.println("PASS: Matrices and transpose");
    }
}
