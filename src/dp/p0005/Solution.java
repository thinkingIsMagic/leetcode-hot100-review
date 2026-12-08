package dp.p0005;

/** 5. 最长回文子串 */
public class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        boolean[][] palindrome = new boolean[n][n];
        int bestStart = 0;
        int bestLength = 0;
        for (int right = 0; right < n; right++) {
            for (int left = right; left >= 0; left--) {
                int length = right - left + 1;
                palindrome[left][right] = s.charAt(left) == s.charAt(right)
                        && (length <= 2 || palindrome[left + 1][right - 1]);
                if (palindrome[left][right] && length > bestLength) {
                    bestStart = left;
                    bestLength = length;
                }
            }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().longestPalindrome("cbbd"));
    }
}
