import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            prereqMask[v] |= (1 << u);
        }

        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 && (mask & prereqMask[u]) == prereqMask[u]) {
                    int nextMask = mask | (1 << u);
                    int candidate = dp[mask] + score[u] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[size - 1];
    }
}