package greedy.p0055;

/** 55. 跳跃游戏 */
public class Solution {
    public boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i <= farthest && i < nums.length; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) {
                return true;
            }
        }
        return false;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().canJump(new int[]{3, 2, 1, 0, 4}));
    }
}
