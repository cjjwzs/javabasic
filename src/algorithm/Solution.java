package algorithm;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    // 返回最少硬币列表；不能凑返回null
    public List<Integer> coinChangeWithResult(int[] coins, int amt) {
        int[] dp = new int[amt + 1];
        int[] prevCoin = new int[amt + 1]; // 记录每个金额最后选的硬币
        int INF = amt + 1;

        for(int i = 0; i <= amt; i++){
            dp[i] = INF;
            prevCoin[i] = -1; // -1代表没有硬币
        }
        dp[0] = 0;

        for(int i = 1; i <= amt; i++){
            for(int coin : coins){
                if(coin <= i){
                    if(dp[i - coin] + 1 < dp[i]){
                        dp[i] = dp[i - coin] + 1;
                        prevCoin[i] = coin; // ✅ 记录：凑i元最后选的是coin
                    }
                }
            }
        }
        // 无法凑出
        if(dp[amt] == INF){
            return null;
        }

        // 反向回溯，找出全部硬币
        List<Integer> res = new ArrayList<>();
        int cur = amt;
        while(cur > 0){
            int c = prevCoin[cur];
            res.add(c);
            cur = cur - c;
        }
        return res;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] coins = {1,3,4,6};
        int amount = 67;
        List<Integer> ans = sol.coinChangeWithResult(coins, amount);
        System.out.println("硬币组合：" + ans);
        System.out.println("硬币数量：" + ans.size());
    }
}

