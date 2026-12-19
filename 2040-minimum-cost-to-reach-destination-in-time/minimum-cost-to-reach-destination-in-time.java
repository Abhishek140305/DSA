class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        int n = passingFees.length;

        int[][]dp = new int[maxTime+1][n];
        //dp[i][j] = Minimum Cost to reach node 'j' with time 'i'.

        for(int i = 0;i<=maxTime;i++){
            for(int j = 0;j<n;j++){
                dp[i][j] = Integer.MAX_VALUE;
            }
        }
        dp[0][0] = passingFees[0];

        for(int i = 0;i<=maxTime;i++){
            for(int[]e : edges){
                if(i+e[2]<=maxTime){
                    if(dp[i][e[0]] != Integer.MAX_VALUE)dp[i+e[2]][e[1]] = Math.min(dp[i+e[2]][e[1]], dp[i][e[0]]+passingFees[e[1]]);

                    if(dp[i][e[1]] != Integer.MAX_VALUE)dp[i+e[2]][e[0]] = Math.min(dp[i+e[2]][e[0]], dp[i][e[1]]+passingFees[e[0]]);
                }
            }
        }

        int ans = Integer.MAX_VALUE;

        for(int i = 0;i<=maxTime;i++){
            ans = Math.min(ans, dp[i][n-1]);
        }

        if(ans == Integer.MAX_VALUE)return -1;
        return ans;
    }
}