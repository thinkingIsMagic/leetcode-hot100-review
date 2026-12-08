package dp.p0070;

/** 70. 爬楼梯 */
public class Solution {
    public int climbStairs(int n) {
        int twoBack = 1;
        int oneBack = 1;
        for (int step = 2; step <= n; step++) {
            int current = oneBack + twoBack;
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().climbStairs(5));
    }
}
