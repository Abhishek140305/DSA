class Solution {
    Integer[][] dp;
    public int maxHeight(int[][] cuboids) {
        int n = cuboids.length;

        dp = new Integer[n+1][n+1];

        for(int i=0;i<n;i++){
            Arrays.sort(cuboids[i]);

            int temp = cuboids[i][0];
            cuboids[i][0] = cuboids[i][2];
            cuboids[i][2] = temp;
        }
        
        Arrays.sort(cuboids,(a,b)->{
            if(a[0] != b[0])
                return b[0] - a[0];
            if(a[1] != b[1])
                return b[1] - a[1];
            return b[2] - a[2];
        });

        return dfs(cuboids,n,-1,0);
    }

    private int dfs(int[][] cuboids,int n,int pI,int i){
        if(i >= n)
            return 0;

        if(dp[pI+1][i] != null)
            return dp[pI+1][i];
        
        int take = 0 , notTake = 0;

        int[] prevA = new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE};
        if(pI != -1)
            prevA = cuboids[pI];
        
        notTake = dfs(cuboids,n,pI,i+1);

        if(prevA[0] >= cuboids[i][0] && prevA[1] >= cuboids[i][1] && prevA[2] >= cuboids[i][2])
            take = cuboids[i][0] + dfs(cuboids,n,i,i+1);
        
        return dp[pI+1][i] = Math.max(take,notTake);
    }
}