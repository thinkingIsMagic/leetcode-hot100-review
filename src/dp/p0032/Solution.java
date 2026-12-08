package dp.p0032;

/** 32. 最长有效括号 */
public class Solution {
    public int longestValidParentheses(String s) {
        int[] dp = new int[s.length()];
        int best = 0;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != ')') {
                continue;
            }
            int open = i - dp[i - 1] - 1;
            if (open >= 0 && s.charAt(open) == '(') {
                dp[i] = dp[i - 1] + 2 + (open > 0 ? dp[open - 1] : 0);
                best = Math.max(best, dp[i]);
            }
        }
        return best;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().longestValidParentheses(")()())"));
    }
}
