package backtrack.p0022;

import java.util.ArrayList;
import java.util.List;

/** 22. 括号生成 */
public class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> answer = new ArrayList<>();
        generate(new char[2 * n], 0, 0, n, answer);
        return answer;
    }

    private void generate(char[] path, int open, int close, int n, List<String> answer) {
        if (close == n) {
            answer.add(new String(path));
            return;
        }
        if (open < n) {
            path[open + close] = '(';
            generate(path, open + 1, close, n, answer);
        }
        if (close < open) {
            path[open + close] = ')';
            generate(path, open, close + 1, n, answer);
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().generateParenthesis(3));
    }
}
