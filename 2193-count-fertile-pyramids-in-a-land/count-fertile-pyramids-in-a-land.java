class Solution {
    public int countPyramids(int[][] grid) {
		int n = grid.length;
		int m = grid[0].length;
        int dp [][] = new int[n][m];
		int x = 0;
		//Counting all inverted pyramids
		for (int i = 1; i < n; i++) {
			for (int j = 1; j < m-1; j++) {
				if (grid[i][j]==1&&grid[i-1][j-1]==1&&grid[i-1][j]==1&&grid[i-1][j+1]==1) {
					dp[i][j] = 1 + Math.min(dp[i-1][j-1], Math.min(dp[i-1][j], dp[i-1][j+1]));
					x+=dp[i][j];
				}
			}
		}

		dp = new int[n][m];
	//Inverting the grid and counting normal pyramids
		for (int i = n-2; i>=0; i--) {
			for (int j = m-2; j>=1; j--) {
				if (grid[i][j]==1&&grid[i+1][j-1]==1&&grid[i+1][j]==1&&grid[i+1][j+1]==1) {
					dp[i][j] = 1+ Math.min(dp[i+1][j+1], Math.min(dp[i+1][j], dp[i+1][j-1]));
					x+=dp[i][j];
				}
			}
		}
		return x;
    }
}