package dp.p0279;

/** 279. 完全平方数 */
public class Solution {
    public int numSquares(int n) {
        int[] best = new int[n + 1];
        for (int amount = 1; amount <= n; amount++) {
            best[amount] = amount;
            for (int root = 2; root * root <= amount; root++) {
                best[amount] = Math.min(best[amount], 1 + best[amount - root * root]);
            }
        }
        return best[n];
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().numSquares(12));
    }
}
