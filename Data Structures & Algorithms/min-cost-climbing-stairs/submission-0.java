class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length+1];

        dp[cost.length] = 0;

        for(int i = cost.length-1 ; i >= 0 ; i--) {
            if(i == cost.length-1) {
                dp[i] = cost[i];
                continue;
            }

            dp[i] = Math.min( (cost[i] + dp[i+1]) , (cost[i] + dp[i+2]) );
        }

        return Math.min( dp[0] , dp[1]);
    }
}
