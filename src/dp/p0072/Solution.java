package dp.p0072;

/** 72. 编辑距离 */
public class Solution {
    public int minDistance(String word1, String word2) {
        if (word1.length() < word2.length()) {
            return minDistance(word2, word1);
        }
        int[] dp = new int[word2.length() + 1];
        for (int j = 1; j < dp.length; j++) {
            dp[j] = j;
        }
        for (int i = 1; i <= word1.length(); i++) {
            int diagonal = dp[0];
            dp[0] = i;
            for (int j = 1; j < dp.length; j++) {
                int above = dp[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = diagonal;
                } else {
                    dp[j] = 1 + Math.min(diagonal, Math.min(above, dp[j - 1]));
                }
                diagonal = above;
            }
        }
        return dp[word2.length()];
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().minDistance("horse", "ros"));
    }
}
