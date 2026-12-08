package arrays.p0073;

import java.util.Arrays;

/** 73. 矩阵置零 */
public class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean clearFirstRow = false;
        boolean clearFirstCol = false;
        for (int col = 0; col < cols; col++) {
            clearFirstRow |= matrix[0][col] == 0;
        }
        for (int row = 0; row < rows; row++) {
            clearFirstCol |= matrix[row][0] == 0;
        }
        for (int row = 1; row < rows; row++) {
            for (int col = 1; col < cols; col++) {
                if (matrix[row][col] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][col] = 0;
                }
            }
        }
        for (int row = 1; row < rows; row++) {
            for (int col = 1; col < cols; col++) {
                if (matrix[row][0] == 0 || matrix[0][col] == 0) {
                    matrix[row][col] = 0;
                }
            }
            if (clearFirstCol) {
                matrix[row][0] = 0;
            }
        }
        if (clearFirstRow) {
            Arrays.fill(matrix[0], 0);
        } else if (clearFirstCol) {
            matrix[0][0] = 0;
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        int[][] matrix = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        new Solution().setZeroes(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
