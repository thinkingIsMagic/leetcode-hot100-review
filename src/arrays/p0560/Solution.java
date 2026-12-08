package arrays.p0560;

import java.util.HashMap;
import java.util.Map;

/** 560. 和为 K 的子数组 */
public class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        counts.put(0, 1);
        int sum = 0;
        int answer = 0;
        for (int num : nums) {
            sum += num;
            answer += counts.getOrDefault(sum - k, 0);
            counts.merge(sum, 1, Integer::sum);
        }
        return answer;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().subarraySum(new int[]{1, -1, 0}, 0));
    }
}
