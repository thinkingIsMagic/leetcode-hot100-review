package backtrack.p0079;

/** 79. 单词搜索 */
public class Solution {
    public boolean exist(char[][] board, String word) {
        if (word.length() > board.length * board[0].length) {
            return false;
        }
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (match(board, word, row, col, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean match(char[][] board, String word, int row, int col, int index) {
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length
                || board[row][col] != word.charAt(index)) {
            return false;
        }
        if (index + 1 == word.length()) {
            return true;
        }
        char saved = board[row][col];
        board[row][col] = '#';
        boolean found = match(board, word, row + 1, col, index + 1)
                || match(board, word, row - 1, col, index + 1)
                || match(board, word, row, col + 1, index + 1)
                || match(board, word, row, col - 1, index + 1);
        board[row][col] = saved;
        return found;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        char[][] board = {"ABCE".toCharArray(), "SFCS".toCharArray(), "ADEE".toCharArray()};
        System.out.println(new Solution().exist(board, "ABCCED"));
    }
}
