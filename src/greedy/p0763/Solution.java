package greedy.p0763;

import java.util.ArrayList;
import java.util.List;

/** 763. 划分字母区间 */
public class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> lengths = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                lengths.add(i - start + 1);
                start = i + 1;
            }
        }
        return lengths;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().partitionLabels("ababcbacadefegdehijhklij"));
    }
}
