package arrays.p0048;

import java.util.Arrays;

/** 48. 旋转图像 */
public class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int row = 0; row < n; row++) {
            for (int col = row + 1; col < n; col++) {
                int value = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = value;
            }
        }
        for (int[] row : matrix) {
            for (int left = 0, right = n - 1; left < right; left++, right--) {
                int value = row[left];
                row[left] = row[right];
                row[right] = value;
            }
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        new Solution().rotate(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
