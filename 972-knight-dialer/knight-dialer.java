class Solution {
  // dp[i][d]: sequences of length i + 1 ending on digit d
  private final int[][] dp = new int[5000][10];

  // Guards the one-time table construction
  private boolean hasRunOneTime = false;

  public int knightDialer(int n) {
    if (!hasRunOneTime) {
      hasRunOneTime = true;

      int mod = 1_000_000_007;

      // Length 1: the knight may start on any digit
      Arrays.fill(dp[0], 1);

      for (int i = 1; i < 5000; i++) {
        dp[i][0] = (dp[i - 1][4] + dp[i - 1][6]) % mod;
        dp[i][1] = (dp[i - 1][6] + dp[i - 1][8]) % mod;
        dp[i][2] = (dp[i - 1][7] + dp[i - 1][9]) % mod;
        dp[i][3] = (dp[i - 1][4] + dp[i - 1][8]) % mod;
        dp[i][4] = ((dp[i - 1][0] + dp[i - 1][3]) % mod + dp[i - 1][9]) % mod;
        dp[i][5] = 0;
        dp[i][6] = ((dp[i - 1][0] + dp[i - 1][1]) % mod + dp[i - 1][7]) % mod;
        dp[i][7] = (dp[i - 1][2] + dp[i - 1][6]) % mod;
        dp[i][8] = (dp[i - 1][1] + dp[i - 1][3]) % mod;
        dp[i][9] = (dp[i - 1][2] + dp[i - 1][4]) % mod;
      }
    }

    // Total over all possible last digits
    int result = 0;
    int[] array = dp[n - 1];

    for (int i = 0; i < 10; i++) {
      result = (result + array[i]) % 1_000_000_007;
    }

    return result;
  }
}