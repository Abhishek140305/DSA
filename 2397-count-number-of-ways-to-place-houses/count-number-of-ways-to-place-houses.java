class Solution {
  Integer dp[];
  int MOD = 1_000_000_007;
  public int Solve(int n) {
    if (n <= 0)
      return 1;
    if(dp[n] != null) return dp[n];
    long ways = 0;
    ways = (ways + Solve(n - 2))%MOD;
    ways = (ways + Solve(n - 1))%MOD;
    return dp[n] = (int)ways;
  }

  public int countHousePlacements(int n) {
    dp = new Integer[n+1];
    long ans = Solve(n);

    return (int)((ans * ans) % MOD);
  }
}