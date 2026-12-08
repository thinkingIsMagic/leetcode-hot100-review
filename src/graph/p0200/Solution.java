package graph.p0200;

import java.util.ArrayDeque;
import java.util.Queue;

/** 200. 岛屿数量 */
public class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[] step = {0, 1, 0, -1, 0};
        Queue<Integer> queue = new ArrayDeque<>();
        int islands = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] != '1') {
                    continue;
                }
                islands++;
                grid[row][col] = '0';
                queue.add(row * cols + col);
                while (!queue.isEmpty()) {
                    int cell = queue.remove();
                    for (int d = 0; d < 4; d++) {
                        int r = cell / cols + step[d];
                        int c = cell % cols + step[d + 1];
                        if (r >= 0 && r < rows && c >= 0 && c < cols && grid[r][c] == '1') {
                            grid[r][c] = '0';
                            queue.add(r * cols + c);
                        }
                    }
                }
            }
        }
        return islands;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        char[][] grid = {"11000".toCharArray(), "11000".toCharArray(),
                         "00100".toCharArray(), "00011".toCharArray()};
        System.out.println(new Solution().numIslands(grid));
    }
}
