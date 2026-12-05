class Solution {
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];

        for(int i = 0 ; i < nums.length ; i++) {
            if(i == 0) {
                dp[0] = nums[0];
                continue;
            }
            if(i == 1) {
                dp[i] = Math.max(nums[i] , dp[i-1]);
                continue;
            }

            dp[i] = Math.max( Math.max( nums[i] , dp[i-1]) , nums[i] + dp[i-2] );
        }

        return(dp[nums.length-1]);
    }
}
