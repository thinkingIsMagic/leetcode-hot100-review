package backtrack.p0131;

import java.util.ArrayList;
import java.util.List;

/** 131. 分割回文串 */
public class Solution {
    public List<List<String>> partition(String s) {
        int n = s.length();
        boolean[][] palindrome = new boolean[n][n];
        for (int left = n - 1; left >= 0; left--) {
            for (int right = left; right < n; right++) {
                palindrome[left][right] = s.charAt(left) == s.charAt(right)
                        && (right - left < 2 || palindrome[left + 1][right - 1]);
            }
        }
        List<List<String>> result = new ArrayList<>();
        cut(s, 0, palindrome, new ArrayList<>(), result);
        return result;
    }

    private void cut(String s, int start, boolean[][] palindrome,
                     List<String> path, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (palindrome[start][end]) {
                path.add(s.substring(start, end + 1));
                cut(s, end + 1, palindrome, path, result);
                path.remove(path.size() - 1);
            }
        }
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().partition("aab"));
    }
}
