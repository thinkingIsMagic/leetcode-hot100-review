package dp.p0064;

/** 64. 最小路径和 */
public class Solution {
    public int minPathSum(int[][] grid) {
        int cols = grid[0].length;
        int[] best = new int[cols];
        best[0] = grid[0][0];
        for (int col = 1; col < cols; col++) {
            best[col] = best[col - 1] + grid[0][col];
        }
        for (int row = 1; row < grid.length; row++) {
            best[0] += grid[row][0];
            for (int col = 1; col < cols; col++) {
                best[col] = Math.min(best[col], best[col - 1]) + grid[row][col];
            }
        }
        return best[cols - 1];
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
    }
}
