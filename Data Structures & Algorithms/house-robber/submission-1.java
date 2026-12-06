class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];

        for(int i = 0 ; i < nums.length ; i++) {
            if(i == 0) {
                dp[i] = nums[0];
                continue;
            }
            if(i == 1) {
                dp[i] = Math.max(dp[i-1] , nums[i]);
                continue;
            }

            dp[i] = Math.max( Math.max(dp[i-1],nums[i]) , dp[i-2] + nums[i]);
        }
        
        return dp[nums.length-1];
    }
}
