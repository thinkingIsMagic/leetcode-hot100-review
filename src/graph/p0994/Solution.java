package graph.p0994;

import java.util.ArrayDeque;
import java.util.Queue;

/** 994. 腐烂的橘子 */
public class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int fresh = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == 2) {
                    queue.add(row * cols + col);
                } else if (grid[row][col] == 1) {
                    fresh++;
                }
            }
        }
        int[] step = {0, 1, 0, -1, 0};
        int minutes = 0;
        while (fresh > 0 && !queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int cell = queue.remove();
                for (int d = 0; d < 4; d++) {
                    int r = cell / cols + step[d];
                    int c = cell % cols + step[d + 1];
                    if (r >= 0 && r < rows && c >= 0 && c < cols && grid[r][c] == 1) {
                        grid[r][c] = 2;
                        fresh--;
                        queue.add(r * cols + c);
                    }
                }
            }
            minutes++;
        }
        return fresh == 0 ? minutes : -1;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
    }
}
