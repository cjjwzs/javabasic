package algorithm;

import java.util.Arrays;

public class CoinTest {
    public static int coinChange(int[] coins, int amt) {
        // dp数组，dp[i]表示凑i元最少硬币数
        int[] dp = new int[amt + 1];
        int INF = amt + 1; // 不可能的最大值，作为标记
        for (int i = 0; i <= amt; i++) {
            dp[i] = INF;
        }
        dp[0] = 0; // 0元，0枚硬币
        // 遍历所有金额
        for (int i = 1; i <= amt; i++) {
            // 尝试每一种硬币
            for (int coin : coins) {
                if (coin <= i) { // 硬币面值不能超过当前金额
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        System.out.println(Arrays.toString(dp));
        // 如果等于INF，代表无法凑出
        return dp[amt] == INF ? -1 : dp[amt];
    }

    /* 爬楼梯最小代价：动态规划 */
    static int minCostClimbingStairsDP(int[] cost) {
        int n = cost.length - 1;
        if (n == 1 || n == 2)
            return cost[n];
        // 初始化 dp 表，用于存储子问题的解
        int[] dp = new int[n + 1];
        // 初始状态：预设最小子问题的解
        dp[1] = cost[1];
        dp[2] = cost[2];
        // 状态转移：从较小子问题逐步求解较大子问题
        for (int i = 3; i <= n; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]) + cost[i];
        }
        return dp[n];
    }
    public static void main(String[] args) {
//        int[] coins = {1,3,4};
//        int res = coinChange(coins, 10);
//        System.out.println("最少硬币数量 = " + res);

        int[] cost = {1,3,4,-9,-2};
        int costCount = minCostClimbingStairsDP(cost);
        System.out.println(costCount);
    }
}
