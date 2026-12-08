package dp.p0053;

/** 53. 最大子数组和 */
public class Solution {
    public int maxSubArray(int[] nums) {
        int end = nums[0];
        int best = end;
        for (int i = 1; i < nums.length; i++) {
            end = Math.max(nums[i], end + nums[i]);
            best = Math.max(best, end);
        }
        return best;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }
}
