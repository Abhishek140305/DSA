class Solution {
    private long solve(int[] nums, int i, int isEven, long[][] dp) {
        if (i == nums.length)
            return 0;

        if (dp[i][isEven] != -1)
            return dp[i][isEven];

        long take = (isEven == 1 ? nums[i] : -nums[i]) + solve(nums, i + 1, 1 - isEven, dp);
        long skip = solve(nums, i + 1, isEven, dp);

        return dp[i][isEven] = Math.max(take, skip);
    }

    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        long[][] dp = new long[n][2];

        for (int i = 0; i < n; i++)
            Arrays.fill(dp[i], -1);
            
        return solve(nums, 0, 1, dp);
    }
}