package greedy.p0045;

/** 45. 跳跃游戏 II */
public class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int layerEnd = 0;
        int farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == layerEnd) {
                jumps++;
                layerEnd = farthest;
            }
        }
        return jumps;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().jump(new int[]{2, 3, 1, 1, 4}));
    }
}
