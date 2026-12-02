package com.cxw.labuladong.dp;

/**
 * @author chengxuwei
 * @date 2023-09-07 22:13
 * @description 01背包问题
 * 给定一个背包容量和多个物品，每个物品有一个重量和一个价值，要求在不超过背包容量的前提下，选择一些物品放入背包，使得背包中物品的总价值最大。
 */
public class ZeroOneBag {
    public int zeroOneBag(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n+1][capacity+1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= capacity; j++) {
                if (weights[i-1] > j) {
                    dp[i][j] = dp[i-1][j];
                } else {
                    //dp[i-1][j] 不选择当前物品
                    //dp[i-1][j-weights[i-1]] + values[i-1] 选择当前物品
                    dp[i][j] = Math.max(dp[i-1][j], dp[i-1][j-weights[i-1]] + values[i-1]);
                }
            }
        }
        return dp[n][capacity];
    }
}
