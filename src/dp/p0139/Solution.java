package dp.p0139;

import java.util.List;

/** 139. 单词拆分 */
public class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;
        for (int start = 0; start < s.length(); start++) {
            if (!reachable[start]) {
                continue;
            }
            for (String word : wordDict) {
                if (s.startsWith(word, start)) {
                    reachable[start + word.length()] = true;
                }
            }
        }
        return reachable[s.length()];
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().wordBreak("leetcode", List.of("leet", "code")));
    }
}
