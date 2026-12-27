class Solution {
    public int maxSizeSlices(int[] slices) {
        int n = slices.length, k = n / 3;

        int[] slice1 = Arrays.copyOfRange(slices, 0, n - 1);
        int[] slice2 = Arrays.copyOfRange(slices, 1, n);

        return Math.max(helper(slice1, k), helper(slice2, k));
    }

    private int helper(int[] slices, int k) {
        int n = slices.length;
        int[][] dp = new int[k + 1][n + 1];

        for (int i = 0; i <= k; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE / 2);
        }

        dp[0][0] = 0;
        for (int j = 1; j <= n; j++) {
            dp[0][j] = 0;
        }

        for (int i = 1; i <= k; i++) {
            for (int j = 1; j <= n; j++) {

                if (i == 1) {
                    dp[i][j] = Math.max(dp[i][j - 1], slices[j - 1]);
                } else {
                    int take = slices[j - 1] + (j > 1 ? dp[i - 1][j - 2] : 0);
                    dp[i][j] = Math.max(dp[i][j - 1], take);
                }
            }
        }

        return dp[k][n];
    }
}