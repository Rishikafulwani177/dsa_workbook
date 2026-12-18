
import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Build prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        Arrays.fill(dp, Long.MAX_VALUE / 2);

        dp[0] = 0;

        long totalCost = prefixCost[n];

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                long current = dp[j]
                        + prefixNums[i] *
                          (prefixCost[i] - prefixCost[j]);

                // Additional cost for creating a new partition
                if (j > 0) {
                    current += (long) k *
                               (totalCost - prefixCost[j]);
                }

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n] + (long) k * totalCost;
    }
}
