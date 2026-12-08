package greedy.p0121;

/** 121. 买卖股票的最佳时机 */
public class Solution {
    public int maxProfit(int[] prices) {
        int lowest = prices[0];
        int best = 0;
        for (int day = 1; day < prices.length; day++) {
            best = Math.max(best, prices[day] - lowest);
            lowest = Math.min(lowest, prices[day]);
        }
        return best;
    }

    // 本地示例与构造方法。
    public static void main(String[] args) {
        System.out.println(new Solution().maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
    }
}
