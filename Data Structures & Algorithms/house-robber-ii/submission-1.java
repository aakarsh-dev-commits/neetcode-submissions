class Solution {
    public int rob(int[] nums) {

        if(nums.length == 1) {
            return nums[0];
        }
        if(nums.length == 2) {
            return Math.max(nums[0] , nums[1]);
        }
        int[] dp = new int[nums.length - 1];
        int[] dp2 = new int[nums.length - 1];

        int nums1[] = Arrays.copyOfRange(nums, 0, nums.length - 1);
        int nums2[] = Arrays.copyOfRange(nums, 1, nums.length);

        for (int i = 0; i < nums1.length; i++) {
            if (i == 0) {
                dp[i] = nums1[i];
                continue;
            }

            if (i == 1) {
                dp[i] = Math.max(dp[i - 1], nums1[i]);
                continue;
            }

            dp[i] = Math.max(Math.max(dp[i - 1], nums1[i]), dp[i - 2] + nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            if (i == 0) {
                dp2[i] = nums2[i];
                continue;
            }

            if (i == 1) {
                dp2[i] = Math.max(dp2[i - 1], nums2[i]);
                continue;
            }

            dp2[i] = Math.max(Math.max(dp2[i - 1], nums2[i]), dp2[i - 2] + nums2[i]);
        }

        return Math.max(dp[nums.length -2], dp2[nums.length - 2]);
    }
}
