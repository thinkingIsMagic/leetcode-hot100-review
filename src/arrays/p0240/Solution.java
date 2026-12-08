package arrays.p0240;

/** 240. 搜索二维矩阵 II */
public class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length - 1;
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            }
            if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }
        return false;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        int[][] matrix = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};
        System.out.println(new Solution().searchMatrix(matrix, 6));
    }
}
