package dp.p0416;

/** 416. 分割等和子集 */
public class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum % 2 != 0) {
            return false;
        }
        int target = sum / 2;
        boolean[] possible = new boolean[target + 1];
        possible[0] = true;
        for (int num : nums) {
            for (int capacity = target; capacity >= num; capacity--) {
                possible[capacity] |= possible[capacity - num];
            }
        }
        return possible[target];
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().canPartition(new int[]{1, 5, 11, 5}));
    }
}
