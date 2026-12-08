package heap.p0347;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 347. 前 K 个高频元素 */
public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : nums) {
            frequency.merge(num, 1, Integer::sum);
        }
        List<List<Integer>> buckets = new ArrayList<>(Collections.nCopies(nums.length + 1, null));
        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            int count = entry.getValue();
            if (buckets.get(count) == null) {
                buckets.set(count, new ArrayList<>());
            }
            buckets.get(count).add(entry.getKey());
        }
        int[] answer = new int[k];
        int used = 0;
        for (int count = nums.length; count > 0 && used < k; count--) {
            List<Integer> bucket = buckets.get(count);
            if (bucket == null) {
                continue;
            }
            for (int value : bucket) {
                answer[used++] = value;
                if (used == k) {
                    break;
                }
            }
        }
        return answer;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(Arrays.toString(new Solution().topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
    }
}
