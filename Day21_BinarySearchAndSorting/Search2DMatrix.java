package Day21_BinarySearchAndSorting;

/**
 * LeetCode 74: Search a 2D Matrix
 *
 * Complexity:
 * - Row-wise Scan: O(M + N) time, O(1) space.
 * - Virtual 1D Binary Search: O(log(M * N)) time, O(1) space.
 */
public class Search2DMatrix {

    public static boolean searchMatrixStaircase(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return false;
        int r = 0, c = matrix[0].length - 1;
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) return true;
            if (matrix[r][c] > target) c--;
            else r++;
        }
        return false;
    }

    public static boolean searchMatrixBinary(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return false;
        int m = matrix.length, n = matrix[0].length;
        int left = 0, right = m * n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = matrix[mid / n][mid % n];
            if (val == target) return true;
            if (val < target) left = mid + 1;
            else right = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        assert searchMatrixStaircase(mat, 3) : "Staircase should find 3";
        assert searchMatrixBinary(mat, 3) : "Binary should find 3";
        assert !searchMatrixBinary(mat, 13) : "Binary should not find 13";
        assert searchMatrixBinary(mat, 60) : "Last element";
        assert !searchMatrixBinary(new int[][]{}, 1) : "Empty matrix";
        assert !searchMatrixBinary(null, 1) : "Null matrix";
        assert searchMatrixBinary(new int[][]{{5}}, 5) : "1x1 match";

        System.out.println("Execution completed successfully for Search2DMatrix.");
    }
}
