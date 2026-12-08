package window.p0438;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** 438. 找到字符串中所有字母异位词 */
public class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] need = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < p.length(); i++) {
            need[p.charAt(i) - 'a']++;
        }
        List<Integer> answer = new ArrayList<>();
        int size = p.length();
        for (int right = 0; right < s.length(); right++) {
            window[s.charAt(right) - 'a']++;
            if (right >= size) {
                window[s.charAt(right - size) - 'a']--;
            }
            if (right + 1 >= size && Arrays.equals(need, window)) {
                answer.add(right - size + 1);
            }
        }
        return answer;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().findAnagrams("cbaebabacd", "abc"));
    }
}
