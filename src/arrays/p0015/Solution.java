package arrays.p0015;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** 15. 三数之和 */
public class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i + 2 < nums.length && nums[i] <= 0; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                } else {
                    result.add(List.of(nums[i], nums[left], nums[right]));
                    int low = nums[left];
                    int high = nums[right];
                    while (left < right && nums[left] == low) {
                        left++;
                    }
                    while (left < right && nums[right] == high) {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
    }
}
