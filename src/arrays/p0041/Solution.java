package arrays.p0041;

/** 41. 缺失的第一个正数 */
public class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int place = nums[i] - 1;
                int displaced = nums[place];
                nums[place] = nums[i];
                nums[i] = displaced;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().firstMissingPositive(new int[]{3, 4, -1, 1}));
    }
}
