package backtrack.p0051;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** 51. N 皇后 */
public class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
        place(0, board, new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1], result);
        return result;
    }

    private void place(int row, char[][] board, boolean[] columns, boolean[] down,
                       boolean[] up, List<List<String>> result) {
        int n = board.length;
        if (row == n) {
            List<String> solution = new ArrayList<>(n);
            for (char[] line : board) {
                solution.add(new String(line));
            }
            result.add(solution);
            return;
        }
        for (int col = 0; col < n; col++) {
            int a = row - col + n - 1;
            int b = row + col;
            if (columns[col] || down[a] || up[b]) {
                continue;
            }
            columns[col] = down[a] = up[b] = true;
            board[row][col] = 'Q';
            place(row + 1, board, columns, down, up, result);
            board[row][col] = '.';
            columns[col] = down[a] = up[b] = false;
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().solveNQueens(4));
    }
}
