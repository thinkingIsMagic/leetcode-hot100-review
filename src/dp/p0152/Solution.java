package dp.p0152;

/** 152. 乘积最大子数组 */
public class Solution {
    public int maxProduct(int[] nums) {
        int maxEnd = nums[0];
        int minEnd = nums[0];
        int best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            int fromMax = num * maxEnd;
            int fromMin = num * minEnd;
            maxEnd = Math.max(num, Math.max(fromMax, fromMin));
            minEnd = Math.min(num, Math.min(fromMax, fromMin));
            best = Math.max(best, maxEnd);
        }
        return best;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().maxProduct(new int[]{-2, 3, -4}));
    }
}
